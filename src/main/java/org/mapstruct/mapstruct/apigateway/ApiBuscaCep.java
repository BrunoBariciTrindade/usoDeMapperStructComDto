package org.mapstruct.mapstruct.apigateway;

import org.mapstruct.mapstruct.dto.ViaCepResponseDto;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
@Component
public class ApiBuscaCep {
    private static final RestTemplate restTemplate = new RestTemplate();

    public ViaCepResponseDto buscarCep(String cep) {
        String url = "https://viacep.com.br/ws/" + cep + "/json/";
        return restTemplate.getForObject(url, ViaCepResponseDto.class);
    }

}
