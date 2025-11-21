package com.samar.makeup.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MakeupDto {
    private Long idMakeup;
    private String marque;
    private String nom;
    private double prix;
    private String type;
    private String nomLigne;
    private String description;


}
