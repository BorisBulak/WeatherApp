package org.boris.weather_app.constants;


import lombok.Getter;
import org.springframework.stereotype.Component;

@Component
@Getter
public class ExternalWeb {
    private final String WEB_API = "http://api.openweathermap.org/data/2.5/weather?";
    private final String WEB_API_KEY = "bce55c9d35af0c920ebbede9bf52aeb5";
}
