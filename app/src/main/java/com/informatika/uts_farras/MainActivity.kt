package com.informatika.uts_farras

import android.content.Intent
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.informatika.uts_farras.databinding.ActivityMainBinding
import com.informatika.uts_farras.data.Task
import com.informatika.uts_farras.viewmodel.TaskViewModel
import com.informatika.uts_farras.viewmodel.TaskViewModelFactory
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: TaskViewModel
    private lateinit var adapter: TaskAdapter

    private val addEditLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) {
        // no-op, LiveData updates will refresh UI
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this, TaskViewModelFactory(application)).get(TaskViewModel::class.java)

        adapter = TaskAdapter(
            onEdit = { task -> openEdit(task) },
            onDelete = { task -> viewModel.delete(task) },
            onToggleDone = { task ->
                val updated = task.copy(isDone = !task.isDone)
                viewModel.update(updated)
            }
        )

        binding.rvTasks.layoutManager = LinearLayoutManager(this)
        binding.rvTasks.adapter = adapter

        viewModel.allTasks.observe(this) { tasks ->
            adapter.submitList(tasks)
        }

        binding.fabAdd.setOnClickListener {
            val intent = Intent(this, AddEditActivity::class.java)
            addEditLauncher.launch(intent)
        }
    }

    private fun openEdit(task: Task) {
        val intent = Intent(this, AddEditActivity::class.java).apply {
            putExtra(AddEditActivity.EXTRA_TASK_ID, task.id)
        }
        addEditLauncher.launch(intent)
    }
}
