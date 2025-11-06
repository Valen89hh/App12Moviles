package com.tecsup.app11

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.tecsup.app11.model.Place

class MainActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        recyclerView = findViewById(R.id.recyclerPlaces)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val places = listOf(
            Place(
                "Chan Chan",
                "Ciudad de adobe más grande de América precolombina, ubicada en Trujillo.",
                -8.1091, -79.0581,
                R.drawable.ic_launcher_foreground
            ),
            Place(
                "Señor de Sipán",
                "Importante sitio arqueológico mochica ubicado en Lambayeque.",
                -6.7720, -79.8570,
                R.drawable.ic_launcher_foreground
            )
        )

        val adapter = PlaceAdapter(places) { place ->
            val intent = Intent(this, MapActivity::class.java)
            intent.putExtra("name", place.name)
            intent.putExtra("lat", place.latitude)
            intent.putExtra("lng", place.longitude)
            startActivity(intent)
        }

        recyclerView.adapter = adapter
    }
}