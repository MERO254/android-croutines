package com.example.croutines

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)


        // used in acctivities andd fragments

        lifecycleScope.launch {
            //tied to activity life cycle
            fetchdata()
        }

        GlobalScope.launch {
            //not recomemded , lives as long as the app lives

        }

        lifecycleScope.async {

        }

        //diapatchers

        lifecycleScope.launch(Dispatchers.Main) {
            //runs on main thread (ui)
        }

        lifecycleScope.launch(Dispatchers.IO) {
            //RUNS ON BACKGROUND
        }

        lifecycleScope.launch(Dispatchers.Default) {
            //runs on cpu

        }

        //example with switching threads
        lifecycleScope.launch(Dispatchers.Main) {

            val user = withContext(Dispatchers.IO) {
                fetchdata()
            }

            updateUI(user)


        }






    }

    private fun fetchdata(): String{
        return "smile"
    }

    private fun updateUI(users: String){

    }
}