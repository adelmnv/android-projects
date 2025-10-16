package com.example.sis3

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.View
import android.widget.TextView
import android.widget.Button
import androidx.navigation.fragment.findNavController

class ResultFragment : Fragment(R.layout.fragment_result) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val args = ResultFragmentArgs.fromBundle(requireArguments())

        val text_signs = view.findViewById<TextView>(R.id.text_signs)
        val text_percentage = view.findViewById<TextView>(R.id.text_percentage)
        val btn_back = view.findViewById<Button>(R.id.btn_back)

        text_signs.text = "${args.sign1} ♡ ${args.sign2}"
        text_percentage.text = "${args.compatibility}% Match"

        btn_back.setOnClickListener {
//            val action = ResultFragmentDirections.actionResultFragmentToHomeFragment()
//            findNavController().navigate(action)

            findNavController().popBackStack()
        }


    }

}