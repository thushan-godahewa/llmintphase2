package tsg.dev.llmintphase2.tools;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;

public class WeatherService {

    private static final Logger logger = LoggerFactory.getLogger(WeatherService.class);

    @Tool(description = "Get the current weather for a specific location")
    public String getWeather(String location) {
        // In a real implementation, this method would call an external weather API
        // to get the current weather for the specified location. For this example,
        // we'll just return a hardcoded response.
        logger.info("Getting weather for location: {}", location);
        return "The current weather in " + location + " is sunny with a temperature of 25°C.";
    }

}
