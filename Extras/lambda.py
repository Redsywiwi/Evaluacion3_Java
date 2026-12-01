import json
import os
import urllib.request
import urllib.error

API_URL = os.environ["http://54.145.199.51:8080"]


def lambda_handler(event, context):
    for record in event["Records"]:
        body = json.loads(record["body"])
        req = urllib.request.Request(
            f"{API_URL}/api/inventario/reservar",
            data=json.dumps(body).encode(),
            headers={"Content-Type": "application/json"},
            method="POST",
        )
        try:
            with urllib.request.urlopen(req, timeout=10) as resp:
                print("Reserva OK", body, resp.status)
        except urllib.error.HTTPError as e:
            if e.code == 409:
                print("Sin stock, receta marcada SIN_STOCK", body)
                continue
            raise  # error 5xx o similar: SQS reintenta el mensaje
    return {"procesados": len(event["Records"])}