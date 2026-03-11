package com.example.trendwire

import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.trendwire.databinding.ActivityMainBinding
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: NewsAdapter
    private val articles = ArrayList<Articles>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // RecyclerView setup
        adapter = NewsAdapter(this, articles)
        binding.newsList.layoutManager = LinearLayoutManager(this)
        binding.newsList.adapter = adapter

        // Load news on start
        loadNews()

        // Swipe to refresh
        binding.refresh.setOnRefreshListener {
            loadNews(isRefreshing = true)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun loadNews(isRefreshing: Boolean = false) {
        if (!isRefreshing) {
            binding.ProgressBar.visibility = View.VISIBLE
        }

        val retrofit = Retrofit.Builder()
            .baseUrl("https://newsapi.org/") // ✅ note the trailing slash
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val c = retrofit.create(NewsCallable::class.java)

        c.GetNews().enqueue(object : Callback<News> {
            override fun onResponse(call: Call<News>, response: Response<News>) {
                binding.ProgressBar.visibility = View.GONE
                binding.refresh.isRefreshing = false
                binding.newsList.scrollToPosition(0)// stop swipe animation

                val news = response.body()
                articles.clear()
                news?.articles?.let { articles.addAll(it) }
                adapter.notifyDataSetChanged()
                binding.newsList.scrollToPosition(0)
            }

            override fun onFailure(call: Call<News>, t: Throwable) {
                binding.ProgressBar.visibility = View.GONE
                binding.refresh.isRefreshing = false
                Log.d("trace", "Error: ${t.message}")
            }
        })
    }
}
