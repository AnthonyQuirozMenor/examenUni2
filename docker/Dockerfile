FROM eclipse-temurin:17-jdk-jammy

# configuración de la aplicación
ENV APP_HOME=/api-orders-app
RUN mkdir -p $APP_HOME
WORKDIR $APP_HOME

# puerto a exponer
EXPOSE 8081

# copiar el JAR
COPY target/api-orders-*.jar app.jar

# Usuario no-root por seguridad
RUN useradd -m appuser && chown -R appuser:appuser $APP_HOME
USER appuser

# salud del sistema
HEALTHCHECK --interval=30s --timeout=3s \
   CMD curl -f http://localhost:8081/api/orders || exit 1

# comando de ejecución
ENTRYPOINT ["java","-jar","app.jar"]