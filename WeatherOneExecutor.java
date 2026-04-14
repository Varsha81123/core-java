class WeatherOneExecutor {
    public static void main(String[] args) {

        Weather weather = new Weather();
        weather.weatherId = 1;
        weather.condition = "Sunny";
        weather.temperature = 32.5;

        Climate climate = new Climate();
        climate.climateId = 101;
        climate.type = "Tropical";
        climate.region = "Bengaluru";

        weather.climate = climate;

        weather.getWeatherDetails();
    }
}