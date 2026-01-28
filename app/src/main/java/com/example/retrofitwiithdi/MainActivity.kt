package com.example.retrofitwiithdi

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.retrofitwiithdi.databinding.ActivityMainBinding
import com.example.retrofitwiithdi.model.PostItems
import com.example.retrofitwiithdi.utils.MyAdapter
import com.example.retrofitwiithdi.utils.PostViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    val b : ActivityMainBinding by lazy {
        ActivityMainBinding.inflate(layoutInflater)
    }

    val viewModel : PostViewModel by viewModels()
    var postData: List<PostItems> = emptyList()

    val adapters : MyAdapter by lazy {
        MyAdapter(emptyList())
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(b.root)

        b.recyclerView.layoutManager = LinearLayoutManager(this)
        b.recyclerView.setHasFixedSize(true)


        viewModel.post.observe(this){
            postData = it
            adapters.updateRecycler(postData)
            b.recyclerView.adapter = adapters
        }


    }
}