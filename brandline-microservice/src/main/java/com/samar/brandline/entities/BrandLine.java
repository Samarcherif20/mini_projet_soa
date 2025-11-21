package com.samar.brandline.entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class BrandLine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idLigneMarque;
    private LocalDate dateLancement;
    private String description;
    private String nomLigne;
    private String publicCible;

}

