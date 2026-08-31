# ---------- Этап 1: сборка приложения ----------
FROM maven:3.9-eclipse-temurin-17 AS build

WORKDIR /app

# сначала копируем только pom.xml и качаем зависимости —
# это отдельный слой, который Docker закеширует
COPY pom.xml .
RUN mvn dependency:go-offline -B

# теперь копируем весь исходный код и собираем jar
COPY src ./src
RUN mvn clean package -DskipTests -B

# ---------- Этап 2: финальный образ для запуска ----------
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# копируем из первого этапа только готовый jar-файл, ничего лишнего
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]