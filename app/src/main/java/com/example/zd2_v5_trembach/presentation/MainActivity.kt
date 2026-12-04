package com.example.zd2_v5_trembach.presentation

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.zd2_v5_trembach.R

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        if (savedInstanceState == null) {
            goToSignIn()
        }
    }

    fun goToSignIn() = replaceFragment(SignInFragment())
    fun goToMain() = replaceFragment(MainFragment())
    fun goToAddTrip() = replaceFragment(AddTripFragment())
    fun goToList() = replaceFragment(ListTripsFragment())

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .addToBackStack(null)
            .commit()
    }
}