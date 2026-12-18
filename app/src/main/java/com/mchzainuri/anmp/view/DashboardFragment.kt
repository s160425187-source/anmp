package com.mchzainuri.anmp.view

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.mchzainuri.anmp.R
import com.mchzainuri.anmp.databinding.FragmentDashboardBinding
import com.mchzainuri.anmp.model.Habit
import com.mchzainuri.anmp.viewmodel.HabitViewModel

class DashboardFragment : Fragment(R.layout.fragment_dashboard), HabitClickListener {
    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!
    private val viewModel: HabitViewModel by activityViewModels()
    private lateinit var adapter: HabitAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentDashboardBinding.bind(view)

        adapter = HabitAdapter(emptyList(), this)

        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter
        binding.btnLogout.setOnClickListener {
            viewModel.logout()
            findNavController().navigate(R.id.action_dashboardFragment_to_loginFragment)
        }

        viewModel.habits.observe(viewLifecycleOwner) { list ->
            adapter.updateList(list)
        }

        binding.fabAdd.setOnClickListener {
            findNavController().navigate(R.id.action_dashboardFragment_to_createHabitFragment)
        }

        viewModel.fetchHabits()
    }

    override fun onProgressChange(habit: Habit, delta: Int) {
        viewModel.updateProgress(habit.id, delta)
    }

    override fun onTitleClick(habit: Habit) {
        val action =
            DashboardFragmentDirections.actionDashboardFragmentToEditHabitFragment(habit.id)
        findNavController().navigate(action)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
