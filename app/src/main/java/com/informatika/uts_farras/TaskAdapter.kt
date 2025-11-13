package com.informatika.uts_farras

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.informatika.uts_farras.R
import com.informatika.uts_farras.data.Task
import com.informatika.uts_farras.databinding.ItemTaskBinding

class TaskAdapter(
    private val onEdit: (Task) -> Unit,
    private val onDelete: (Task) -> Unit,
    private val onToggleDone: (Task) -> Unit
) : ListAdapter<Task, TaskAdapter.TaskViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val binding = ItemTaskBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return TaskViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class TaskViewHolder(private val b: ItemTaskBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(task: Task) {
            b.tvTitle.text = task.title
            b.tvDesc.text = task.description ?: ""
            b.cbDone.isChecked = task.isDone
            b.cbDone.setOnCheckedChangeListener { _, _ ->
                onToggleDone(task)
            }
            b.btnDelete.setOnClickListener {
                onDelete(task)
            }
            b.root.setOnClickListener {
                onEdit(task)
            }
            b.tvPriority.text = when (task.priority) {
                2 -> "High"
                1 -> "Medium"
                else -> "Low"
            }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<Task>() {
        override fun areItemsTheSame(oldItem: Task, newItem: Task) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Task, newItem: Task) = oldItem == newItem
    }
}
