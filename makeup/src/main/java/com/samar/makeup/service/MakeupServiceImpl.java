package com.samar.makeup.service;

import com.samar.makeup.dto.APIResponseDto;
import com.samar.makeup.dto.BrandLineDto;
import com.samar.makeup.dto.MakeupDto;
import com.samar.makeup.entities.Makeup;
import com.samar.makeup.repos.MakeupRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@AllArgsConstructor
@Service
public class MakeupServiceImpl implements MakeupService {

    private MakeupRepository makeupRepository;
    private APIClient apiClient;

   // private WebClient webClient;


    @Override
    public APIResponseDto getMakeupById(Long id) {
        Makeup makeup = makeupRepository.findById(id).get();

        // Appel au service brandline avec le nomLigne
       /* BrandLineDto brandLineDto = webClient.get()
                .uri("http://localhost:8080/api/brandlines/" + makeup.getNomLigne())
                .retrieve()
                .bodyToMono(BrandLineDto.class)
                .block();*/

        BrandLineDto brandLineDto = apiClient.getBrandLineByNom(makeup.getNomLigne());
        String Bname;
        if (brandLineDto == null)
            Bname = "NOT AVAILABLE";
        else
            Bname = brandLineDto.getNomLigne();

        MakeupDto makeupDto = new MakeupDto(
                makeup.getIdMakeup(),
                makeup.getMarque(),
                makeup.getNom(),
                makeup.getPrix(),
                makeup.getType(),
                makeup.getNomLigne(),
                Bname
        );

        APIResponseDto apiResponseDto = new APIResponseDto();
        apiResponseDto.setMakeupDto(makeupDto);
        apiResponseDto.setBrandLineDto(brandLineDto);

        return apiResponseDto;
    }
}
