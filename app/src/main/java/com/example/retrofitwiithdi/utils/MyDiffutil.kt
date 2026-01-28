package com.example.retrofitwiithdi.utils

import androidx.recyclerview.widget.DiffUtil
import com.example.retrofitwiithdi.model.PostItems

class MyDiffutil (val old : List<PostItems>, val new : List<PostItems>) : DiffUtil.Callback() {
    override fun getOldListSize(): Int {
        return old.size
    }

    override fun getNewListSize(): Int {
        return new.size
    }

    override fun areItemsTheSame(
        oldItemPosition: Int,
        newItemPosition: Int
    ): Boolean {
        return old[oldItemPosition] == new[newItemPosition]
    }

    override fun areContentsTheSame(
        oldItemPosition: Int,
        newItemPosition: Int
    ): Boolean {
        return when {
            old[oldItemPosition].id != new[newItemPosition].id -> {
                false
            }
            old[oldItemPosition].title != new[newItemPosition].title -> {
                false
            }
            old[oldItemPosition].body != new[newItemPosition].body -> {
                false
            }
            else -> true
        }
    }
}