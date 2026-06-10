package com.example.campcommander

import android.app.Activity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.remote.creation.compose.state.toString
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.campcommander.R.id.btnMainPage
import kotlin.toString



class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        findViewById<Button>(btnMainPage).setOnClickListener()
        val d = Log.d(Button(),/* msg = */ "Going to the next page")

        }
    }

private fun Button.setOnClickListener() {
    TODO("Not yet implemented")
}





