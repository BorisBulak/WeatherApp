package org.boris.weather_app.service;

import org.boris.weather_app.constants.ExternalWeb;
import org.boris.weather_app.dto.springrequestdto.WeatherInfoDto;
import org.boris.weather_app.dto.weatherweb.WeatherWebDto;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherService {


    ExternalWeb externalWeb;
    RestTemplate restTemplate;

    public WeatherService(RestTemplate restTemplate, ExternalWeb externalWeb) {
        this.restTemplate = restTemplate;
        this.externalWeb = externalWeb;
    }

    public ResponseEntity<WeatherInfoDto> getWeather(String city) {
        String web = String.format(externalWeb.getWEB_API() + "q=%s&appid=%s&units=metric", city, externalWeb.getWEB_API_KEY());

        try {
            ResponseEntity<WeatherWebDto> response = restTemplate.getForEntity(web, WeatherWebDto.class);

            WeatherWebDto weatherWebDto = response.getBody();

            if (weatherWebDto != null) {
                if (weatherWebDto.getWeather().get(0) == null){
                    return ResponseEntity.badRequest().build();
                }

                WeatherInfoDto weatherInfoDto = new WeatherInfoDto();
                weatherInfoDto.setCondition(weatherWebDto.getWeather().get(0).getDescription());
                weatherInfoDto.setTemperature(weatherWebDto.getMain().getTemp());
                weatherInfoDto.setWindSpeed(weatherWebDto.getWind().getSpeed() * 3.6);
                return ResponseEntity.ok(weatherInfoDto);
            }


        } catch (HttpClientErrorException e) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.notFound().build();



    }
}
