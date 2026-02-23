package com.prince.weather_api.Entity.Service;

public class WeatherResponse
{
    public String location;
    public String date;
    public double temp;
    public double feelsLike;
    public String sunset;
    public String conditions;
    public String description;

    public WeatherResponse(final String location,
                           final String date,
                           final double temp,
                           final double feelsLike,
                           final String sunset,
                           final String conditions,
                           final String description)
    {
        this.location    = location;
        this.date        = date;
        this.temp        = temp;
        this.feelsLike   = feelsLike;
        this.sunset      = sunset;
        this.conditions  = conditions;
        this.description = description;
    }

    public WeatherResponse(){};

    public String getLocation() {
        return location;
    }

    public String getDate() {
        return date;
    }

    public double getTemp() {
        return temp;
    }

    public double getFeelsLike() {
        return feelsLike;
    }

    public String getSunset() {
        return sunset;
    }

    public String getConditions() {
        return conditions;
    }

    public String getDescription() {
        return description;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setTemp(double temp) {
        this.temp = temp;
    }

    public void setFeelsLike(double feelsLike) {
        this.feelsLike = feelsLike;
    }

    public void setSunset(String sunset) {
        this.sunset = sunset;
    }

    public void setConditions(String conditions) {
        this.conditions = conditions;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
