# Weather API

This is a Spring Boot application that integrates with the Visual Crossing Weather API to provide weather information.

## Features

- Fetch current weather by location.
- Uses `RestClient` for efficient HTTP calls.
- Configurable API key and base URL.

## Setup and Running

To run this application, you will need Java 21 and Maven.

1.  **Clone the Repository:**
    ```bash
    git clone https://github.com/your-username/Weather_API.git
    cd Weather_API
    ```

2.  **Visual Crossing API Key:**
    *   Obtain an API key from [Visual Crossing Weather Data](https://www.visualcrossing.com/weather-api).
    *   Create a file named `application.properties` in the `src/main/resources/` directory if it doesn't already exist.
    *   Add your Visual Crossing API key and other configuration details to `src/main/resources/application.properties`:

        ```properties
        spring.application.name=Weather API
        virsualcrossing.base-url=https://weather.visualcrossing.com/VisualCrossingWebServices/rest/services/timeline
        virsualcrossing.unit-group=metric
        virsualcrossing.api-key=YOUR_ACTUAL_VISUAL_CROSSING_API_KEY
        ```
        **Important:** Replace `YOUR_ACTUAL_VISUAL_CROSSING_API_KEY` with your actual key. This file is ignored by Git to prevent your API key from being committed to version control.

3.  **Build the Project:**
    ```bash
    ./mvnw clean install
    ```

4.  **Run the Application:**
    ```bash
    ./mvnw spring-boot:run
    ```

## API Endpoints

The API base URL is `/api/weather`.

### 1. Get Weather by Location (Raw JSON)

-   **Endpoint:** `GET /api/weather`
-   **Description:** Retrieves raw weather data for a specified location.
-   **Parameters:**
    -   `location`: (Required) The name of the location (e.g., `London`, `New York`).
-   **Example:** `GET /api/weather?location=London`
-   **Returns:** `ResponseEntity<String>` (raw JSON from Visual Crossing API)

### 2. Get Current Weather by Location (Raw JSON)

-   **Endpoint:** `GET /api/weather/now`
-   **Description:** Retrieves current raw weather data for a specified location.
-   **Parameters:**
    -   `location`: (Required) The name of the location.
-   **Example:** `GET /api/weather/now?location=Paris`
-   **Returns:** `ResponseEntity<String>` (raw JSON from Visual Crossing API)

### 3. Get Weather for Today by Location (Structured Response)

-   **Endpoint:** `GET /api/weather/today`
-   **Description:** Retrieves structured weather data for today for a specified location.
-   **Parameters:**
    -   `location`: (Required) The name of the location.
-   **Example:** `GET /api/weather/today?location=Berlin`
-   **Returns:** `ResponseEntity<WeatherResponse>` (a structured JSON object containing today's weather summary)

