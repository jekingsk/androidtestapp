package com.shoray.androidtestapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.shoray.androidtestapp.databinding.ActivityHomePageBinding

class homePageActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomePageBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityHomePageBinding.inflate(layoutInflater)

        enableEdgeToEdge()
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )
            insets
        }

        // Load Home Fragment by default
        replaceFragment(homeFragment())

        binding.navHome.setOnItemSelectedListener {

            when (it.itemId) {

                R.id.navbtnHome -> {
                    replaceFragment(homeFragment())
                }

                R.id.navbtnMyapps -> {
                    replaceFragment(myAppsFragment())
                }

                R.id.navbtnProfile -> {
                    replaceFragment(profileFragment())
                }

                R.id.navbtnSettings -> {
                    replaceFragment(settingsFragment())
                }
            }
            true
        }
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.flHomepage, fragment)
            .commit()
    }
}