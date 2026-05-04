package com.example.datamahasiswa

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.datamahasiswa.database.DatabaseHelper
import com.example.datamahasiswa.model.Mahasiswa
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class InputActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper

    private lateinit var etNim      : TextInputEditText
    private lateinit var etNama     : TextInputEditText
    private lateinit var etAngkatan : TextInputEditText
    private lateinit var etEmail    : TextInputEditText
    private lateinit var actvJurusan: AutoCompleteTextView
    private lateinit var btnSimpan  : MaterialButton
    private lateinit var btnBatal   : MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_input)

        supportActionBar?.apply {
            title = "Tambah Data Mahasiswa"
            setDisplayHomeAsUpEnabled(true)
        }

        dbHelper = DatabaseHelper(this)
        initViews()
        setupJurusanDropdown()
        setupClickListeners()
    }

    private fun initViews() {
        etNim       = findViewById(R.id.etNim)
        etNama      = findViewById(R.id.etNama)
        etAngkatan  = findViewById(R.id.etAngkatan)
        etEmail     = findViewById(R.id.etEmail)
        actvJurusan = findViewById(R.id.actvJurusan)
        btnSimpan   = findViewById(R.id.btnSimpan)
        btnBatal    = findViewById(R.id.btnBatal)
    }

    private fun setupJurusanDropdown() {
        val jurusanList = listOf(
            "Teknik Informatika",
            "Sistem Informasi",
            "Teknik Elektro",
            "Teknik Sipil",
            "Teknik Mesin",
            "Manajemen",
            "Akuntansi",
            "Hukum",
            "Pendidikan Matematika",
            "Lainnya"
        )
        val adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, jurusanList)
        actvJurusan.setAdapter(adapter)
    }

    private fun setupClickListeners() {
        btnSimpan.setOnClickListener { simpanData() }
        btnBatal.setOnClickListener  { finish() }
    }

    private fun simpanData() {
        val nim      = etNim.text.toString().trim()
        val nama     = etNama.text.toString().trim()
        val jurusan  = actvJurusan.text.toString().trim()
        val angkatan = etAngkatan.text.toString().trim()
        val email    = etEmail.text.toString().trim()

        // ── Validasi input tidak boleh kosong ─────────────────────────────────
        if (nim.isEmpty()) {
            etNim.error = "NIM tidak boleh kosong"
            etNim.requestFocus(); return
        }
        if (nama.isEmpty()) {
            etNama.error = "Nama tidak boleh kosong"
            etNama.requestFocus(); return
        }
        if (jurusan.isEmpty()) {
            actvJurusan.error = "Jurusan tidak boleh kosong"
            actvJurusan.requestFocus(); return
        }
        if (angkatan.isEmpty()) {
            etAngkatan.error = "Angkatan tidak boleh kosong"
            etAngkatan.requestFocus(); return
        }
        if (email.isEmpty()) {
            etEmail.error = "Email tidak boleh kosong"
            etEmail.requestFocus(); return
        }
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.error = "Format email tidak valid"
            etEmail.requestFocus(); return
        }

        // ── Cek duplikat NIM ─────────────────────────────────────────────────
        if (dbHelper.isNimExist(nim)) {
            etNim.error = "NIM sudah terdaftar"
            etNim.requestFocus(); return
        }

        // ── Simpan ke database ────────────────────────────────────────────────
        val mahasiswa = Mahasiswa(
            nim      = nim,
            nama     = nama,
            jurusan  = jurusan,
            angkatan = angkatan,
            email    = email
        )

        val result = dbHelper.insertMahasiswa(mahasiswa)
        if (result != -1L) {
            Toast.makeText(this, "Data mahasiswa berhasil disimpan!", Toast.LENGTH_SHORT).show()
            setResult(RESULT_OK)
            finish()
        } else {
            Toast.makeText(this, "Gagal menyimpan data!", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
