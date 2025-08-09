package weathercheck.model;

public class WeatherData {
    private double temperature;
    private String description;
    private String city;
    private double humidity;
    private double windSpeed;
    private String weatherClass;
    private String mapTileUrl;

    public WeatherData() {}

    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
        this.setWeatherClass(temperature);
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public double getHumidity() {
        return humidity;
    }

    public void setHumidity(double humidity) {
        this.humidity = humidity;
    }

    public double getWindSpeed() {
        return windSpeed;
    }

    public void setWindSpeed(double windSpeed) {
        this.windSpeed = windSpeed;
    }

    public String getWeatherClass() {
        return weatherClass;
    }

    private void setWeatherClass(double temperature) {
        if (temperature > 30) {
            this.weatherClass = "hot";
        } else if (temperature > 20) {
            this.weatherClass = "warm";
        } else {
            this.weatherClass = "cold";
        }
    }

    public String getMapTileUrl() {
        return mapTileUrl;
    }

    public void setMapTileUrl(String mapTileUrl) {
        this.mapTileUrl = mapTileUrl;
    }
}