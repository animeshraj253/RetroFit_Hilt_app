package com.example.retrofitwiithdi.utils

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.retrofitwiithdi.databinding.CustomPostItemBinding
import com.example.retrofitwiithdi.model.PostItems

class MyAdapter (var listPost : List<PostItems>) : RecyclerView.Adapter<MyAdapter.MyViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val view = CustomPostItemBinding.inflate(LayoutInflater.from(parent.context),parent , false)
        return MyViewHolder(view)
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val d = listPost[position]
        holder.binding.textViewTitleCard.text = d.title
        holder.binding.textViewBody.text = d.body
    }

    override fun getItemCount(): Int {
        return listPost.size
    }

    inner class MyViewHolder(val binding : CustomPostItemBinding): RecyclerView.ViewHolder(binding.root)

    fun updateRecycler(newList : List<PostItems>){
        val diffutil = MyDiffutil(listPost , newList)
        val diff = DiffUtil.calculateDiff(diffutil)
        listPost = newList
        diff.dispatchUpdatesTo(this)
    }
}