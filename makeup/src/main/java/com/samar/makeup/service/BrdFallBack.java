package com.samar.makeup.service;
import com.samar.makeup.dto.BrandLineDto;
import org.springframework.stereotype.Component;
@Component
public class BrdFallBack implements APIClient {
    @Override
    public BrandLineDto getBrandLineByNom(String nomLigne) {
        return null;
    }
}
