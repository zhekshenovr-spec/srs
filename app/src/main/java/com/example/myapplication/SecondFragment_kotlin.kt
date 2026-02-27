package com.example.myapplication

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class SecondFragment_kotlin : Fragment(R.layout.second_fragment_layout) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        var btnBack = view.findViewById<Button>(R.id.buttonBack)
        var textview = view.findViewById<TextView>(R.id.greetingTextView)
        val receivedText = arguments?.getString("key")
        textview.setText("Welcome!  $receivedText")
        btnBack.setOnClickListener{
            findNavController().navigateUp()
        }
    }
}