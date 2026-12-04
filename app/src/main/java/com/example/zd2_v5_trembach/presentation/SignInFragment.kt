package com.example.zd2_v5_trembach.presentation

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.zd2_v5_trembach.R

class SignInFragment : Fragment(R.layout.fragment_sign_in) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val editLogin = view.findViewById<EditText>(R.id.editEmail)
        val editPassword = view.findViewById<EditText>(R.id.editPassword)
        val btnLogin = view.findViewById<Button>(R.id.btnLogin)

        val prefs = PrefsHelper(requireContext())

        btnLogin.setOnClickListener {
            val login = editLogin.text.toString().trim()
            val password = editPassword.text.toString().trim()

            if (login.isEmpty() || password.isEmpty()) {
                Toast.makeText(requireContext(), "Введите логин и пароль!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val savedLogin = prefs.getLogin()

            if (savedLogin.isEmpty()) {
                prefs.saveUser(login, password)
                Toast.makeText(requireContext(), "Добро пожаловать!", Toast.LENGTH_SHORT).show()
                (activity as? MainActivity)?.goToMain()
            } else {
                if (login == savedLogin) {
                    if (password == prefs.getPassword()) {
                        (activity as? MainActivity)?.goToMain()
                    } else {
                        Toast.makeText(requireContext(), "Неверный пароль!", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    prefs.saveUser(login, password)
                    Toast.makeText(requireContext(), "Создан новый пользователь", Toast.LENGTH_SHORT).show()
                    (activity as? MainActivity)?.goToMain()
                }
            }
        }
    }
}