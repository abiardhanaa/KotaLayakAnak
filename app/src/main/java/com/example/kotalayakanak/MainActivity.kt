package com.example.kotalayakanak

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.kotalayakanak.adapter.KLAAdapter
import com.example.kotalayakanak.model.KLAItem
import com.example.kotalayakanak.utils.JSONUtils
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken


class MainActivity : AppCompatActivity() {

    private lateinit var klaRecyclerView: RecyclerView
    private lateinit var klaAdapter: KLAAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inisialisasi RecyclerView
        klaRecyclerView = findViewById(R.id.klaRecyclerView)
        klaRecyclerView.layoutManager = LinearLayoutManager(this)

        // Baca JSON dari assets
        val jsonString = JSONUtils.readJSONFromAssets(this, "kla_data.json")

        if (jsonString.isNullOrEmpty()) {
            Toast.makeText(this, "Gagal membaca file JSON", Toast.LENGTH_LONG).show()
            Log.e("JSON", "File kla_data.json tidak ditemukan atau kosong")
            return
        }

        try {
            val gson = Gson()
            val listType = object : TypeToken<List<KLAItem>>() {}.type
            val klaList: List<KLAItem> = gson.fromJson(jsonString, listType)

            // Pastikan data ter-load
            Log.d("DEBUG_JSON", "Jumlah data: ${klaList.size}")
            if (klaList.isEmpty()) {
                Toast.makeText(this, "Data KLA kosong", Toast.LENGTH_LONG).show()
                return
            }

            // Menghitung Statistik
            val avgScore = klaList.map { it.total_nilai }.average()
            val maxScore = klaList.maxByOrNull { it.total_nilai }
            val minScore = klaList.minByOrNull { it.total_nilai }

            val statistikText = """
                📊 Rata-rata Skor: ${"%.2f".format(avgScore)}
                🔝 Skor Tertinggi: ${maxScore?.kelurahan} (${maxScore?.total_nilai})
                🔻 Skor Terendah: ${minScore?.kelurahan} (${minScore?.total_nilai})
            """.trimIndent()

            findViewById<TextView>(R.id.statisticsTextView).text = statistikText

            // Set adapter RecyclerView dengan aksi klik
            klaAdapter = KLAAdapter(klaList) { selectedKLA ->
                val intent = Intent(this, DetailActivity::class.java)
                intent.putExtra("kelurahan", selectedKLA.kelurahan)
                intent.putExtra("kecamatan", selectedKLA.kecamatan)
                intent.putExtra("klaster1", selectedKLA.nilai_klaster_1)
                intent.putExtra("klaster2", selectedKLA.nilai_klaster_2)
                intent.putExtra("klaster3", selectedKLA.nilai_klaster_3)
                intent.putExtra("total_nilai", selectedKLA.total_nilai)
                startActivity(intent)
            }
            klaRecyclerView.adapter = klaAdapter

            // Tombol pelaporan
            findViewById<Button>(R.id.reportButton).setOnClickListener {
                startActivity(Intent(this, ReportActivity::class.java))
            }

        } catch (e: Exception) {
            Log.e("JSON_PARSE", "Error parsing JSON: ${e.message}", e)
            Toast.makeText(this, "Gagal memproses data JSON", Toast.LENGTH_LONG).show()
        }
    }
}
