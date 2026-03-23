import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

import com.google.gson.Gson;

public class WeatherService {

    private static final String API_KEY = "1f3a0e7889b144bb1457c3a3a3e3897d";

    public void getWeather(String city) {
        try {
            String urlString = "https://api.openweathermap.org/data/2.5/weather?q="
                    + city + "&appid=" + API_KEY + "&units=metric";

            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(conn.getInputStream())
            );

            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }

            reader.close();

            Gson gson = new Gson();
            WeatherResponse weather = gson.fromJson(response.toString(), WeatherResponse.class);

            displayWeather(weather);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void displayWeather(WeatherResponse weather) {
        System.out.println("\n===== WEATHER DATA =====");
        System.out.println("City: " + weather.name);
        System.out.println("Temperature: " + weather.main.temp + " °C");
        System.out.println("Humidity: " + weather.main.humidity + "%");
        System.out.println("Condition: " + weather.weather[0].description);
        System.out.println("========================");
    }
}