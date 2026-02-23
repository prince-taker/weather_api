package com.prince.weather_api.Entity;

import com.prince.weather_api.Entity.Service.WeatherResponse;
import com.prince.weather_api.Entity.Service.WeatherService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController()
@RequestMapping("/api/weather")
public class Weather
{
    private final Logger logger = LoggerFactory.getLogger(Weather.class);
    private final WeatherService weatherService;

    public Weather(final WeatherService weatherService)
    {
        this.weatherService = weatherService;
    }

    @GetMapping()
    public ResponseEntity<String> getWeather(@RequestParam String location)
    {
        logger.info("I'm in the getWeather get mapping");
        String jsonResponse = weatherService.getWeatherByLocation(location);
        return ResponseEntity.ok(jsonResponse);
    }

    @GetMapping("/now")
    public ResponseEntity<String> getCurrentWeather(@RequestParam String location)
    {
        final String jsonResponse;
        jsonResponse = weatherService.getWeatherByLocationAndCurrentTime(location);

        return ResponseEntity.ok(jsonResponse);
    }

    @GetMapping("/today")
    public ResponseEntity<WeatherResponse> getWeatherForToday(@RequestParam final String location)
    {
        final WeatherResponse todayWeather;

        todayWeather = weatherService.getWeatherForToday(location);
        return ResponseEntity.ok(todayWeather);
    }

}
