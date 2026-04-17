package org.boris.weather_app.dto.weatherweb;


import lombok.Data;

import java.util.List;
@Data
public class WeatherWebDto {

    private List<Weather> weather;
    private Main main;
    private Wind wind;
}
