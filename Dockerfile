FROM maven:3-eclipse-temurin-21
USER root
RUN ! command -v qpdf
WORKDIR /app
COPY . .
RUN mvn -B package && javac -cp target/pdf-password-remover-0.1.0.jar -d target/smoke Smoke.java
CMD ["sh", "test.sh"]
