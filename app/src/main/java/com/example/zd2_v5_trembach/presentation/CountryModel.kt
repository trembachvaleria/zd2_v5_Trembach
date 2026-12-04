package com.example.zd2_v5_trembach.presentation

import com.google.gson.annotations.SerializedName

data class CountryDto(
    @SerializedName("name") val name: NameDto?,
    @SerializedName("capital") val capital: List<String>?,
    @SerializedName("currencies") val currencies: Map<String, CurrencyDto>?
)

data class NameDto(
    @SerializedName("common") val common: String?
)

data class CurrencyDto(
    @SerializedName("name") val name: String?
)