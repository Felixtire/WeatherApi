package com.example.weatherspring.weatherapi.service;

import com.example.weatherspring.weatherapi.dto.RespostaClima;
import org.json.JSONObject;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;

@Service
public class WeatherService {

    private String apiKey = "930de40c6e9daf50f4be65ced5f07955";
    private String apiUrl = "http://api.openweathermap.org/data/2.5/weather?q=%s&appid=%s&units=metric&lang=pt_br";

    public Map<String,Object> getWeather(String nomeCidade){

        RestTemplate restTemplate = new RestTemplate();
        String nomeCidadeMascarado = URLEncoder.encode(nomeCidade, StandardCharsets.UTF_8);

        String resposta = restTemplate.getForObject(String.format(apiUrl,nomeCidadeMascarado,apiKey),String.class);

        JSONObject jsonObject = new JSONObject(resposta);

        RespostaClima respostaClima = new RespostaClima(
            nomeCidadeMascarado,
            jsonObject.getJSONArray("weather").getJSONObject(0).getString("description"),
            jsonObject.getJSONObject("main").getDouble("temp"),
            jsonObject.getJSONObject("main").getDouble("humidity")
        );

        return Map.of(
                "cidadeNome", respostaClima.getCidade(),
                "Clima", respostaClima.getClima(),
                "Temperatura", respostaClima.getTemperatura(),
                "Umidade", respostaClima.getUmidade()
        );
    }
}
