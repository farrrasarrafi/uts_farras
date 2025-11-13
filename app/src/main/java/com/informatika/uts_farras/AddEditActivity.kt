package com.informatika.uts_farras

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.informatika.uts_farras.databinding.ActivityAddEditBinding
import com.informatika.uts_farras.data.Task
import com.informatika.uts_farras.viewmodel.TaskViewModel
import com.informatika.uts_farras.viewmodel.TaskViewModelFactory
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class AddEditActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_TASK_ID = "extra_task_id"
    }

    private lateinit var binding: ActivityAddEditBinding
    private lateinit var viewModel: TaskViewModel
    private var editingTaskId: Long? = null
    private var currentTask: Task? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddEditBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this, TaskViewModelFactory(application)).get(TaskViewModel::class.java)

        editingTaskId = intent?.getLongExtra(EXTRA_TASK_ID, -1L)?.takeIf { it != -1L }

        if (editingTaskId != null) {
            // load task
            CoroutineScope(Dispatchers.IO).launch {
                val t = viewModel.getById(editingTaskId!!)
                t?.let {
                    currentTask = it
                    runOnUiThread {
                        binding.etTitle.setText(it.title)
                        binding.etDesc.setText(it.description)
                        when (it.priority) {
                            2 -> binding.rgPriority.check(binding.rbHigh.id)
                            1 -> binding.rgPriority.check(binding.rbMedium.id)
                            else -> binding.rgPriority.check(binding.rbLow.id)
                        }
                    }
                }
            }
        } else {
            // new task default medium
            binding.rgPriority.check(binding.rbMedium.id)
        }

        binding.btnSave.setOnClickListener {
            val title = binding.etTitle.text?.toString()?.trim()
            val desc = binding.etDesc.text?.toString()?.trim()
            val priority = when (binding.rgPriority.checkedRadioButtonId) {
                binding.rbHigh.id -> 2
                binding.rbMedium.id -> 1
                else -> 0
            }
            if (title.isNullOrEmpty()) {
                Toast.makeText(this, "Title tidak boleh kosong", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (currentTask != null) {
                val updated = currentTask!!.copy(
                    title = title,
                    description = desc,
                    priority = priority
                )
                viewModel.update(updated)
                Toast.makeText(this, "Task diperbarui", Toast.LENGTH_SHORT).show()
            } else {
                val newTask = Task(
                    title = title,
                    description = desc,
                    priority = priority
                )
                viewModel.insert(newTask)
                Toast.makeText(this, "Task dibuat", Toast.LENGTH_SHORT).show()
            }
            finish()
        }
    }
}
