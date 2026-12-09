# =============================================================
# Dockerfile : ms-student-service (même image pour les 2 instances, ports 8081 et 8082)
# Il se fait en 2 étapes :
#   étape 1 : on compile le projet et on obtient le fichier .jar
#   étape 2 : on lance ce .jar dans une petite image
# =============================================================

# ---------- Étape 1 : compilation ----------
# Image qui contient Maven et Java 17 (pas besoin de les installer sur le PC)
FROM maven:3.9-eclipse-temurin-17 AS build

# Dossier de travail dans le conteneur
WORKDIR /app

# On copie le pom.xml et on télécharge les dépendances
COPY pom.xml .
RUN mvn -B -q dependency:go-offline || true

# On copie le code source et on crée le .jar (sans lancer les tests)
COPY src ./src
RUN mvn -B -q package -DskipTests

# ---------- Étape 2 : exécution ----------
# Image plus légère qui contient seulement Java 17
FROM eclipse-temurin:17-jre

WORKDIR /app

# On récupère le .jar créé à l'étape 1
COPY --from=build /app/target/*.jar app.jar

# Port utilisé par le service
EXPOSE 8081 8082

# Commande lancée au démarrage du conteneur
ENTRYPOINT ["java", "-jar", "app.jar"]
