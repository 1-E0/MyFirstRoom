package com.c14240126.myfirstroom

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.c14240126.myfirstroom.database.Note
import com.c14240126.myfirstroom.database.NoteRoomDatabase
import com.c14240126.myfirstroom.databinding.ActivityMainBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var DB: NoteRoomDatabase
    private var arNote: MutableList<Note> = mutableListOf()
    private lateinit var adapterN: adapterNote

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        DB = NoteRoomDatabase.getDatabase(this)

        adapterN = adapterNote(arNote)
        binding.rvNotes.layoutManager = LinearLayoutManager(this)
        binding.rvNotes.adapter = adapterN

        binding.fabAdd.setOnClickListener {
            startActivity(Intent(this, TambahData::class.java))
        }

        adapterN.setOnItemClickCallback(object : adapterNote.OnItemClickCallback {
            override fun delData(note: Note) {
                CoroutineScope(Dispatchers.IO).launch {
                    DB.noteDao().delete(note)
                    arNote = DB.noteDao().selectAll()
                    withContext(Dispatchers.Main) {
                        adapterN.isiData(arNote)
                    }
                }
            }
        })
    }

    override fun onStart() {
        super.onStart()
        CoroutineScope(Dispatchers.Main).launch {
            arNote = DB.noteDao().selectAll()
            Log.d("data ROOM", arNote.toString())
            adapterN.isiData(arNote)
        }
    }
}
