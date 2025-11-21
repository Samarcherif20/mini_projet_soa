package com.samar.makeup.service;


import com.samar.makeup.dto.BrandLineDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

//@FeignClient(url = "http://localhost:8080", value = "BRANDLINE-MICROSERVICE")
@FeignClient(name = "BRANDLINE-MICROSERVICE")
//@FeignClient(name = "BRANDLINE-MICROSERVICE",fallback = BrdFallBack.class)


public interface APIClient {

    @GetMapping("api/brandlines/{nomLigne}")
    BrandLineDto getBrandLineByNom(@PathVariable("nomLigne") String nomLigne);
}