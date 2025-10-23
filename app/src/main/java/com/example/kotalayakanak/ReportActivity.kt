package com.example.kotalayakanak

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.kotalayakanak.databinding.ActivityReportBinding

class ReportActivity : AppCompatActivity() {

    private lateinit var binding: ActivityReportBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityReportBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.submitButton.setOnClickListener {
            val name = binding.inputName.text.toString()
            val location = binding.inputLocation.text.toString()
            val description = binding.inputDescription.text.toString()

            if (name.isNotBlank() && location.isNotBlank() && description.isNotBlank()) {
                // Simulasi kirim data
                Toast.makeText(this, "Laporan berhasil dikirim", Toast.LENGTH_LONG).show()
                finish()
            } else {
                Toast.makeText(this, "Harap lengkapi semua data", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
