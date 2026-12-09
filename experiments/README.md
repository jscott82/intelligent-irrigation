# Experiments

Prototypes that fed into the controller.

- `weather-2014/` - first weather work (Feb 2014): NOAA forecast REST calls and
  parsing into forecast lists. `NewFile.xml` is a sample response.
- `eto-and-test-fs-2017/` - 2015-2017 test bench: `MakeFS` builds a test file
  system for the controller, `eto*.java` work out evapotranspiration (became
  `helperFunctions/eto.java`), `GetWeather_new` is the forecast fetch that became
  `WeatherDetail`. `weatherfile.xml` is a sample NDFD response.
