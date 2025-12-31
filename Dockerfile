# Build Stage: Maven ကိုသုံးပြီး JAR ဖိုင် ထုတ်မယ်
FROM maven:3.9.6-eclipse-temurin-21-alpine AS build
COPY . .
RUN mvn clean package -DskipTests

# Run Stage: ထွက်လာတဲ့ JAR ကို Java 21 နဲ့ Run မယ်
FROM eclipse-temurin:21-jre-alpine
COPY --from=build /target/*.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"]