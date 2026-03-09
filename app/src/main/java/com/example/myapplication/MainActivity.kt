package com.example.myapplication

import android.os.Bundle
import android.view.inputmethod.InputBinding
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.myapplication.databinding.WidgetsBinding
import com.squareup.picasso.Picasso

class MainActivity : AppCompatActivity() {
    lateinit var binding: WidgetsBinding
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        binding = WidgetsBinding.inflate(layoutInflater)

        setContentView(binding.root)

        var url = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTKIT0CfAKT80rhwksPsxJRaSx9zIs3UnAr6Q&s"
        Picasso.get().load(url).into(binding.imageView);
        //binding.imageView.setOnClickListener{
        //Toast.makeText(this, "has pulsado la imagen", Toast.LENGTH_SHORT).show()
    }


    }