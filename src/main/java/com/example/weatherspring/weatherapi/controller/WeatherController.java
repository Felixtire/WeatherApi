package com.example.weatherspring.weatherapi.controller;

import lombok.AllArgsConstructor;
import com.example.weatherspring.weatherapi.model.CidadeFavorita;
import org.springframework.web.bind.annotation.*;
import com.example.weatherspring.weatherapi.repository.WeatherRepository;
import com.example.weatherspring.weatherapi.service.WeatherService;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@AllArgsConstructor
@RestController
@RequestMapping("/api/weather")
public class WeatherController {

    private WeatherService weatherService;
    private WeatherRepository weatherRepository;


    @GetMapping("/{cidade}")
    public Map<String, Object> getWeatherCity(@PathVariable String cidade){
        return weatherService.getWeather(cidade);
    }

    @PostMapping("/favorita")
    public Object addCidadeFavorita(@RequestBody CidadeFavorita cidadeNome) {
        return weatherRepository.save(cidadeNome);

    }

    @GetMapping("/cidadeFavorita")
    public List<CidadeFavorita> listarCidadesFavoritas(){
        return weatherRepository.findAll();
    }

    @DeleteMapping("/cidadeFavorita/{id}")
    public void deletarCidade(@PathVariable Long id){
        weatherRepository.deleteById(id);
    }

    @PutMapping("/cidadeFavorita/{id}")
    public CidadeFavorita atualizarCidade(@PathVariable Long id, @RequestBody CidadeFavorita cidadeAtualizada){
        Optional<CidadeFavorita> cidadeExistente = weatherRepository.findById(id);

        if (cidadeExistente.isPresent()){
            CidadeFavorita cidade = cidadeExistente.get();
            cidade.setCidadeNome(cidadeAtualizada.getCidadeNome());
            return weatherRepository.save(cidade);

        }else {
            throw new RuntimeException("Cidade não encontrada");
        }




    }






}
