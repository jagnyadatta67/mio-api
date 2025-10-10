




spring.application.name=miostore
# ===============================
# Database Configuration (MySQL)
# ===============================


spring.datasource.url=jdbc:mysql://localhost:3306/local_mio?useConfigs=maxPerformance&characterEncoding=utf8
spring.datasource.username=root
spring.datasource.password=pass123
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
server.port=${PORT:8080}


# ===============================
# Mail Configuration (Gmail SMTP)
# ===============================
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=your-email@gmail.com
spring.mail.password=your-app-password
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true

# ===============================
# Google OAuth2 (Social Login)
# ===============================
spring.security.oauth2.client.registration.google.client-id=420825440128-de7tdh2flpr72jca1p99cqa8csjb4aiq.apps.googleusercontent.com
spring.security.oauth2.client.registration.google.client-secret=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
spring.security.oauth2.client.registration.google.scope=profile,email


mio.upi.id=jagnya.datta@ybl
mio.upi.payee-name=jagnya



management.endpoints.web.exposure.include=health,info,metrics,loggers,httptrace,threaddump,env
spring.boot.admin.client.instance.name=mio-store-api
spring.boot.admin.client.instance.service-base-url=http://localhost:8080
management.endpoint.health.show-details=always
management.info.env.enabled=true
management.endpoints.web.base-path=/actuator

# ✅ Optionally run actuator on same port
management.server.port=8080






