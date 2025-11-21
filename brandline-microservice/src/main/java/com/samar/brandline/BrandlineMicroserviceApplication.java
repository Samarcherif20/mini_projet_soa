package com.samar.brandline;

import com.samar.brandline.entities.BrandLine;
import com.samar.brandline.repos.BrandLineRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;

@SpringBootApplication
public class BrandlineMicroserviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(BrandlineMicroserviceApplication.class, args);
    }
    @Bean
    CommandLineRunner commandLineRunner(BrandLineRepository brandLineRepository) {
        return args -> {
            brandLineRepository.save(BrandLine.builder()
                    .nomLigne("Hydra Fresh")
                    .description("Ligne hydratante et légère de L'Oréal pour peaux sèches")
                    .publicCible("Femme")
                    .dateLancement(LocalDate.of(2021, 3, 15))
                    .build());

            brandLineRepository.save(BrandLine.builder()
                    .nomLigne("Fit Me")
                    .description("Ligne naturelle et adaptée à tous les types de peau de Maybelline")
                    .publicCible("Mixte")
                    .dateLancement(LocalDate.of(2020, 6, 10))
                    .build());
        };
    }


}
