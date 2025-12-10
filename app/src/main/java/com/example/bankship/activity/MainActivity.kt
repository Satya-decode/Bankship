package com.example.bankship.activity

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.example.bankship.Adapter.FriendsAdapter
import com.example.bankship.Domain.Profile
import com.example.bankship.ViewModel.ProfileViewModel
import com.example.bankship.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var profile: Profile? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initPopular()
        initButtons()
        initBottomNav()

    }

    private fun initPopular() {
        binding.progressBar.visibility = View.VISIBLE
        binding.scrollView2.visibility = View.GONE

        val viewModel = ViewModelProvider(this)[ProfileViewModel::class.java]

        viewModel.profileLiveData.observe(this) { profile ->
            if (profile != null) {
                this.profile = profile
                binding.progressBar.visibility = View.GONE
                binding.scrollView2.visibility = View.VISIBLE

                binding.nameTxt.text = profile.profileName
                binding.totalTxt.text = profile.totalbalance
                binding.income.text = profile.income
                binding.outcome.text = profile.outcome

                Glide.with(this)
                    .load(profile.profileImage)
                    .into(binding.profileImg)

                Glide.with(this)
                    .load(profile.banner)
                    .into(binding.banner)

                binding.friendsList.layoutManager =
                    LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)

                binding.friendsList.adapter = FriendsAdapter(profile.friend)

                binding.detailLayout.setOnClickListener {
                    val intent = Intent(this, OverviewActivity::class.java)
                    intent.putExtra("object", profile)
                    startActivity(intent)
                }
            }
        }
    }

    private fun initButtons() {

        binding.sendBanner.setOnClickListener {
            startActivity(Intent(this, SendActivity::class.java))
        }

        binding.receiveBanner.setOnClickListener {
            startActivity(Intent(this, ReceiveActivity::class.java))
        }

        binding.convertBanner.setOnClickListener {
            startActivity(Intent(this, ConvertActivity::class.java))
        }
    }

    private fun initBottomNav() {

        binding.bottomNav.selectedItemId = com.example.bankship.R.id.nav_home

        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {

                com.example.bankship.R.id.nav_home -> true

                com.example.bankship.R.id.nav_market -> {
                    startActivity(Intent(this, MarketActivity::class.java))
                    overridePendingTransition(0, 0)
                    true
                }

                com.example.bankship.R.id.nav_trade -> {
                    startActivity(Intent(this, TradeActivity::class.java))
                    overridePendingTransition(0, 0)
                    true
                }

                com.example.bankship.R.id.nav_chart -> {
                    startActivity(Intent(this, ChartActivity::class.java))
                    overridePendingTransition(0, 0)
                    true
                }

                com.example.bankship.R.id.nav_profile -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    overridePendingTransition(0, 0)
                    true
                }

                else -> false
            }
        }
    }
}
