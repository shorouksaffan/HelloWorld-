package com.example.shoroukapplication


import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.shoroukapplication.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val title = intent.getStringExtra("product_title")
        val desc = intent.getStringExtra("product_desc")
        val price = intent.getDoubleExtra("product_price", 0.0)
        val image = intent.getStringExtra("product_image")

        binding.tvDetailTitle.text = title
        binding.tvDetailPrice.text = "EGP $price"
        binding.tvDetailDescription.text = desc
        Glide.with(this).load(image).into(binding.imgDetail)
    }
}