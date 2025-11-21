package com.samar.brandline.dto;
import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BrandLineDto {
    private Long idLigneMarque;
    private LocalDate dateLancement;
    private String description;
    private String nomLigne;
    private String publicCible;
}