package com.example.sis3

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.Button
import androidx.navigation.fragment.findNavController

class HomeFragment : Fragment(R.layout.fragment_home) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val spinner1 = view.findViewById<Spinner>(R.id.spinner_sign1)
        val spinner2 = view.findViewById<Spinner>(R.id.spinner_sign2)
        val btnCheck = view.findViewById<Button>(R.id.btn_check)

        val signs = listOf(
            "Aries", "Taurus", "Gemini", "Cancer",
            "Leo", "Virgo", "Libra", "Scorpio",
            "Sagittarius", "Capricorn", "Aquarius", "Pisces"
        )

        val adapter = ArrayAdapter(requireContext(), R.layout.spinner_item, signs)
        adapter.setDropDownViewResource(R.layout.spinner_dropdown_item)

        spinner1.adapter = adapter
        spinner2.adapter = adapter

        btnCheck.setOnClickListener {
            val sign1 = spinner1.selectedItem.toString()
            val sign2 = spinner2.selectedItem.toString()
            val compatibility = (30..100).random()

            val action = HomeFragmentDirections.actionHomeFragmentToResultFragment(sign1, sign2, compatibility)
            findNavController().navigate(action)
        }
    }

}