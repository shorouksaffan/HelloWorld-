package com.example.shoroukapplication

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.shoroukapplication.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: ProductAdapter
    private lateinit var viewModel: MainViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val factory = MainViewModelFactory(ProductRepository())
        viewModel = ViewModelProvider(this, factory).get(MainViewModel::class.java)

        setupRecycler()
        observeViewModel()
        binding.swipeRefresh.setOnRefreshListener {
            viewModel.loadProducts()
        }

        viewModel.loadProducts()
    }

    private fun setupRecycler() {
        adapter = ProductAdapter(mutableListOf()) { product ->
            openDetail(product)
        }
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }

    private fun observeViewModel() {
        viewModel.products.observe(this) { products ->
            adapter.setItems(products)
        }
        viewModel.isLoading.observe(this) { isLoading ->
            binding.progressBar.visibility = if (isLoading) android.view.View.VISIBLE else android.view.View.GONE
            if (!isLoading) binding.swipeRefresh.isRefreshing = false
        }
        viewModel.error.observe(this) { err ->
            binding.tvError.visibility = if (err != null) android.view.View.VISIBLE else android.view.View.GONE
            binding.tvError.text = err ?: ""
        }
    }

    private fun openDetail(product: Product) {
        val intent = Intent(this, DetailActivity::class.java).apply {
            putExtra("product_id", product.id)
            putExtra("product_title", product.title)
            putExtra("product_desc", product.description)
            putExtra("product_price", product.price)
            putExtra("product_image", product.image)
        }
        startActivity(intent)
    }
}