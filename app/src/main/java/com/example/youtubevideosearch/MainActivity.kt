package com.example.youtubevideosearch

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var etSearch: EditText
    private lateinit var btnSearch: Button
    private lateinit var progressBar: ProgressBar
    private lateinit var tvMessage: TextView
    private lateinit var recyclerView: RecyclerView

    private val apiKey = "AIzaSyAEk7F_bbhTFUWxwJXDn5fzxviwCJYk7EY"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etSearch = findViewById(R.id.etSearch)
        btnSearch = findViewById(R.id.btnSearch)
        progressBar = findViewById(R.id.progressBar)
        tvMessage = findViewById(R.id.tvMessage)
        recyclerView = findViewById(R.id.recyclerView)

        recyclerView.layoutManager = LinearLayoutManager(this)

        btnSearch.setOnClickListener {
            val query = etSearch.text.toString().trim()

            if (query.isEmpty()) {
                tvMessage.text = "Please enter a search word"
            } else {
                searchVideos(query)
            }
        }
    }

    private fun searchVideos(query: String) {
        progressBar.visibility = View.VISIBLE
        tvMessage.text = ""
        recyclerView.adapter = null

        CoroutineScope(Dispatchers.IO).launch {
            try {
                val response = RetrofitClient.api.searchVideos(
                    query = query,
                    apiKey = apiKey
                )

                withContext(Dispatchers.Main) {
                    progressBar.visibility = View.GONE

                    if (response.isSuccessful) {
                        val videos = response.body()?.items ?: emptyList()

                        if (videos.isEmpty()) {
                            tvMessage.text = "No results found"
                        } else {
                            recyclerView.adapter = VideoAdapter(videos)
                        }
                    } else {
                        tvMessage.text = "API Error"
                    }
                }

            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    progressBar.visibility = View.GONE
                    tvMessage.text = "Network Error"
                }
            }
        }
    }
}