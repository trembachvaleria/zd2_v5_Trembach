package com.example.zd2_v5_trembach.presentation

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.android.volley.DefaultRetryPolicy
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.example.zd2_v5_trembach.R
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class AddTripFragment : Fragment(R.layout.fragment_add_trip) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val editCountry = view.findViewById<EditText>(R.id.editCountry)
        val editCity = view.findViewById<EditText>(R.id.editCity)
        val editDate = view.findViewById<EditText>(R.id.editDate)
        val btnSave = view.findViewById<Button>(R.id.btnSave)
        val btnBack = view.findViewById<Button>(R.id.btnBackFromAdd)

        val repo = TripRepository(requireContext())
        val prefs = PrefsHelper(requireContext())

        btnSave.setOnClickListener {
            val rawCountry = editCountry.text.toString().trim()
            val manualCity = editCity.text.toString().trim()
            val date = editDate.text.toString().trim()

            if (rawCountry.isEmpty() || date.isEmpty()) {
                Toast.makeText(requireContext(), "Заполните страну и дату!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val currentUser = prefs.getLogin()

            val url = "https://raw.githubusercontent.com/mledoze/countries/master/countries.json"

            val request = object : StringRequest(
                Request.Method.GET, url,
                { response ->
                    try {
                        val listType = object : TypeToken<List<CountryDto>>() {}.type
                        val countries: List<CountryDto> = Gson().fromJson(response, listType)

                        val foundCountry = countries.find {
                            it.name?.common?.equals(rawCountry, ignoreCase = true) == true
                        }

                        if (foundCountry != null) {
                            val apiCapital = foundCountry.capital?.firstOrNull() ?: "Неизвестно"
                            val finalCapital = manualCity.ifEmpty { apiCapital }

                            val currencyName = foundCountry.currencies?.values?.firstOrNull()?.name ?: "Неизвестно"

                            repo.insert(
                                Trip(
                                    country = foundCountry.name?.common ?: rawCountry,
                                    capital = finalCapital,
                                    currency = currencyName,
                                    date = date,
                                    userLogin = currentUser
                                )
                            )
                            Toast.makeText(requireContext(), "Сохранено: $finalCapital ($currencyName)", Toast.LENGTH_SHORT).show()
                            (activity as? MainActivity)?.goToList()
                        } else {
                            Toast.makeText(requireContext(), "Страна не найдена (введите на английском)", Toast.LENGTH_SHORT).show()
                        }
                    } catch (e: Exception) {
                        Toast.makeText(requireContext(), "Ошибка парсинга: ${e.message}", Toast.LENGTH_LONG).show()
                        Log.e("MyLog", "err", e)
                    }
                },
                { error ->
                    val fallbackCity = manualCity.ifEmpty { "Не указана" }
                    repo.insert(
                        Trip(
                            country = rawCountry,
                            capital = fallbackCity,
                            currency = "Нет связи с API",
                            date = date,
                            userLogin = currentUser
                        )
                    )
                    Toast.makeText(requireContext(), "Ошибка сети. Сохранено локально", Toast.LENGTH_LONG).show()
                    (activity as? MainActivity)?.goToList()
                }
            ) {
                override fun getHeaders(): MutableMap<String, String> {
                    return mutableMapOf("User-Agent" to "TrembachWearOSStudentProject/1.0")
                }
            }

            request.retryPolicy = DefaultRetryPolicy(15000, 1, 1.0f)
            Volley.newRequestQueue(requireContext()).add(request)
        }

        btnBack.setOnClickListener {
            (activity as? MainActivity)?.goToMain()
        }
    }
}