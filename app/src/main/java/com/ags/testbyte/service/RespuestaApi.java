package com.ags.testbyte.service;

import com.ags.testbyte.data.Transaccion;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class RespuestaApi {

    @SerializedName("statement")
    private List<Transaccion> statement;

    public List<Transaccion> getStatement() { return statement; }
}
