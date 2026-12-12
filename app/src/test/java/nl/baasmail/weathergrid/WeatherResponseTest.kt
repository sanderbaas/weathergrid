package nl.baasmail.weathergrid

import kotlinx.serialization.json.Json
import nl.baasmail.weathergrid.data.WeatherResponse
import org.junit.Assert.*
import org.junit.Test

class WeatherResponseTest {

    private val json = Json { ignoreUnknownKeys = true }

    @Test
    fun testPolarNightResponseParsingNulls() {
        // Sample JSON response from Open-Meteo for Narvik (polar night) where sunrise and sunset are null
        val polarNightJson = """
            {
              "latitude": 68.438,
              "longitude": 17.427,
              "timezone": "Europe/Oslo",
              "daily": {
                "time": ["2025-01-15"],
                "sunrise": [null],
                "sunset": [null],
                "precipitation_probability_max": [10]
              }
            }
        """.trimIndent()

        val response = json.decodeFromString<WeatherResponse>(polarNightJson)

        assertNotNull(response)
        assertNotNull(response.daily)
        assertEquals(1, response.daily?.sunrise?.size)
        assertNull(response.daily?.sunrise?.get(0))
        assertNull(response.daily?.sunset?.get(0))
    }

    @Test
    fun testPolarNightResponseParsingIdenticalTimestamps() {
        // Open-Meteo API response for Narvik returns identical "YYYY-MM-DDT00:00" strings for sunrise and sunset during polar night
        val polarNightJson = """
            {
              "latitude": 68.438,
              "longitude": 17.427,
              "timezone": "Europe/Oslo",
              "daily": {
                "time": ["2026-12-12"],
                "sunrise": ["2026-12-12T00:00"],
                "sunset": ["2026-12-12T00:00"],
                "precipitation_probability_max": [10]
              }
            }
        """.trimIndent()

        val response = json.decodeFromString<WeatherResponse>(polarNightJson)

        assertNotNull(response)
        assertNotNull(response.daily)
        val sunrise = response.daily?.sunrise?.get(0)
        val sunset = response.daily?.sunset?.get(0)
        assertEquals(sunrise, sunset)

        val hasSunEvents = sunrise != null && sunset != null && sunrise != sunset
        assertFalse(hasSunEvents)
    }
}
