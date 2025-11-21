package com.samar.brandline.repos;


import org.springframework.data.jpa.repository.JpaRepository;
import com.samar.brandline.entities.BrandLine ;

public interface BrandLineRepository extends JpaRepository<BrandLine, Long>   {
    BrandLine findByNomLigne(String nomLigne);
}

