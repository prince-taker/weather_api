package com.prince.weather_api.Exceptions;

public class ApiError
{
    private final String message;
    private final int status;

    public ApiError(String message, int status)
    {
        this.message = message;
        this.status = status;
    }

    public String getMessage()
    {
        return message;
    }

    public int getStatus() {

        return status;
    }
}
