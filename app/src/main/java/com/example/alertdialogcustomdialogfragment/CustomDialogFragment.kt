package com.example.alertdialogcustomdialogfragment

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.DialogFragment

class CustomDialogFragment : DialogFragment() {

    // Interface to send dialog choices back to the parent Activity
    interface DialogListener {
        fun onDialogSubmitted(name: String, email: String)
    }

    private var listener: DialogListener? = null

    override fun onAttach(context: Context) {
        super.onAttach(context)
        // Ensure the host Activity implements DialogListener
        if (context is DialogListener) {
            listener = context
        } else {
            throw RuntimeException("$context must implement DialogListener")
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.dialog_custom, container, false)

        val etName = view.findViewById<EditText>(R.id.etName)
        val etEmail = view.findViewById<EditText>(R.id.etEmail)
        val btnCancel = view.findViewById<Button>(R.id.btnCancel)
        val btnSubmit = view.findViewById<Button>(R.id.btnSubmit)

        btnCancel.setOnClickListener {
            dismiss()
        }

        btnSubmit.setOnClickListener {
            val name = etName.text.toString().trim()
            val email = etEmail.text.toString().trim()

            if (name.isEmpty()) {
                etName.error = "Name cannot be empty"
                return@setOnClickListener
            }
            if (email.isEmpty()) {
                etEmail.error = "Email cannot be empty"
                return@setOnClickListener
            }

            // Callback to Activity
            listener?.onDialogSubmitted(name, email)
            dismiss()
        }

        return view
    }

    override fun onDetach() {
        super.onDetach()
        listener = null
    }

    override fun onStart() {
        super.onStart()
        // Ensure standard dialog sizing
        dialog?.window?.setLayout(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )
    }
}
