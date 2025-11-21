package com.samar.makeup.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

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