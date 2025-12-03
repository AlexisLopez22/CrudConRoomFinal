package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var db: AppDatabase
    private lateinit var adapter: TaskAdapter
    private lateinit var rvTasks: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        db = AppDatabase.getDatabase(this)
        rvTasks = findViewById<RecyclerView>(R.id.rvTasks)
        val fabAdd = findViewById<FloatingActionButton>(R.id.fabAdd)
        rvTasks.layoutManager = LinearLayoutManager(this)

        fabAdd.setOnClickListener {
            val intent = Intent(this, TaskFormActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        loadTasks()
    }

    private fun loadTasks() {
        val tasksList = db.taskDao().getAllTasks()

        adapter = TaskAdapter(tasksList,
            onEditClick = { task ->
                val intent = Intent(this, TaskFormActivity::class.java)
                intent.putExtra("TASK_ID", task.id)
                startActivity(intent)
            },
            onDeleteClick = { task ->
                db.taskDao().delete(task)
                loadTasks()
            }
        )
        rvTasks.adapter = adapter
    }
}