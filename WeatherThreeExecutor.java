class WeatherThreeExecutor {
    public static void main(String[] args) {

        Climate climate = new Climate();
        climate.climateId = 103;
        climate.type = "Dry";
        climate.region = "Rajasthan";

        Weather weather = new Weather(3, "Hot", 40.0, climate);

        weather.getWeatherDetails();
    }
}