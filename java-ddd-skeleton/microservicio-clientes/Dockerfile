FROM eclipse-temurin:21-jdk-jammy AS build

WORKDIR /app

# Copia toda la estructura raíz (la necesita porque utiliza el modelo multi-módulo)
COPY . .

RUN chmod +x gradlew

# Construye únicamente el microservicio de clientes (las dependencias del shared se compilarán en cascada)
RUN ./gradlew :microservicio-clientes:clean :microservicio-clientes:build -x test

FROM eclipse-temurin:21-jdk-jammy

WORKDIR /app

# Descarga el sub-módulo clientes y lo despliega
COPY --from=build /app/microservicio-clientes/build/libs/microservicio-clientes-0.0.1.jar /app/microservicio-clientes.jar

# Asegurando que escuche el puerto inyectado por docker compose
EXPOSE ${PORT}

CMD ["java", "-jar", "microservicio-clientes.jar"]
