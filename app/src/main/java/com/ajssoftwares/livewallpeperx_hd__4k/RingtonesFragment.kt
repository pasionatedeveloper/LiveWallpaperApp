package com.ajssoftwares.livewallpeperx_hd__4k

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.ajssoftwares.livewallpeperx_hd__4k.databinding.FragmentRingtonesBinding


class RingtonesFragment : Fragment() {

    lateinit var binding: FragmentRingtonesBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        binding = FragmentRingtonesBinding.inflate(layoutInflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
    }
}