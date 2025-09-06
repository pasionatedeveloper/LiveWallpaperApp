package com.ajssoftwares.livewallpeperx_hd__4k

import android.os.Bundle
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.ui.setupWithNavController
import com.ajssoftwares.livewallpeperx_hd__4k.databinding.ActivityMainBinding
import com.google.android.material.navigation.NavigationBarView

class MainActivity : AppCompatActivity(), NavigationBarView.OnItemSelectedListener {

    lateinit var binding : ActivityMainBinding

    var navController : NavController? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        initNavController()
        binding.bottomNav.setOnItemSelectedListener(this)

        navController?.let {
            binding.bottomNav.setupWithNavController(it)
        }

        navController?.let {
            binding.wallpaperFragToolbar.setupWithNavController(it)
        }
    }

    private fun initNavController() {
        val fragmentContainer = supportFragmentManager.findFragmentById(R.id.fragmentContainerView) as NavHostFragment
        navController = fragmentContainer.findNavController()
    }

    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        when(item.itemId){
            R.id.wallpaperItem->{
                navController?.navigate(R.id.homeFragment)
            }
            R.id.liveWallpaperItem->{
                navController?.navigate(R.id.liveWallpaperItem)
            }
            R.id.widgetsItem->{
                navController?.navigate(R.id.widgetsItem)
            }
            R.id.ringtonesItem->{
                navController?.navigate(R.id.ringtonesItem)
            }
            R.id.themesItem->{
                navController?.navigate(R.id.themesItem)
            }
        }
        return true
    }
}