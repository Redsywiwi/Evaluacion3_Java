package com.Duoc.RecetaYa.demo.Service;

import org.springframework.stereotype.Service;
import com.Duoc.RecetaYa.demo.Model.Recetas;
import software.amazon.awssdk.services.sqs.SqsClient;
import software.amazon.awssdk.services.sqs.model.SendMessageRequest;

@Service
public class ReservaProducer {

    private SqsClient sqs;

    public void enviar(Recetas r) {
        String queueUrl = System.getenv("SQS_QUEUE_URL");
        if (queueUrl == null || queueUrl.isBlank()) {
            System.out.println("SQS_QUEUE_URL no configurada, no se encola la reserva");
            return;
        }
        try {
            if (sqs == null) {
                sqs = SqsClient.create();
            }
            String body = String.format(
                "{\"recetaId\":\"%s\",\"medicamentoId\":\"%s\",\"cantidad\":%d}",
                r.getId(), r.getMedicamentoId(), r.getCantidad());
            sqs.sendMessage(SendMessageRequest.builder()
                .queueUrl(queueUrl).messageBody(body).build());
            System.out.println("Reserva encolada para receta " + r.getId());
        } catch (Exception e) {
            System.out.println("No se pudo encolar la reserva: " + e.getMessage());
        }
    }
}