package Quan.Ly.Sin.Vien.sinhviem.configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenAPIConfig {

    @Bean
    public GroupedOpenApi publicApi() {
        return GroupedOpenApi.builder()
                .group("api-service") // Đặt tên cố định ở đây để tránh lỗi Placeholder
                .packagesToScan("Quan.Ly.Sin.Vien.sinhviem.controller") // ĐÚNG package của bạn
                .build();
    }

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .servers(List.of(new Server().url("http://localhost:8080").description("Local Server")))
                .info(new Info()
                        .title("Hệ thống Quản lý Sinh viên")
                        .description("Tài liệu API dành cho ứng dụng Quản lý Sinh viên")
                        .version("1.0.0")
                        .license(new License().name("Apache 2.0").url("https://springdoc.org")));
    }
}