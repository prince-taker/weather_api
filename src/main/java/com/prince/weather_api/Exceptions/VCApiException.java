package com.prince.weather_api.Exceptions;

public class VCApiException extends RuntimeException
{
    private final int statusCode;

    public VCApiException(final String message,
                          final int statusCode)
    {
        super(message);
        this.statusCode = statusCode;
    }

    public int getStatusCode()
    {
        return statusCode;
    }
}
