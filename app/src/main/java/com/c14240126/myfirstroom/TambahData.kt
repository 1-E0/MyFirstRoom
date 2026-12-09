package com.c14240126.myfirstroom

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.c14240126.myfirstroom.database.Note
import com.c14240126.myfirstroom.database.NoteRoomDatabase
import com.c14240126.myfirstroom.databinding.ActivityTambahDataBinding
import com.c14240126.myfirstroom.helper.DateHelper.getCurrentDate
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class TambahData : AppCompatActivity() {
    private lateinit var binding: ActivityTambahDataBinding
    val DB = NoteRoomDatabase.getDatabase(this)
    var tanggal: String = getCurrentDate()

    var iID: Int = 0
    var iAddEdit: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTambahDataBinding.inflate(layoutInflater)
        setContentView(binding.root)

        iID = intent.getIntExtra("noteId", 0)
        iAddEdit = intent.getIntExtra("addEdit", 0)

        if (iAddEdit == 0) {
            binding.btnTambah.visibility = View.VISIBLE
            binding.btnUpdate.visibility = View.GONE
            binding.etJudul.isEnabled = true
        } else {
            binding.btnTambah.visibility = View.GONE
            binding.btnUpdate.visibility = View.VISIBLE
            binding.etJudul.isEnabled = false

            CoroutineScope(Dispatchers.IO).launch {
                val noteItem = DB.noteDao().getNode(iID)
                withContext(Dispatchers.Main) {
                    binding.etJudul.setText(noteItem.judul)
                    binding.etDeskripsi.setText(noteItem.deskripsi)
                }
            }
        }

        binding.btnTambah.setOnClickListener {
            CoroutineScope(Dispatchers.IO).launch {
                DB.noteDao().insert(
                    Note(
                        id = 0,
                        judul = binding.etJudul.text.toString(),
                        deskripsi = binding.etDeskripsi.text.toString(),
                        tanggal = tanggal
                    )
                )
                withContext(Dispatchers.Main) {
                    finish()
                }
            }
        }

        binding.btnUpdate.setOnClickListener {
            CoroutineScope(Dispatchers.IO).launch {
                DB.noteDao().update(
                    isi_judul = binding.etJudul.text.toString(),
                    isi_deskripsi = binding.etDeskripsi.text.toString(),
                    isi_id = iID
                )
                withContext(Dispatchers.Main) {
                    finish()
                }
            }
        }
    }
}
