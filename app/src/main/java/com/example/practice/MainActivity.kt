package com.example.practice

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import androidx.fragment.app.Fragment

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
      val btnView=findViewById<BottomNavigationView>(R.id.nav)
        replaceframewithfragment(HomeFragment())
    btnView.setOnItemSelectedListener {
        when(it.itemId){
            R.id.home->replaceframewithfragment(HomeFragment())
            R.id.search->replaceframewithfragment(SreachFragment())
            R.id.profile->replaceframewithfragment(ProfileFragment())
        }
        true
    }
        }
    private fun replaceframewithfragment(frag:Fragment){
        val fragmentManager=supportFragmentManager
        val fragmentTransaction=fragmentManager.beginTransaction()
        fragmentTransaction.replace(R.id.frame,frag)
        fragmentTransaction.commit()
    }
    }
