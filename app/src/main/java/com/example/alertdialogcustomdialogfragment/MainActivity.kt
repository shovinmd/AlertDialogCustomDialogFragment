package com.example.alertdialogcustomdialogfragment

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity(), CustomDialogFragment.DialogListener {

    private lateinit var tvResult: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvResult = findViewById(R.id.tvResult)
        val btnShowAlertDialog = findViewById<Button>(R.id.btnShowAlertDialog)
        val btnShowCustomDialog = findViewById<Button>(R.id.btnShowCustomDialog)

        // Show standard AlertDialog
        btnShowAlertDialog.setOnClickListener {
            showStandardAlertDialog()
        }

        // Show Custom DialogFragment
        btnShowCustomDialog.setOnClickListener {
            showCustomDialogFragment()
        }
    }

    private fun showStandardAlertDialog() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Standard AlertDialog")
        builder.setMessage("This is a standard AlertDialog demonstration. Do you agree to proceed?")
        
        // Positive Button
        builder.setPositiveButton("Agree") { dialog, which ->
            val status = "AlertDialog: Agreed"
            tvResult.text = status
            Toast.makeText(this, status, Toast.LENGTH_SHORT).show()
        }

        // Negative Button
        builder.setNegativeButton("Disagree") { dialog, which ->
            val status = "AlertDialog: Disagreed"
            tvResult.text = status
            Toast.makeText(this, status, Toast.LENGTH_SHORT).show()
        }

        // Neutral Button
        builder.setNeutralButton("Cancel") { dialog, which ->
            val status = "AlertDialog: Cancelled"
            tvResult.text = status
            Toast.makeText(this, status, Toast.LENGTH_SHORT).show()
        }

        // Create and show dialog
        val alertDialog = builder.create()
        alertDialog.show()
    }

    private fun showCustomDialogFragment() {
        val customDialog = CustomDialogFragment()
        customDialog.show(supportFragmentManager, "CustomDialog")
    }

    // Callback from CustomDialogFragment.DialogListener
    override fun onDialogSubmitted(name: String, email: String) {
        val status = "Custom Dialog: Submitted\nName: $name\nEmail: $email"
        tvResult.text = status
        Toast.makeText(this, "Details submitted successfully!", Toast.LENGTH_SHORT).show()
    }
}