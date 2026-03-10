FROM eclipse-temurin:21-jdk-jammy AS build

WORKDIR /app

# Copia toda la estructura raíz (la necesita porque utiliza el modelo multi-módulo)
COPY . .

RUN chmod +x gradlew

# Construye únicamente el microservicio de cuentas (las dependencias del shared se compilarán en cascada)
RUN ./gradlew :microservicio-cuentas:clean :microservicio-cuentas:build -x test

FROM eclipse-temurin:21-jdk-jammy

WORKDIR /app

# Descarga el sub-módulo cuentas y lo despliega
COPY --from=build /app/microservicio-cuentas/build/libs/microservicio-cuentas-0.0.1.jar /app/microservicio-cuentas.jar

# Asegurando que escuche el puerto inyectado por docker compose
EXPOSE ${PORT}

CMD ["java", "-jar", "microservicio-cuentas.jar"]
