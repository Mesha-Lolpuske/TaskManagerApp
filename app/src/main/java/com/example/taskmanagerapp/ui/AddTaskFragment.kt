package com.example.taskmanagerapp.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.taskmanagerapp.R
import com.example.taskmanagerapp.data.Task
import com.example.taskmanagerapp.data.TaskDatabaseHelper

class AddTaskFragment : Fragment() {

    private lateinit var db: TaskDatabaseHelper

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(R.layout.fragment_add_task, container, false)
        db = TaskDatabaseHelper(requireContext())

        val title = view.findViewById<EditText>(R.id.task_title)
        val desc = view.findViewById<EditText>(R.id.task_desc)
        val save = view.findViewById<Button>(R.id.btn_save)

        save.setOnClickListener {
            if (title.text.isNotEmpty()) {
                db.insertTask(Task(title = title.text.toString(), description = desc.text.toString()))
                Toast.makeText(requireContext(), "Task Saved", Toast.LENGTH_SHORT).show()
                parentFragmentManager.popBackStack()
            } else {
                Toast.makeText(requireContext(), "Title required", Toast.LENGTH_SHORT).show()
            }
        }

        return view
    }
}
