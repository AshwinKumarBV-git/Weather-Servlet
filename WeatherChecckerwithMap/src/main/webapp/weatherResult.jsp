<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Weather Details</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" type="text/css" href="styles.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
</head>
<body class="${weatherData.weatherClass}">
    <!-- Loading Overlay -->
    <div id="loading-overlay" style="display: none;">
        <div class="spinner-border text-light" role="status">
            <span class="visually-hidden">Loading...</span>
        </div>
    </div>

    <!-- Navbar -->
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark">
        <div class="container-fluid">
            <a class="navbar-brand" href="#">Weather Checker</a>
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav ms-auto">
                    <li class="nav-item">
                        <a class="nav-link" href="index.jsp">New Search</a>
                    </li>
                </ul>
            </div>
        </div>
    </nav>

    <!-- Weather Content -->
    <div class="container mt-5">
        <div class="row justify-content-center">
            <div class="col-md-6">
                <div class="card text-center shadow-lg">
                    <div class="card-header bg-primary text-white">
                        <h3>Weather in ${weatherData.city}</h3>
                    </div>
                    <div class="card-body">
                        <div class="weather-info">
                            <h4 class="card-title mb-4">
                                <i class="fas fa-temperature-high"></i>
                                Temperature: ${weatherData.temperature}°C
                            </h4>
                            <p class="card-text mb-3">
                                <i class="fas fa-cloud"></i>
                                Condition: ${weatherData.description}
                            </p>
                            <p class="card-text mb-3">
                                <i class="fas fa-tint"></i>
                                Humidity: ${weatherData.humidity}%
                            </p>
                            <p class="card-text">
                                <i class="fas fa-wind"></i>
                                Wind Speed: ${weatherData.windSpeed} m/s
                            </p>
                        </div>
                    </div>
                </div>
            </div>
        </div>

        <!-- Weather Map Section -->
        <div class="row justify-content-center mt-4">
            <div class="col-md-8">
                <div class="card text-center shadow-lg">
                    <div class="card-header bg-dark text-white">
                        <h4>Weather Map</h4>
                    </div>
                    <div class="card-body">
                        <img src="${weatherData.mapTileUrl}" alt="Weather Map" class="img-fluid rounded">
                    </div>
                </div>
            </div>
        </div>
    </div>

    <footer class="text-center mt-5 mb-4">
        <p class="text-muted">Weather Checker © 2024</p>
    </footer>

    <!-- Bootstrap JS and Popper.js -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    
    <!-- Custom JavaScript for loading indicator -->
    <script>
        document.addEventListener('DOMContentLoaded', function() {
            const loadingOverlay = document.getElementById('loading-overlay');
            
            // Show loading overlay when making new requests
            document.querySelectorAll('a').forEach(link => {
                link.addEventListener('click', () => {
                    loadingOverlay.style.display = 'flex';
                });
            });
        });
    </script>
</body>
</html>
