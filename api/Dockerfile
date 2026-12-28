# Stage 1: build the app with the full JDK
FROM eclipse-temurin:25-jdk AS build
WORKDIR /build

# Dependencies first: Docker reuses this step until pom.xml changes
COPY .mvn/ .mvn/
COPY mvnw pom.xml ./
RUN sh ./mvnw -B dependency:go-offline

COPY src/ src/
# Tests need Docker themselves, so they run before this, not inside the image
RUN sh ./mvnw -B package -DskipTests \
    && java -Djarmode=tools -jar target/*.jar extract --destination app \
    && mv app/*.jar app/app.jar

# Stage 2: only what is needed to run
FROM eclipse-temurin:25-jre
WORKDIR /app
RUN useradd --system --uid 10001 lunchja
COPY --from=build /build/app/lib/ lib/
COPY --from=build /build/app/app.jar app.jar
USER lunchja

# Keeps Java well inside the 512 MB of the free plan
ENV JAVA_TOOL_OPTIONS="-XX:MaxRAMPercentage=50 -XX:+UseSerialGC -XX:TieredStopAtLevel=1"
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]