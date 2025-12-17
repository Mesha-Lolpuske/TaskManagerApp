package com.example.taskmanagerapp.ui

import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.taskmanagerapp.R
import com.example.taskmanagerapp.data.Task
import com.example.taskmanagerapp.data.TaskDatabaseHelper
import com.google.android.material.floatingactionbutton.FloatingActionButton

class TaskListFragment : Fragment() {

    private lateinit var db: TaskDatabaseHelper
    private lateinit var listView: ListView
    private lateinit var tasks: MutableList<Task>  // Store full Task objects

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(R.layout.fragment_task_list, container, false)

        db = TaskDatabaseHelper(requireContext())
        listView = view.findViewById(R.id.task_list)

        loadTasks() // Load tasks from database

        // Make the tasks clickable
        listView.setOnItemClickListener { _, _, position, _ ->
            val clickedTask = tasks[position]

            // Show task details in an AlertDialog
            AlertDialog.Builder(requireContext())
                .setTitle(clickedTask.title)
                .setMessage(clickedTask.description)
                .setPositiveButton("Delete") { _, _ ->
                    // Delete task from database
                    db.deleteTask(clickedTask.id)

                    // Remove from local list and refresh adapter
                    tasks.removeAt(position)
                    loadTasks()

                    Toast.makeText(requireContext(), "Task deleted", Toast.LENGTH_SHORT).show()
                }
                .setNegativeButton("Cancel", null)
                .show()
        }

        // Floating Action Button to add new task
        view.findViewById<FloatingActionButton>(R.id.fab_add).setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, AddTaskFragment())
                .addToBackStack(null)
                .commit()
        }

        return view
    }

    private fun loadTasks() {
        // Get all tasks from database
        tasks = db.getAllTasks().toMutableList()

        // Extract titles to show in ListView
        val titles = tasks.map { it.title }

        // Create and set ArrayAdapter
        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_list_item_1,
            titles
        )
        listView.adapter = adapter
    }
}
