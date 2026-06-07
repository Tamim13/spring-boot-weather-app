package com.tam.Weather_app.controller;

import com.tam.Weather_app.entity.Weather;
import com.tam.Weather_app.service.WeatherService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WeatherController {

    private final WeatherService weatherService;


    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }


    @GetMapping("/weather")
    public Weather getWeather(@RequestParam String city) {
        return weatherService.getWeatherByCity(city);
    }
}