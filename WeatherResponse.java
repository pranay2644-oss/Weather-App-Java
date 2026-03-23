public class WeatherResponse {

    // City name
    String name;

    // Main weather data (temperature, humidity)
    MainData main;

    // Weather description array
    Weather[] weather;

    // Inner class for main data
    class MainData {
        double temp;
        int humidity;
    }

    // Inner class for weather description
    class Weather {
        String description;
    }
}