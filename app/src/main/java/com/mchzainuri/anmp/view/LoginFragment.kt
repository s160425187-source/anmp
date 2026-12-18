package com.mchzainuri.anmp.view

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.mchzainuri.anmp.R
import com.mchzainuri.anmp.databinding.FragmentLoginBinding
import com.mchzainuri.anmp.viewmodel.HabitViewModel

class LoginFragment : Fragment(R.layout.fragment_login) {
    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: HabitViewModel

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentLoginBinding.bind(view)
        viewModel = ViewModelProvider(requireActivity())[HabitViewModel::class.java]

        // Bonus Poin: Auto-login jika session masih tersimpan
        if (viewModel.getActiveUser().isNotEmpty()) {
            findNavController().navigate(R.id.action_loginFragment_to_dashboardFragment)
            return
        }

        binding.btnLogin.setOnClickListener {
            val username = binding.etUsername.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            binding.tilUsername.error = null
            binding.tilPassword.error = null

            viewModel.login(username, password) { isSuccess ->
                if (isSuccess) {
                    findNavController().navigate(R.id.action_loginFragment_to_dashboardFragment)
                } else {
                    binding.tilUsername.error = "Username atau password salah!"
                    binding.tilPassword.error = "Username atau password salah!"
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}