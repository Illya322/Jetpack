package com.example.firstappfront.interfaces

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import com.example.firstappfront.models.WeatherResponse

interface WeatherApi {
    @GET("v1/forecast?latitude=25.6866&longitude=-100.3161&current=temperature_2m,relative_humidity_2m")
    suspend fun getWeather(): WeatherResponse  // Cambiado aquí
}

object RetrofitInstance {
    private const val BASE_URL = "https://api.open-meteo.com/"

    val api: WeatherApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(WeatherApi::class.java)
    }
}