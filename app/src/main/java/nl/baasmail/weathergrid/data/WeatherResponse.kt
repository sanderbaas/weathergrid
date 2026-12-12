package nl.baasmail.weathergrid.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class WeatherResponse(
    val hourly: HourlyData? = null,
    val current: CurrentData? = null,
    val daily: DailyData? = null
)

@Serializable
data class DailyData(
    val time: List<String> = emptyList(),
    val sunrise: List<String?> = emptyList(),
    val sunset: List<String?> = emptyList(),
    @SerialName("precipitation_probability_max")
    val precipitationProbabilityMax: List<Int?> = emptyList()
)

@Serializable
data class CurrentData(
    val time: String? = null,
    @SerialName("temperature_2m")
    val temperature: Double? = null,
    @SerialName("apparent_temperature")
    val apparentTemperature: Double? = null,
    @SerialName("relative_humidity_2m")
    val humidity: Int? = null,
    @SerialName("uv_index")
    val uvIndex: Double? = null,
    @SerialName("weather_code")
    val weatherCode: Int? = null,
    @SerialName("is_day")
    val isDay: Int? = null,
    @SerialName("wind_speed_10m")
    val windSpeed: Double? = null,
    @SerialName("wind_direction_10m")
    val windDirection: Int? = null
)

@Serializable
data class HourlyData(
    val time: List<String> = emptyList(),
    @SerialName("temperature_2m")
    val temperatures: List<Double?> = emptyList(),
    @SerialName("weather_code")
    val weatherCodes: List<Int?> = emptyList(),
    @SerialName("is_day")
    val isDay: List<Int?> = emptyList(),
    @SerialName("wind_speed_10m")
    val windSpeeds: List<Double?> = emptyList(),
    @SerialName("wind_direction_10m")
    val windDirections: List<Int?> = emptyList(),
    val precipitation: List<Double?> = emptyList(),
    val rain: List<Double?> = emptyList(),
    val snowfall: List<Double?> = emptyList(),
    @SerialName("precipitation_probability")
    val precipitationProbability: List<Int?> = emptyList(),
    @SerialName("relative_humidity_2m")
    val humidities: List<Int?> = emptyList(),
    @SerialName("uv_index")
    val uvIndex: List<Double?> = emptyList(),
)
