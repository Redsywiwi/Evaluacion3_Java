# RecetaYa
<br>
Aqui mostramos como hacer levantar nuestro proyecto de "RecetaYa", parte de la evaluacion n°3 de java diseño y construccion usando docker y como usar docker swarm para escalar el proyecto de manera local.

## ❗Pre-requisitos
Antes de levantar el proyecto se necesita tener lo siguiente instalado y corriendo

- Docker
- MongoDB


# 🔰Como levantar.
primero lo que se debe hacer es clonar el repositorio y dentro de la terminal en el proyecto se debe colocar el siguiente codigo.
<br><br>

### 1- Construir imagen

_docker build -t recetaya-api:local ._ <br>

### 2- Correr contenedor.
**Opcion 1**:

hay dos formas, la mas sencilla siendo desde la interfaz de docker desktop, uno debe irse a la parte de images (una vez construida la imagen deberia aparecer aqui) y darle al simbolo ▶.

con eso la imagen va a estar corriendo dentro de un contenedor al cual le debe colocar el nombre antes de confirmar.
<br><br>

**Opcion 2**

En la terminal debe colocar lo siguiente.

*docker run -t recetaya -p 8080:8080 -e MONGO_URI="mongodb://host.docker.internal:271017/recetaya_db" recetaya*

y esto va a levantar un contenedor con la imagen previamente creada, el contenedor tiene un nombre generado al azar y puede ser cambiado en docker desktop.

### 3- Iniciar Docker Swarm
en la terminal se debe iniciar docker swarm con lo siguiente.

*docker swarm init*

*docker stack deploy -c docker-compose.yml recetaya* 

Con el ultimo comando se crean los servicios de mongodb y recetaya.

### Extra
para poder escalar el docker swarm primero se necesita saber el "token" de la sesion para añadir trabajadores y administradores.
entonces se usa lo siguiente.

*docker swarm join-token worker*
*docker swarm join-token manager*