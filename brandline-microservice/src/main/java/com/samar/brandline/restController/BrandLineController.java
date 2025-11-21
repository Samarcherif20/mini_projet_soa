package com.samar.brandline.restController;


import com.samar.brandline.config.Configuration;
import com.samar.brandline.dto.BrandLineDto;
import com.samar.brandline.service.BrandLineService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/brandlines")
public class BrandLineController {

    private BrandLineService brandLineService;

//    @Value("${build.version}")
//    private String buildVersion;
//
//    @Autowired
//    Configuration configuration;

    public BrandLineController(BrandLineService brandLineService) {
        this.brandLineService = brandLineService;
    }


    @GetMapping("{nom}")
    public ResponseEntity<BrandLineDto> getBrandLineByNom(@PathVariable("nom") String nom) {
        return new ResponseEntity<>(brandLineService.getBrandLineByNom(nom), HttpStatus.OK);
    }

//    @GetMapping("/version")
//    public ResponseEntity<String> version()
//    {
//        return ResponseEntity.status(HttpStatus.OK).body(buildVersion);
//    }
//
//    @GetMapping("/author")
//    public ResponseEntity<String> retrieveAuthorInfo() {
//        return ResponseEntity.status(HttpStatus.OK)
//                .body(configuration.getName()+" "+configuration.getEmail() );
//    }
}

