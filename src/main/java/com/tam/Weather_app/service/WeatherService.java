package com.tam.Weather_app.service;

import com.tam.Weather_app.dto.OpenWeatherResponse;
import com.tam.Weather_app.entity.Weather;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class WeatherService {
    @Value("${weather.api.url}")
    private String apiUrl;

    @Value("${weather.api.key}")
    private String apiKey;

    // RestClient is Spring's modern tool for making HTTP calls
    private final RestClient restClient = RestClient.create();

    public Weather getWeatherByCity(String city) {
        // Construct the URL: adding units=metric gives us Celsius
        String url = String.format("%s?q=%s&appid=%s&units=metric", apiUrl, city, apiKey);

        // Make the GET request and map the response to our DTO
        OpenWeatherResponse apiResponse = restClient.get()
                .uri(url)
                .retrieve()
                .body(OpenWeatherResponse.class);
        if (apiResponse != null && apiResponse.getMain() != null) {
            String description = "Humidity is " + apiResponse.getMain().getHumidity() + "%";
            String tempAsString = String.valueOf(apiResponse.getMain().getTemp());

            return new Weather(
                    apiResponse.getName(),
                    tempAsString,
                    description
            );
        }

        return new Weather(city, "0.0", "Weather data unavailable");
    }

}
