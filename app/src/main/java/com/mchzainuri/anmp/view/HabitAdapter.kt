package com.mchzainuri.anmp.view

import android.content.res.ColorStateList
import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.mchzainuri.anmp.R
import com.mchzainuri.anmp.databinding.ItemHabitCardBinding
import com.mchzainuri.anmp.model.Habit

interface HabitClickListener {
    fun onProgressChange(habit: Habit, delta: Int)
    fun onTitleClick(habit: Habit)
}

class HabitAdapter(
    private var habits: List<Habit>,
    private val listener: HabitClickListener
) : RecyclerView.Adapter<HabitAdapter.HabitViewHolder>() {

    inner class HabitViewHolder(val binding: ItemHabitCardBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HabitViewHolder {
        val binding = ItemHabitCardBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return HabitViewHolder(binding)
    }

    override fun onBindViewHolder(holder: HabitViewHolder, position: Int) {
        val item = habits[position]
        with(holder.binding) {
            habit = item
            listener = this@HabitAdapter.listener

            // Atur ikon dan warna dinamis
            imgIcon.setImageResource(item.iconResId)
            if (item.isCompleted) {
                tvStatus.setBackgroundResource(R.drawable.bg_status_completed)
                progressBar.progressTintList = ColorStateList.valueOf(Color.parseColor("#4CAF50"))
            } else {
                tvStatus.setBackgroundResource(R.drawable.bg_status_in_progress)
                progressBar.progressTintList = ColorStateList.valueOf(Color.parseColor("#6200EE"))
            }

            executePendingBindings()
        }
    }

    override fun getItemCount(): Int = habits.size

    fun updateList(newList: List<Habit>) {
        habits = newList
        notifyDataSetChanged()
    }
}