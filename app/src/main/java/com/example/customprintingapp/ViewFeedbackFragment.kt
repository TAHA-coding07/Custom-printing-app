// file: java/com/example/customprintingapp/ViewFeedbackFragment.kt
package com.example.customprintingapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import java.io.BufferedReader
import java.io.FileInputStream
import java.io.InputStreamReader
import java.lang.StringBuilder

class ViewFeedbackFragment : Fragment() {
    private val filename = "feedback_log.txt"
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_view_feedback, container, false)
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val feedbackDisplay: TextView = view.findViewById(R.id.feedback_display_text)
        feedbackDisplay.text = readFeedback()
    }
    private fun readFeedback(): String {
        return try {
            val fileInputStream: FileInputStream = requireContext().openFileInput(filename)
            val inputStreamReader = InputStreamReader(fileInputStream)
            val bufferedReader = BufferedReader(inputStreamReader)
            val stringBuilder = StringBuilder()
            var text: String?
            while (bufferedReader.readLine().also { text = it } != null) {
                stringBuilder.append(text).append("\n")
            }
            stringBuilder.toString()
        } catch (e: Exception) {
            "No feedback submitted yet."
        }
    }
}