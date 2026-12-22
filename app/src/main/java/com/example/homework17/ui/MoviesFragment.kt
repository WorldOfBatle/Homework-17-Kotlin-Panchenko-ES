package com.example.homework17.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.homework17.databinding.FragmentMoviesBinding

class MoviesFragment : Fragment() {

    private var _binding: FragmentMoviesBinding? = null
    private val binding get() = requireNotNull(_binding)

    private val showContentRunnable = Runnable { showContent() }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMoviesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.shimmerContainer.startShimmer()
        binding.root.postDelayed(showContentRunnable, LOADING_DELAY_MS)
    }

    // Заглушка загрузки: после задержки показываем содержимое экрана.
    private fun showContent() {
        binding.shimmerContainer.stopShimmer()
        binding.shimmerContainer.visibility = View.GONE
        binding.title.visibility = View.VISIBLE
    }

    override fun onDestroyView() {
        binding.root.removeCallbacks(showContentRunnable)
        super.onDestroyView()
        _binding = null
    }

    private companion object {
        const val LOADING_DELAY_MS = 2500L
    }
}