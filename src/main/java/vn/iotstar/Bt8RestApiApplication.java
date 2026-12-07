package vn.iotstar;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import vn.iotstar.config.StorageProperties;
import vn.iotstar.service.IStorageService;

@SpringBootApplication
@EnableConfigurationProperties(StorageProperties.class)
@OpenAPIDefinition(
        info = @Info(
                title = "BT8 - RESTful API Category & Product",
                version = "1.0.0",
                description = "Tài liệu OpenAPI / Swagger 3 cho CRUD Category & Product (Spring Boot 3 + JPA + Upload File)",
                contact = @Contact(name = "Nguyễn Thanh Tâm - MSSV: 24133052", email = "syber096@gmail.com")
        )
)
public class Bt8RestApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(Bt8RestApiApplication.class, args);
    }

    @Bean
    CommandLineRunner initStorage(IStorageService storageService) {
        return args -> storageService.init();
    }
}
