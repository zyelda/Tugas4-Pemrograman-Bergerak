package com.example.datamahasiswa

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.datamahasiswa.adapter.MahasiswaAdapter
import com.example.datamahasiswa.database.DatabaseHelper
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var dbHelper        : DatabaseHelper
    private lateinit var recyclerView    : RecyclerView
    private lateinit var adapter         : MahasiswaAdapter
    private lateinit var layoutEmpty     : LinearLayout   // di XML ini adalah LinearLayout
    private lateinit var tvJumlah        : TextView
    private lateinit var fabTambah       : FloatingActionButton

    // ── Activity Result Launcher ──────────────────────────────────────────────
    private val inputLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            loadData()   // refresh list setelah data baru disimpan
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        supportActionBar?.title = "Data Mahasiswa"

        dbHelper = DatabaseHelper(this)
        initViews()
        setupRecyclerView()
        loadData()

        fabTambah.setOnClickListener {
            val intent = Intent(this, InputActivity::class.java)
            inputLauncher.launch(intent)
        }
    }

    private fun initViews() {
        recyclerView = findViewById(R.id.recyclerView)
        layoutEmpty  = findViewById(R.id.tvEmpty)   // id tetap tvEmpty, tipe LinearLayout
        tvJumlah     = findViewById(R.id.tvJumlah)
        fabTambah    = findViewById(R.id.fabTambah)
    }

    private fun setupRecyclerView() {
        adapter = MahasiswaAdapter(mutableListOf())
        recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter        = this@MainActivity.adapter
            setHasFixedSize(true)
        }
    }

    private fun loadData() {
        val list = dbHelper.getAllMahasiswa()
        adapter.updateData(list)

        if (list.isEmpty()) {
            recyclerView.visibility  = View.GONE
            layoutEmpty.visibility   = View.VISIBLE
            tvJumlah.text            = "Belum ada data"
        } else {
            recyclerView.visibility  = View.VISIBLE
            layoutEmpty.visibility   = View.GONE
            tvJumlah.text            = "Total: ${list.size} mahasiswa"
        }
    }

    override fun onResume() {
        super.onResume()
        loadData()
    }
}
