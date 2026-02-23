package com.prince.weather_api.Entity.Service;

import com.prince.weather_api.Exceptions.VCApiException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

@Service
public class WeatherService
{
    // What we need to do in here:
    // 1. Build the URL(baseUrl + apiKey + location)
    // 2. use client to GET that url
    // 3. Get JSON back
    private final Logger logger;
    private final RestClient restClient;

    private final String baseUrl;

    private final String apiKey;

    private final String unitGroup;

    public WeatherService(final RestClient restClient,
                          @Value("${virsualcrossing.base-url}") final String baseUrl,
                          @Value("${virsualcrossing.api-key}") final String apiKey,
                          @Value("${virsualcrossing.unit-group}") final String unitGroup
                          )
    {
        this.restClient = restClient;
        this.baseUrl    = baseUrl;
        this.apiKey     = apiKey;
        this.unitGroup  = unitGroup;

        logger = LoggerFactory.getLogger(WeatherService.class);
    }

    public String getWeatherByLocation(final String location)
    {
        // We first encode the location, since we don't know if what was typed by the user is the correct format or not
        String encodedLocation = URLEncoder.encode(location, StandardCharsets.UTF_8);

        String url = String.format("%s%s?key=%s", baseUrl, encodedLocation, apiKey);

        return restClient.get()
                .uri(url)
                .retrieve()
                .body(String.class);
    }

    public String getWeatherByLocationAndCurrentTime(final String location)
    {
        final String encodedLocation;
        final DateTimeFormatter dateTimeFormatter;
        final LocalDateTime currentTime;
        final String currentTimeFormatted;
        final String url;

        encodedLocation = URLEncoder.encode(location, StandardCharsets.UTF_8);

        dateTimeFormatter    = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");
        currentTime          = LocalDateTime.now();
        currentTimeFormatted = currentTime.format(dateTimeFormatter);

        url = String.format("%s/%s/%s?key=%s",
                baseUrl,
                encodedLocation,
                currentTimeFormatted,
                apiKey);
        logger.info("The URL created: " + url);

        return restClient.get()
                .uri(url)
                .retrieve()
                .body(String.class);
    }

    public WeatherResponse getWeatherForToday(final String location)
    {
        final String encodedLocation;
        final DateTimeFormatter dateTimeFormatter;
        final String url;
        final String currentTime;
        final VisualCrossingResponse vcResponse;
        final WeatherResponse weatherResponse;
        final VCDays today;

        dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");
        encodedLocation = URLEncoder.encode(location, StandardCharsets.UTF_8);

        currentTime     = LocalDateTime.now().format(dateTimeFormatter);

        url = String.format("%s/%s/%s?key=%s&unitGroup=%s",
                baseUrl,
                encodedLocation,
                currentTime,
                apiKey,
                unitGroup
                );

        logger.info("URL created: {}", url);

        vcResponse = restClient.get()
                .uri(url)
                .retrieve()
                .onStatus(
                        status -> status.is4xxClientError() || status.is5xxServerError(),
                        (request, response) ->
                        {
                            byte[] bodyBytes = response.getBody().readAllBytes();
                            String body = new String(bodyBytes, StandardCharsets.UTF_8);
                            logger.info("This is what the body of the error has: {}", body);

                            int statusCode = response.getStatusCode().value();
                            logger.info("This is what the status code of the error has: {}", statusCode);


                            throw new VCApiException("Weather Error " + body, statusCode);
                        }
                        )
                .body(VisualCrossingResponse.class);

        today = vcResponse.getDays().getFirst();

        weatherResponse = new WeatherResponse();
        weatherResponse.setLocation(vcResponse.getResolvedAddress());
        weatherResponse.setDate(today.getDatetime());
        weatherResponse.setTemp(today.getTemp());
        weatherResponse.setFeelsLike(today.getFeelslike());
        weatherResponse.setSunset(today.getSunset());
        weatherResponse.setConditions(today.getConditions());
        weatherResponse.setDescription(today.getDescription());

        return weatherResponse;
    }
}
