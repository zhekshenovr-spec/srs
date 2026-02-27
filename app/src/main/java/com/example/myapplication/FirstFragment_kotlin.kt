package com.example.myapplication

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class FirstFragment_kotlin : Fragment(R.layout.first_frag_layout) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        var btnNext = view.findViewById<Button>(R.id.buttonNext)

        btnNext.setOnClickListener {
            val text = view.findViewById<EditText>(R.id.editText).text.toString()
            val bundle = Bundle()
            bundle.putString("key", text)

            findNavController().navigate(R.id.action_firstFragment_nav_to_secondFragment_nav, bundle)
        }
    }
}