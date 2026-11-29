package com.ags.testbyte.data;

import com.google.gson.annotations.SerializedName;

import java.util.Date;

public class Transaccion {

    @SerializedName("description")
    private String description;
    @SerializedName("date")
    private String date;
    @SerializedName("amount")
    private Float amount;
    @SerializedName("type")
    private String type;
    @SerializedName("currency")
    private String currency;

    public Transaccion() {}

    public Transaccion(String description, String date, Float amount, String type, String currency) {
        this.description = description;
        this.date = date;
        this.amount = amount;
        this.type = type;
        this.currency = currency;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public Float getAmount() {
        return amount;
    }

    public void setAmount(Float amount) {
        this.amount = amount;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }





}
