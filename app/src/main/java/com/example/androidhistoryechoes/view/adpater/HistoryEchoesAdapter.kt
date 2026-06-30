package com.example.androidhistoryechoes.view.adpater

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.androidhistoryechoes.databinding.ItemHistoryEchoesBinding
import com.example.androidhistoryechoes.model.Data

class HistoryEchoesAdapter : RecyclerView.Adapter<HistoryEchoesAdapter.ViewHolder>() {
    var mData:List<Data> = mutableListOf()
        set(value) {
            field = value
            notifyDataSetChanged()
        }

    private var mOnItemHistoryEchoesClickListener: (view: View, model:Data) -> Unit= { _, _ -> }

    fun setOnItemHistoryEchoesClickListener(onItemHistoryEchoesClickListener: (view: View, model:Data) -> Unit){
        mOnItemHistoryEchoesClickListener = onItemHistoryEchoesClickListener
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val binding = ItemHistoryEchoesBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        var model = mData[position]
        holder.bindData( model)
    }

    override fun getItemCount() = mData.size

    inner class ViewHolder(private  val binding: ItemHistoryEchoesBinding) :
        RecyclerView.ViewHolder(binding.root) {

            fun bindData(model: Data) {
                binding.tvYear.text = model.year.toString()
                binding.tvTitle.text = model.title
                binding.root.setOnClickListener {
                    mOnItemHistoryEchoesClickListener.invoke(it, model)
                }
            }

    }
}