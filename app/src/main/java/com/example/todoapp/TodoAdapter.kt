
package com.example.todoapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TodoAdapter(
    private val items: MutableList<Todo>,
    private val listener: Listener
) : RecyclerView.Adapter<TodoAdapter.VH>() {

    interface Listener {
        fun onEdit(position: Int)
        fun onDelete(position: Int)
    }

    inner class VH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        val btnEdit: ImageButton = itemView.findViewById(R.id.btnEdit)
        val btnDelete: ImageButton = itemView.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_todo, parent, false)
        return VH(view)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        holder.tvTitle.text = item.title
        holder.btnEdit.setOnClickListener { listener.onEdit(holder.adapterPosition) }
        holder.btnDelete.setOnClickListener { listener.onDelete(holder.adapterPosition) }
    }

    override fun getItemCount(): Int = items.size

    fun add(title: String) {
        items.add(Todo(title))
        notifyItemInserted(items.lastIndex)
    }

    fun update(position: Int, newTitle: String) {
        items[position].title = newTitle
        notifyItemChanged(position)
    }

    fun remove(position: Int) {
        items.removeAt(position)
        notifyItemRemoved(position)
    }

    fun getTitleAt(position: Int): String = items[position].title
}
