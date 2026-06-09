# Use official Java image
FROM openjdk:17-jdk-slim
 
# Set working directory inside container
WORKDIR /app
 
# Copy your jar file
COPY target/app.jar app.jar
 
# Expose application port
EXPOSE 8080
 
# Run the jar file
ENTRYPOINT ["java","-jar","app.jar"]