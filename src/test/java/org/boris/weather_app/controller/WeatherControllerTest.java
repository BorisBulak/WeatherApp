package org.boris.weather_app.controller;

import org.boris.weather_app.service.WeatherService;
import org.boris.weather_app.dto.springrequestdto.WeatherInfoDto;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import org.springframework.http.ResponseEntity;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import static org.junit.jupiter.api.Assertions.*;
@WebMvcTest(WeatherController.class)
class WeatherControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @MockBean
    private WeatherService weatherService;


    @Test
    void shouldReturnOk() throws Exception {
        WeatherInfoDto dto = new WeatherInfoDto();
        dto.setCondition("Wind");
        dto.setTemperature(273.15);
        dto.setWindSpeed(3.6);

        when(weatherService.getWeather("London"))
                .thenReturn(ResponseEntity.ok(dto));

        mockMvc.perform(get("/weather")
                        .param("city", "London"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.condition").value("Wind"));
    }

    @Test
    void shouldReturnBadRequest() throws Exception {


        mockMvc.perform(get("/weather")
                        .param("city", ""))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnBadRequestForNonExistCity() throws Exception {
        when(weatherService.getWeather("fdasg"))
                .thenReturn(ResponseEntity.badRequest().build());

        mockMvc.perform(get("/weather")
                .param("city","fdasg"))
                .andExpect(status().isBadRequest());
    }
}