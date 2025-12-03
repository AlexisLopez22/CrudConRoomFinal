package com.example.myapplication

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class TaskFormActivity : AppCompatActivity() {

    private lateinit var db: AppDatabase
    private var taskId: Int = 0
    private var isEditMode = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_task__form)

        db = AppDatabase.getDatabase(this)

        val etTitle = findViewById<EditText>(R.id.etTitle)
        val etDesc = findViewById<EditText>(R.id.etDescription)
        val cbCompleted = findViewById<CheckBox>(R.id.cbCompleted)
        val btnSave = findViewById<Button>(R.id.btnSave)

        if (intent.hasExtra("TASK_ID")) {
            isEditMode = true
            taskId = intent.getIntExtra("TASK_ID", 0)

            // Cargar los datos de la tarea existente
            val task = db.taskDao().getTaskById(taskId)
            etTitle.setText(task.title)
            etDesc.setText(task.description)
            cbCompleted.isChecked = task.isCompleted

            // Mostrar opciones de edición
            cbCompleted.visibility = View.VISIBLE
            btnSave.text = "Actualizar"
        }

        btnSave.setOnClickListener {
            val title = etTitle.text.toString().trim()
            val desc = etDesc.text.toString().trim()
            val isCompleted = cbCompleted.isChecked

            if (title.isEmpty()) {
                etTitle.error = "El título es obligatorio"
                return@setOnClickListener
            }

            val task = Task(
                id = if (isEditMode) taskId else 0,
                title = title,
                description = desc,

                createdAt = if (isEditMode) db.taskDao().getTaskById(taskId).createdAt else System.currentTimeMillis(),
                isCompleted = isCompleted
            )

            if (isEditMode) {
                db.taskDao().update(task)
                Toast.makeText(this, "Tarea Actualizada", Toast.LENGTH_SHORT).show()
            } else {
                db.taskDao().insert(task)
                Toast.makeText(this, "Tarea Guardada", Toast.LENGTH_SHORT).show()
            }
            finish()
        }
    }
}