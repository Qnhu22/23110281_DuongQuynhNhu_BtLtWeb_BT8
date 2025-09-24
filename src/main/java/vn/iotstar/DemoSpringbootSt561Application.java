package vn.iotstar;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

import vn.iotstar.config.StorageProperties;
import vn.iotstar.service.IStorageService;

@SpringBootApplication
@EnableConfigurationProperties(StorageProperties.class) // bật cấu hình storage
public class DemoSpringbootSt561Application {

    public static void main(String[] args) {
        SpringApplication.run(DemoSpringbootSt561Application.class, args);
    }

    // Khi app start sẽ chạy storageService.init() để tạo folder uploads
    @Bean
    CommandLineRunner init(IStorageService storageService) {
        return args -> {
            storageService.init();
        };
    }
}
