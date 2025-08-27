package com.ru.app.kubik.lesson3_m12.ui.onBoard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.ru.app.kubik.lesson3_m12.R
import com.ru.app.kubik.lesson3_m12.data.local.Pref
import com.ru.app.kubik.lesson3_m12.databinding.FragmentOnBoardBinding
import com.ru.app.kubik.lesson3_m12.ui.onBoard.adapter.OnBoardAdapter


class OnBoardFragment : Fragment() {

    private lateinit var binding: FragmentOnBoardBinding
    private lateinit var pref: Pref
    private val adapter: OnBoardAdapter = OnBoardAdapter(::onSkip, ::onStartBoard)

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentOnBoardBinding.inflate(inflater, container, false)
        pref = Pref(requireContext())
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        binding.viewPage.adapter = adapter

        binding.indicator.setViewPager(binding.viewPage)
        adapter.registerAdapterDataObserver(binding.indicator.adapterDataObserver)
    }

    private fun onSkip() {
        binding.viewPage.currentItem++
    }

    private fun onStartBoard() {
        findNavController().navigate(R.id.authFragment)
        pref.saveBoard(true)
    }
}