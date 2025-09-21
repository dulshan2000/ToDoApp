
package com.example.todoapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity(), TodoAdapter.Listener {

    private lateinit var etTodo: EditText
    private lateinit var btnAdd: Button
    private lateinit var rvTodos: RecyclerView
    private lateinit var adapter: TodoAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etTodo = findViewById(R.id.etTodo)
        btnAdd = findViewById(R.id.btnAdd)
        rvTodos = findViewById(R.id.rvTodos)

        adapter = TodoAdapter(mutableListOf(), this)
        rvTodos.layoutManager = LinearLayoutManager(this)
        rvTodos.adapter = adapter

        btnAdd.setOnClickListener {
            val text = etTodo.text.toString().trim()
            if (text.isNotEmpty()) {
                adapter.add(text)
                etTodo.text.clear()
            } else {
                etTodo.error = "Enter a todo"
            }
        }
    }

    override fun onEdit(position: Int) {
        val currentTitle = adapter.getTitleAt(position)
        val input = EditText(this).apply { setText(currentTitle) }

        AlertDialog.Builder(this)
            .setTitle("Edit Todo")
            .setView(input)
            .setPositiveButton("Save") { _, _ ->
                val newTitle = input.text.toString().trim()
                if (newTitle.isNotEmpty()) {
                    adapter.update(position, newTitle)
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    override fun onDelete(position: Int) {
        AlertDialog.Builder(this)
            .setMessage("Delete this todo?")
            .setPositiveButton("Delete") { _, _ -> adapter.remove(position) }
            .setNegativeButton("Cancel", null)
            .show()
    }
}
