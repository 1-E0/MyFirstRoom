package com.c14240126.myfirstroom

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.c14240126.myfirstroom.database.Note
import com.c14240126.myfirstroom.database.NoteRoomDatabase
import com.c14240126.myfirstroom.databinding.ActivityMainBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var DB: NoteRoomDatabase
    var arNote: MutableList<Note> = mutableListOf()

    // Stub adapter object
    var adapterN = AdapterStub()

    class AdapterStub {
        fun isiData(notes: List<Note>) {
            // Stub
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        DB = NoteRoomDatabase.getDatabase(this)

        binding.fabAdd.setOnClickListener {
            startActivity(Intent(this, TambahData::class.java))
        }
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
