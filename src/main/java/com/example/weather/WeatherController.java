package com.example.weather;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class WeatherController {
	
	private final String API_KEY="12e025e8c41e153de0dc320c080f8a30";
	
	
	@GetMapping("/weather")
	public String getWeather(@RequestParam String city) {

	    String url = "https://api.openweathermap.org/data/2.5/weather?q="
	            + city + "&appid=" + API_KEY + "&units=metric";

	    RestTemplate restTemplate = new RestTemplate();
	    Map<String, Object> data = restTemplate.getForObject(url, Map.class);

	    Map<String, Object> main = (Map<String, Object>) data.get("main");
	    List<Map<String, Object>> weatherList =
	            (List<Map<String, Object>>) data.get("weather");
	    Map<String, Object> weather = weatherList.get(0);
	    Map<String, Object> wind = (Map<String, Object>) data.get("wind");

	    // icon logic
	    String condition = weather.get("main").toString();
	    String icon = "☁️";

	    if (condition.equalsIgnoreCase("Clear")) icon = "☀️";
	    else if (condition.equalsIgnoreCase("Clouds")) icon = "☁️";
	    else if (condition.equalsIgnoreCase("Rain")) icon = "🌧️";
	    else if (condition.equalsIgnoreCase("Haze")) icon = "🌫️";

	    return "<html>" +
        "<head>" +

        // Google font link
        "<link href='https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600&display=swap' rel='stylesheet'>" +

        "<style>" +
        "body{margin:0;height:100vh;display:flex;justify-content:center;align-items:center;" +
        "font-family:Poppins, sans-serif;background:linear-gradient(135deg,#74ebd5,#ACB6E5);}" +

        ".card{background:white;padding:30px;width:320px;border-radius:15px;" +
        "box-shadow:0 10px 25px rgba(0,0,0,0.2);text-align:center;}" +

        "h2{margin:0;font-weight:600;}" +
        "h3{margin:5px 0;font-weight:400;color:gray;}" +

        ".temp{font-size:42px;font-weight:600;margin:10px 0;}" +
        ".icon{font-size:50px;margin-top:10px;}" +
        "p{margin:6px 0;font-size:15px;}" +
        "</style>" +
        "</head>" +

        "<body>" +
        "<div class='card'>" +
        "<h2>Weather Report</h2>" +
        "<h3>📍 " + data.get("name") + "</h3>"+
        "<div class='temp'>" + main.get("temp") + "°C</div>" +
        "<p>Climate : " + condition + "</p>" +
        "<p>Humidity : 💧 " + main.get("humidity") + "%</p>" +
        "<p>Wind Speed : 💨 " + wind.get("speed") + " m/s</p>" +
        "<div class='icon'>" + icon + "</div>" +
        "</div>" +
        "</body>" +
        "</html>";


	}

	}



