package com.ags.testbyte.service;

import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiService {

    @GET("statements")
    Call<RespuestaApi> obtenerDatos();
}
