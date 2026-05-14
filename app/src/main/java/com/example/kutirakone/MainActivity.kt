package com.example.kutirakone

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var fabAdd: FloatingActionButton
    private val list = mutableListOf<Fabric>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        // 🔥 Initialize views
        recyclerView = findViewById(R.id.recyclerView)
        fabAdd = findViewById(R.id.fabAdd)

        // 🔥 Grid layout (2 columns)
        recyclerView.layoutManager = GridLayoutManager(this, 2)

        // 🔥 FAB click → Upload screen
        fabAdd.setOnClickListener {
            startActivity(Intent(this, UploadActivity::class.java))
        }

        // Load data
        loadData()
    }

    // 🔥 AUTO REFRESH WHEN COMING BACK FROM UPLOAD
    override fun onResume() {
        super.onResume()
        loadData()
    }

    private fun loadData() {

        val db = FirebaseFirestore.getInstance()

        db.collection("fabrics")
            .get()
            .addOnSuccessListener { result ->

                list.clear()
                list.addAll(result.toObjects(Fabric::class.java))

                recyclerView.adapter = FabricAdapter(list)

                Toast.makeText(this, "Data loaded: ${list.size}", Toast.LENGTH_SHORT).show()
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_LONG).show()
            }
    }
}