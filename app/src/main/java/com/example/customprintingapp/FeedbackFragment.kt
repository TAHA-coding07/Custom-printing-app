package com.example.customprintingapp

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import java.io.OutputStreamWriter

class FeedbackFragment : Fragment() {

    private val filename = "feedback_log.txt"

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_feedback, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val feedbackEditText: EditText = view.findViewById(R.id.feedback_edit_text)
        val submitButton: Button = view.findViewById(R.id.submit_feedback_button)

        submitButton.setOnClickListener {
            val feedbackText = feedbackEditText.text.toString()
            if (feedbackText.isNotEmpty()) {
                saveFeedback(feedbackText)
                feedbackEditText.text.clear()
                Toast.makeText(requireContext(), "Feedback submitted. Thank you!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(requireContext(), "Please enter feedback before submitting.", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun saveFeedback(feedback: String) {
        try {
            val fileOutputStream = requireContext().openFileOutput(filename, Context.MODE_APPEND)
            val outputWriter = OutputStreamWriter(fileOutputStream)
            outputWriter.write("Timestamp: ${System.currentTimeMillis()}\n")
            outputWriter.write("$feedback\n")
            outputWriter.write("---\n")
            outputWriter.close()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }


}