package com.ru.app.kubik.lesson3_m12.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupActionBarWithNavController
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.ru.app.kubik.lesson3_m12.R
import com.ru.app.kubik.lesson3_m12.data.local.Pref
import com.ru.app.kubik.lesson3_m12.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var pref: Pref
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        pref = Pref(this)
        auth = Firebase.auth
        setContentView(binding.root)

        val getOnBoardValue = pref.getBoard()

        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host) as NavHostFragment
        val navController = navHostFragment.navController

        if (getOnBoardValue) {
            if (auth.currentUser != null) {
                navController.navigate(R.id.mainFragment)
            } else {
                navController.navigate(R.id.authFragment)
            }
        } else {
            navController.navigate(R.id.onBoardFragment)
        }

    }

}