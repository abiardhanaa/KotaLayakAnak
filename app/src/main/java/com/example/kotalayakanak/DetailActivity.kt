package com.example.kotalayakanak

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView
import com.example.kotalayakanak.model.KLAItem

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val kelurahan = intent.getStringExtra("kelurahan")
        val kecamatan = intent.getStringExtra("kecamatan")
        val klaster1 = intent.getDoubleExtra("klaster1", 0.0)
        val klaster2 = intent.getDoubleExtra("klaster2", 0.0)
        val klaster3 = intent.getDoubleExtra("klaster3", 0.0)
        val totalNilai = intent.getDoubleExtra("total_nilai", 0.0)

        findViewById<TextView>(R.id.tvDetailTitle).text = kelurahan
        findViewById<TextView>(R.id.tvDetailKecamatan).text = "Kecamatan: $kecamatan"
        findViewById<TextView>(R.id.tvDetailKlaster1).text = "Nilai Klaster 1: $klaster1"
        findViewById<TextView>(R.id.tvDetailKlaster2).text = "Nilai Klaster 2: $klaster2"
        findViewById<TextView>(R.id.tvDetailKlaster3).text = "Nilai Klaster 3: $klaster3"
        findViewById<TextView>(R.id.tvDetailTotal).text = "Total Nilai: $totalNilai"
    }
}
