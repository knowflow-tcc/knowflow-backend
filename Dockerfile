FROM maven:3.9-eclipse-temurin-17 AS build
RUN apt-get update && apt-get install -y --no-install-recommends git && rm -rf /var/lib/apt/lists/*
WORKDIR /app
RUN git clone --depth 1 https://github.com/knowflow-tcc/knowflow-frontend.git frontend
COPY pom.xml backend/pom.xml
RUN cd backend && mvn -q -B dependency:go-offline
COPY src backend/src
RUN cd backend && mvn -q -B -DskipTests package

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/backend/target/fluxo-conhecimento-1.0.0-SNAPSHOT.jar app.jar
ENV JAVA_TOOL_OPTIONS="-Xmx300m -XX:+UseSerialGC -Xss512k"
EXPOSE 8080
CMD ["java", "-jar", "app.jar"]
