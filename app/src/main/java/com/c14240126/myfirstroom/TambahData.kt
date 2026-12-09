package com.c14240126.myfirstroom

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.c14240126.myfirstroom.database.Note
import com.c14240126.myfirstroom.database.NoteRoomDatabase
import com.c14240126.myfirstroom.databinding.ActivityTambahDataBinding
import com.c14240126.myfirstroom.helper.DateHelper.getCurrentDate
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.withContext

class TambahData : AppCompatActivity() {
    private lateinit var binding: ActivityTambahDataBinding
    val DB = NoteRoomDatabase.getDatabase(context = this)
    var tanggal: String = getCurrentDate()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTambahDataBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnTambah.setOnClickListener {
            CoroutineScope(context = Dispatchers.IO).async {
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
    }
}
