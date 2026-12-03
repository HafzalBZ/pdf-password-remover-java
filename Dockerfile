FROM maven:3-eclipse-temurin-21
USER root
RUN apt-get update && apt-get install -y --no-install-recommends qpdf && rm -rf /var/lib/apt/lists/*
WORKDIR /app
COPY . .
RUN mvn -B package && javac -cp target/classes -d target/classes Smoke.java
CMD ["sh", "test.sh"]
