package com.samar.makeup.entities;
import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class Makeup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idMakeup;

    private String marque;
    private String nom;
    private double prix;
    private String type;
    private String nomLigne;

}

