package com.prince.weather_api.Entity.Service;

public class VCDays
{
    private String datetime;
    private double temp;
    private double feelslike;
    private String sunset;
    private String conditions;
    private String description;

    public String getDatetime() {
        return datetime;
    }

    public double getTemp() {
        return temp;
    }

    public double getFeelslike() {
        return feelslike;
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
}
