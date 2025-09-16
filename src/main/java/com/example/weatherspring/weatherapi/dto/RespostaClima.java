package com.example.weatherspring.weatherapi.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RespostaClima {

    private String cidade;
    private String clima;
    private Double temperatura;
    private Double umidade;
}
