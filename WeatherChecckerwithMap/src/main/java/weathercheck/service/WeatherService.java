package weathercheck.service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import org.json.JSONObject;

import weathercheck.model.WeatherData;
import weathercheck.util.ConfigProperties;

public class WeatherService {
    private static final String API_URL = ConfigProperties.getProperty("weather.api.url");
    private static final String API_KEY = ConfigProperties.getProperty("weather.api.key");
    private static final String MAP_TILE_URL = ConfigProperties.getProperty("weather.map.url");

    public WeatherData getWeatherData(String city) throws IOException {
        if (city == null || city.trim().isEmpty()) {
            throw new IllegalArgumentException("City name is required");
        }

        String encodedCity = URLEncoder.encode(city.trim(), "UTF-8");
        String apiUrl = API_URL + "?q=" + encodedCity + "&units=metric&appid=" + API_KEY;

        HttpURLConnection connection = null;
        BufferedReader reader = null;
        
        try {
            URL url = new URL(apiUrl);
            connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            int responseCode = connection.getResponseCode();
            if (responseCode != 200) {
                throw new IOException("Failed to fetch weather data. Response code: " + responseCode);
            }

            reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }

            return parseWeatherData(response.toString(), city);
        } finally {
            if (reader != null) {
                reader.close();
            }
            if (connection != null) {
                connection.disconnect();
            }
        }
    }

    private WeatherData parseWeatherData(String jsonResponse, String city) throws IOException {
        try {
            JSONObject json = new JSONObject(jsonResponse);
            WeatherData weatherData = new WeatherData();

            if (!json.has("main") || !json.has("weather") || !json.has("coord") || !json.has("wind")) {
                throw new IOException("Invalid weather data format");
            }

            weatherData.setCity(city);
            
            JSONObject mainData = json.getJSONObject("main");
            if (!mainData.has("temp") || !mainData.has("humidity")) {
                throw new IOException("Missing temperature or humidity data");
            }
            weatherData.setTemperature(mainData.getDouble("temp"));
            weatherData.setHumidity(mainData.getDouble("humidity"));

            JSONObject windData = json.getJSONObject("wind");
            if (!windData.has("speed")) {
                throw new IOException("Missing wind speed data");
            }
            weatherData.setWindSpeed(windData.getDouble("speed"));

            JSONArray weatherArray = json.getJSONArray("weather");
            if (weatherArray.length() == 0) {
                throw new IOException("Missing weather description");
            }
            weatherData.setDescription(weatherArray.getJSONObject(0).getString("description"));

            JSONObject coordData = json.getJSONObject("coord");
            if (!coordData.has("lat") || !coordData.has("lon")) {
                throw new IOException("Missing coordinates data");
            }
            double lat = coordData.getDouble("lat");
            double lon = coordData.getDouble("lon");
            String mapUrl = MAP_TILE_URL.replace("{lat}", String.valueOf(lat))
                                       .replace("{lon}", String.valueOf(lon));
            weatherData.setMapTileUrl(mapUrl);

            return weatherData;
        } catch (Exception e) {
            throw new IOException("Failed to parse weather data: " + e.getMessage(), e);
        }
    }
}