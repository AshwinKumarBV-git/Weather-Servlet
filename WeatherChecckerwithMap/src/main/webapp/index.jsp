<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Weather Checker</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
    <style>
        :root {
            --bg-primary: #f0f0f0;
            --text-primary: #333;
            --bg-secondary: #ffffff;
            --accent-color: #4a90e2;
            --accent-hover: #357abd;
            --shadow-light: #ffffff;
            --shadow-dark: #bebebe;
            --transition-speed: 0.3s;
        }

        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            margin: 0;
            min-height: 100vh;
            background-color: var(--bg-primary);
            color: var(--text-primary);
            transition: background-color var(--transition-speed) ease;
            overflow-x: hidden;
            padding: 20px;
            background-size: cover;
            background-position: center;
            background-attachment: fixed;
        }

        .overlay {
            position: fixed;
            top: 0;
            left: 0;
            width: 100%;
            height: 100%;
            background-color: rgba(0,0,0,0.3);
            z-index: 0;
        }

        .container {
            position: relative;
            z-index: 1;
        }

        .weather-form {
            background: var(--bg-secondary);
            padding: 2rem;
            border-radius: 15px;
            box-shadow: 0 8px 32px rgba(0,0,0,0.1);
            max-width: 500px;
            margin: 2rem auto;
            position: relative;
            overflow: hidden;
        }

        .title {
            color: var(--text-primary);
            text-align: center;
            margin-bottom: 2rem;
            font-size: 2rem;
            position: relative;
            opacity: 0;
            transform: translateY(-20px);
            animation: fadeInDown 0.5s forwards;
        }

        @keyframes fadeInDown {
            to {
                opacity: 1;
                transform: translateY(0);
            }
        }

        .input-wrapper {
            margin-bottom: 1.5rem;
            position: relative;
        }

        .input-wrapper input {
            width: 100%;
            padding: 12px;
            border: 2px solid transparent;
            border-radius: 8px;
            background: var(--bg-primary);
            color: var(--text-primary);
            font-size: 1rem;
            transition: all var(--transition-speed) ease;
            box-shadow: 5px 5px 10px var(--shadow-dark),
                -5px -5px 10px var(--shadow-light);
        }

        .input-wrapper input:focus {
            outline: none;
            border-color: var(--accent-color);
            box-shadow: 0 0 0 3px rgba(74, 144, 226, 0.2);
        }

        .submit-btn {
            width: 100%;
            padding: 12px;
            border: none;
            border-radius: 8px;
            background: var(--accent-color);
            color: white;
            font-size: 1rem;
            cursor: pointer;
            transition: all var(--transition-speed) ease;
            position: relative;
            overflow: hidden;
        }

        .submit-btn:hover {
            background: var(--accent-hover);
            transform: translateY(-2px);
        }

        .submit-btn:active {
            transform: translateY(0);
        }

        .error-message {
            color: #dc3545;
            margin-top: 0.5rem;
            font-size: 0.9rem;
            text-align: center;
            opacity: 0;
            animation: fadeIn 0.3s forwards;
        }

        @keyframes fadeIn {
            to { opacity: 1; }
        }

        /* Loading Overlay */
        #loading-overlay {
            position: fixed;
            top: 0;
            left: 0;
            width: 100%;
            height: 100%;
            background: rgba(0, 0, 0, 0.7);
            display: none;
            justify-content: center;
            align-items: center;
            z-index: 1000;
        }

        /* Theme Toggle Button */
        #theme-toggle {
            position: fixed;
            top: 20px;
            right: 20px;
            padding: 10px 20px;
            border: none;
            border-radius: 20px;
            background: var(--bg-secondary);
            color: var(--text-primary);
            cursor: pointer;
            transition: all var(--transition-speed) ease;
            z-index: 100;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }

        #theme-toggle:hover {
            transform: translateY(-2px);
            box-shadow: 0 4px 15px rgba(0,0,0,0.2);
        }

        /* Dark Theme */
        body.dark-theme {
            --bg-primary: #1a1a1a;
            --text-primary: #ffffff;
            --bg-secondary: #2d2d2d;
            --shadow-light: #3d3d3d;
            --shadow-dark: #0d0d0d;
        }

        /* Responsive Design */
        @media (max-width: 768px) {
            .weather-form {
                margin: 1rem;
                padding: 1.5rem;
            }

            .title {
                font-size: 1.5rem;
            }

            #theme-toggle {
                top: 10px;
                right: 10px;
                padding: 8px 16px;
            }
        }
    </style>
</head>
<body>
    <div class="overlay"></div>
    <button id="theme-toggle">🌓 Theme</button>

    <!-- Loading Overlay -->
    <div id="loading-overlay">
        <div class="spinner-border text-light" role="status">
            <span class="visually-hidden">Loading...</span>
        </div>
    </div>

    <div class="container">
        <form class="weather-form" action="WeatherServlet" method="post" id="weatherForm">
            <h1 class="title">Weather Checker</h1>
            
            <% if(request.getAttribute("error") != null) { %>
                <div class="error-message">
                    <%= request.getAttribute("error") %>
                </div>
            <% } %>
            
            <div class="input-wrapper">
                <input type="text" name="city" placeholder="Enter city name" required
                       pattern="^[a-zA-Z\s,.-]+$"
                       title="Please enter a valid city name (letters, spaces, commas, dots, and hyphens only)"
                       maxlength="100">
            </div>
            
            <button type="submit" class="submit-btn">
                <i class="fas fa-search"></i> Get Weather
            </button>
        </form>
    </div>

    <script>
        // Theme Toggle Functionality
        const themeToggle = document.getElementById('theme-toggle');
        const body = document.body;
        const prefersDarkScheme = window.matchMedia('(prefers-color-scheme: dark)');

        // Check for saved theme preference or use system preference
        const currentTheme = localStorage.getItem('theme') || 
                            (prefersDarkScheme.matches ? 'dark' : 'light');
        if (currentTheme === 'dark') {
            body.classList.add('dark-theme');
        }

        themeToggle.addEventListener('click', () => {
            body.classList.toggle('dark-theme');
            const theme = body.classList.contains('dark-theme') ? 'dark' : 'light';
            localStorage.setItem('theme', theme);
        });

        // Loading Indicator
        const form = document.getElementById('weatherForm');
        const loadingOverlay = document.getElementById('loading-overlay');

        form.addEventListener('submit', (e) => {
            const cityInput = form.querySelector('input[name="city"]');
            if (cityInput.validity.valid) {
                loadingOverlay.style.display = 'flex';
            }
        });
    </script>
</body>
</html>
