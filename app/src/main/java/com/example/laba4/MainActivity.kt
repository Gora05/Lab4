package com.example.laba4

import android.os.Bundle
import android.view.MenuItem
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.drawerlayout.widget.DrawerLayout
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavController
import androidx.navigation.findNavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.*
import com.example.laba4.databinding.ActivityMainBinding
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController
    private lateinit var drawerLayout: DrawerLayout
    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var mainViewModel: MainViewModel
    private lateinit var sharedViewModel: SharedViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navController = navHostFragment.navController

        drawerLayout = binding.drawerLayout
        if (resources.configuration.smallestScreenWidthDp >= 600) {
            drawerLayout.setDrawerLockMode(DrawerLayout.LOCK_MODE_LOCKED_OPEN)
            supportActionBar?.setDisplayHomeAsUpEnabled(false)
            drawerLayout.open()
        } else {
            drawerLayout.setDrawerLockMode(DrawerLayout.LOCK_MODE_UNLOCKED)
        }

        appBarConfiguration = AppBarConfiguration(
            setOf(R.id.homeFragment, R.id.categoriesFragment, R.id.aboutFragment),
            drawerLayout
        )
        setupActionBarWithNavController(navController, appBarConfiguration)

        binding.bottomNav.setupWithNavController(navController)

        val navView = binding.navView
        navView.setNavigationItemSelectedListener { menuItem ->
            handleDrawerItemClick(menuItem)
            true
        }

        mainViewModel = ViewModelProvider(this)[MainViewModel::class.java]
        mainViewModel.isDrawerOpen.observe(this) { isOpen ->
            if (isOpen) drawerLayout.open() else drawerLayout.close()
        }
        drawerLayout.addDrawerListener(object : DrawerLayout.DrawerListener {
            override fun onDrawerOpened(drawerView: View) { mainViewModel.setDrawerOpen(true) }
            override fun onDrawerClosed(drawerView: View) { mainViewModel.setDrawerOpen(false) }
            override fun onDrawerSlide(drawerView: View, slideOffset: Float) {}
            override fun onDrawerStateChanged(newState: Int) {}
        })

        sharedViewModel = ViewModelProvider(this)[SharedViewModel::class.java]
    }

    private fun handleDrawerItemClick(item: MenuItem) {
        when (item.itemId) {
            R.id.nav_coffee -> navigateToCategory(1)
            R.id.nav_restaurants -> navigateToCategory(2)
            R.id.nav_parks -> navigateToCategory(3)
            R.id.nav_shopping -> navigateToCategory(4)
            R.id.nav_kids -> navigateToCategory(5)
            R.id.aboutFragment -> navController.navigate(R.id.aboutFragment)
            R.id.settingsFragment -> navController.navigate(R.id.settingsFragment)
        }
        drawerLayout.closeDrawers()
    }

    private fun navigateToCategory(categoryId: Int) {
        sharedViewModel.selectCategory(categoryId)
        navController.navigate(R.id.categoryDetailFragment)
    }

    override fun onSupportNavigateUp(): Boolean {
        return NavigationUI.navigateUp(navController, appBarConfiguration)
    }
}