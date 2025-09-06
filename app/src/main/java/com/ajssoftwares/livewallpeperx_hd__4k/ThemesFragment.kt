package com.ajssoftwares.livewallpeperx_hd__4k

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.ajssoftwares.livewallpeperx_hd__4k.databinding.FragmentThemesBinding


class ThemesFragment : Fragment() {

    lateinit var binding: FragmentThemesBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentThemesBinding.inflate(layoutInflater)
        return binding.root
    }
}