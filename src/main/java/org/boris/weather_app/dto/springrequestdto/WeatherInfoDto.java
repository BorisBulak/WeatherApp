package org.boris.weather_app.dto.springrequestdto;

import lombok.Data;

@Data
public class WeatherInfoDto {
    private String condition;
    private Double temperature;
    private Double windSpeed;
}
