package com.prince.weather_api.Entity.Service;

import java.util.List;

public class VisualCrossingResponse
{
    private String resolvedAddress;
    private List<VCDays> days;

    public String getResolvedAddress()
    {
        return resolvedAddress;
    }

    public List<VCDays> getDays()
    {
        return days;
    }
}


