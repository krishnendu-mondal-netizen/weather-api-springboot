package com.example.weatherapi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import java.util.Map;

@RestController
public class WeatherController {
    @GetMapping("/max-test")
    public Object getMaxTemp(@RequestParam String city) {

        String apiKey = "11bfdafe8c9bfabd5a33f6b713ae299f";
        String url =
                "https://api.openweathermap.org/data/2.5/weather?q="
                + city + "&appid=" + apiKey + "&units=metric";
        RestTemplate restTemplate = new RestTemplate();
        Map response = restTemplate.getForObject(url, Map.class);

        if (response == null || !response.containsKey("main")) {
            return "City not found or API problem";
        }

        Map main = (Map) response.get("main");

        return main.get("temp_max") + " °C";
    }
}
