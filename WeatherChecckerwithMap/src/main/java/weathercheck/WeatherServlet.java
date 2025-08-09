package weathercheck;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import weathercheck.model.WeatherData;
import weathercheck.service.WeatherService;
import weathercheck.util.ConfigProperties;

@WebServlet("/WeatherServlet")
public class WeatherServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Logger LOGGER = Logger.getLogger(WeatherServlet.class.getName());
    private final WeatherService weatherService;
    private static final int MAX_CITY_LENGTH = 100;
    private static final String CITY_PATTERN = "^[a-zA-Z\\s,.-]+$";

    public WeatherServlet() {
        this.weatherService = new WeatherService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/index.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String city = request.getParameter("city");
        LOGGER.log(Level.INFO, "Received weather request for city: {0}", city);

        try {
            String errorMessage = validateInput(city);
            if (errorMessage != null) {
                LOGGER.log(Level.WARNING, "Invalid input for city: {0}, Error: {1}", new Object[]{city, errorMessage});
                request.setAttribute("error", errorMessage);
                request.getRequestDispatcher("/index.jsp").forward(request, response);
                return;
            }

            WeatherData weatherData = weatherService.getWeatherData(city);
            LOGGER.log(Level.INFO, "Successfully retrieved weather data for city: {0}", city);
            
            request.setAttribute("weatherData", weatherData);
            request.getRequestDispatcher("/weatherResult.jsp").forward(request, response);
            
        } catch (IllegalArgumentException e) {
            LOGGER.log(Level.WARNING, "Invalid argument error: {0}", e.getMessage());
            request.setAttribute("error", "Invalid city name: " + e.getMessage());
            request.getRequestDispatcher("/index.jsp").forward(request, response);
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Error fetching weather data", e);
            request.setAttribute("error", "Unable to fetch weather data. Please try again later.");
            request.getRequestDispatcher("/index.jsp").forward(request, response);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Unexpected error occurred", e);
            request.setAttribute("error", "An unexpected error occurred. Please try again later.");
            request.getRequestDispatcher("/index.jsp").forward(request, response);
        }
    }

    private String validateInput(String city) {
        if (city == null || city.trim().isEmpty()) {
            return "City name is required";
        }

        city = city.trim();
        
        if (city.length() > MAX_CITY_LENGTH) {
            return "City name cannot exceed " + MAX_CITY_LENGTH + " characters";
        }

        if (!city.matches(CITY_PATTERN)) {
            return "City name can only contain letters, spaces, commas, periods, and hyphens";
        }

        return null;
    }
}
