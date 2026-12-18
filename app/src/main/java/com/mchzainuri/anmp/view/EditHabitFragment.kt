package com.mchzainuri.anmp.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.mchzainuri.anmp.R
import com.mchzainuri.anmp.databinding.FragmentEditHabitBinding
import com.mchzainuri.anmp.model.Habit
import com.mchzainuri.anmp.viewmodel.HabitViewModel

interface EditHabitListener {
    fun onSubmitClick(habit: Habit?)
}

class EditHabitFragment : Fragment(), EditHabitListener {
    private var _binding: FragmentEditHabitBinding? = null
    private val binding get() = _binding!!
    private val viewModel: HabitViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentEditHabitBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.listener = this

        val iconOptions = listOf("Water", "Fitness", "Read", "Meditation")
        val spinnerAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            iconOptions
        )
        binding.spinnerIcon.adapter = spinnerAdapter

        val habitId = EditHabitFragmentArgs.fromBundle(requireArguments()).habitId
        viewModel.fetchHabitById(habitId)

        viewModel.selectedHabit.observe(viewLifecycleOwner) { habit ->
            if (habit != null && habit.id == habitId) {
                binding.habit = habit

                val selectedIndex = when (habit.iconResId) {
                    R.drawable.ic_water -> 0
                    R.drawable.ic_fitness -> 1
                    R.drawable.ic_book -> 2
                    else -> 3
                }
                binding.spinnerIcon.setSelection(selectedIndex)
            }
        }
    }

    override fun onSubmitClick(habit: Habit?) {
        if (habit == null) return

        if (habit.name.isBlank() || habit.description.isBlank() || habit.goal <= 0 || habit.unit.isBlank()) {
            Toast.makeText(requireContext(), "Semua field wajib diisi dengan benar!", Toast.LENGTH_SHORT).show()
            return
        }

        habit.iconResId = when (binding.spinnerIcon.selectedItem.toString()) {
            "Water" -> R.drawable.ic_water
            "Fitness" -> R.drawable.ic_fitness
            "Read" -> R.drawable.ic_book
            else -> R.drawable.ic_meditation
        }

        viewModel.updateHabit(habit) {
            Toast.makeText(requireContext(), "Habit berhasil diperbarui", Toast.LENGTH_SHORT).show()
            findNavController().popBackStack()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}