# Spring Boot Auto-Configuration – Answers

## 1. Regular Configuration vs Auto-Configuration

Regular configuration requires developers to explicitly define beans using `@Configuration` and `@Bean`, while auto-configuration automatically creates beans based on classpath, properties, and conditions.

---

## 2. Do Conditional Annotations Work in Regular Config?

Yes, conditional annotations work in regular configuration classes, but unlike auto-configuration, there is no guaranteed ordering and conflict handling must be managed manually.

---

## 3. Customizing Auto-Configuration

Auto-configuration can be customized by overriding beans, changing properties, excluding specific auto-configuration classes, or creating custom auto-configuration.

### Override a bean

```java
@Bean
public DataSource dataSource() {
    return new CustomDataSource();
}
```

### Change properties

```properties
server.port=9090
spring.datasource.type=com.zaxxer.hikari.HikariDataSource
```

### Exclude auto-configuration

```java
@SpringBootApplication(exclude = DataSourceAutoConfiguration.class)
```

or

```properties
spring.autoconfigure.exclude=org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration
```

---

## 4. Condition for Tomcat on Port 8080

Tomcat starts on port 8080 when `spring-boot-starter-web` is present, Tomcat is on the classpath, no custom server is defined, and no port is explicitly configured.

### Change port

```properties
server.port=8081
```

---

## 5. Debugging Auto-Configuration

Auto-configuration can be debugged by enabling debug mode, which shows which configurations are applied, which are skipped, and the reasons for those decisions.

### Enable debug

```properties
debug=true
```

or

```bash
--debug
```

---

## 6. Disabling Auto-Configuration

Auto-configuration can be disabled by changing properties, removing dependencies, or explicitly excluding specific auto-configuration classes.

### Change property (affects conditions)

```properties
spring.datasource.type=other
```

### Exclude config

```java
@SpringBootApplication(exclude = DataSourceAutoConfiguration.class)
```
