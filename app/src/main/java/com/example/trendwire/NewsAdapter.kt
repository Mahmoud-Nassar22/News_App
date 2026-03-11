package com.example.trendwire

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.trendwire.databinding.ArticleListViewBinding

class NewsAdapter(
    private val activity: Activity,
    private val articles: ArrayList<Articles>
) : RecyclerView.Adapter<NewsAdapter.NewsViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NewsViewHolder {
        val binding = ArticleListViewBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return NewsViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NewsViewHolder, position: Int) {
        val article = articles[position]

        // 📰 Set title
        holder.binding.articleText.text = article.title

        // 🖼 Load image with Glide
        Glide.with(holder.itemView.context)
            .load(article.urlToImage)
            .into(holder.binding.articleImage)

        // 🌐 Open article in browser when card is clicked
        holder.itemView.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(article.url))
            activity.startActivity(intent)
        }

        // 📤 Share button
        holder.binding.shareFb.setOnClickListener {
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_SUBJECT, "Check out this article")
                putExtra(Intent.EXTRA_TEXT, article.url)
            }
            activity.startActivity(Intent.createChooser(shareIntent, "Share via"))
        }
    }

    override fun getItemCount() = articles.size

    class NewsViewHolder(val binding: ArticleListViewBinding) :
        RecyclerView.ViewHolder(binding.root)
}
