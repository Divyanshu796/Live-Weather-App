package com.divyanshu.weatherapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import org.json.JSONObject
import java.net.URL
import kotlin.concurrent.thread

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etCity = findViewById<EditText>(R.id.etCity)
        val btnSearch = findViewById<Button>(R.id.btnSearch)
        val tvCity = findViewById<TextView>(R.id.tvCity)
        val tvTemperature = findViewById<TextView>(R.id.tvTemperature)
        val tvCondition = findViewById<TextView>(R.id.tvCondition)

        btnSearch.setOnClickListener {

            val city = etCity.text.toString().trim()

            if (city.isNotEmpty()) {
                fetchWeather(city, tvCity, tvTemperature, tvCondition)
            } else {
                tvCondition.text = "Please enter city"
            }
        }
    }

    private fun fetchWeather(
        city: String,
        tvCity: TextView,
        tvTemperature: TextView,
        tvCondition: TextView
    ) {

        thread {
            try {

                val apiKey = "2f90a77666d6457cace161753261501"
                val url =
                    "https://api.weatherapi.com/v1/current.json?key=$apiKey&q=$city"

                val response = URL(url).readText()
                val jsonObject = JSONObject(response)

                val current = jsonObject.getJSONObject("current")
                val temp = current.getDouble("temp_c")
                val condition = current
                    .getJSONObject("condition")
                    .getString("text")

                runOnUiThread {
                    tvCity.text = city
                    tvTemperature.text = "$temp °C"
                    tvCondition.text = condition
                }

            } catch (e: Exception) {
                runOnUiThread {
                    tvCondition.text = "Error fetching data"
                }
            }
        }
    }
}