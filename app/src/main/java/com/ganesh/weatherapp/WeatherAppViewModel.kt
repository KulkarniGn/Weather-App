package com.ganesh.weatherapp

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ganesh.weatherapp.api.Constant
import com.ganesh.weatherapp.api.NetworkResponse
import com.ganesh.weatherapp.api.RetrofitInstance
import com.ganesh.weatherapp.api.WeatherModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class WeatherAppViewModel : ViewModel() {

    private val weatherApi = RetrofitInstance.weatherApi
    private val _weatherResult = MutableLiveData<NetworkResponse<WeatherModel>>()
    val weatherResult : LiveData<NetworkResponse<WeatherModel>> = _weatherResult
    fun getData(city: String){
        viewModelScope.launch {
            _weatherResult.value = NetworkResponse.Loading
            Log.e("City==========",city)
            try {
                val response = weatherApi.getWeather(Constant.apiKey,city,"yes")
                if(response.isSuccessful){
                    Log.e("Response ===",response.body().toString())
                    response.body()?.let {
                        _weatherResult.value = NetworkResponse.Success(it)
                    }
                }else {
                    Log.e("Error","Error occured")
                    _weatherResult.value = NetworkResponse.Error("Failed to load data from API because error occured")
                }
            }catch (e: Exception){
                _weatherResult.value = NetworkResponse.Error("Failed to load data from API because exception occurred")
            }

        }

    }
}

