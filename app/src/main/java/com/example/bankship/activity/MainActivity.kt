package com.example.bankship.activity

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.example.bankship.Adapter.FriendsAdapter
import com.example.bankship.Domain.Profile
import com.example.bankship.ViewModel.ProfileViewModel
import com.example.bankship.databinding.ActivityMainBinding
import java.text.NumberFormat
import java.util.Locale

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
        val viewModel = ViewModelProvider(this)[ProfileViewModel::class.java]

        viewModel.profileLiveData.observe(this) { profile ->
            if (profile != null) {
                this.profile = profile

                binding.nameTxt.text = profile.profileName

                // Format the currency values to match the design
                val currencyFormat = NumberFormat.getCurrencyInstance(Locale.US)
                try {
                    binding.totalTxt.text = currencyFormat.format(profile.totalbalance.toDouble())
                    binding.income.text = currencyFormat.format(profile.income.toDouble())
                    binding.outcome.text = currencyFormat.format(profile.outcome.toDouble())
                } catch (e: NumberFormatException) {
                    // Fallback in case the data is not a valid number
                    binding.totalTxt.text = profile.totalbalance
                    binding.income.text = profile.income
                    binding.outcome.text = profile.outcome
                }

                Glide.with(this)
                    .load(profile.profileImage)
                    .into(binding.profileImg)

                binding.friendsList.layoutManager =
                    LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)

                binding.friendsList.adapter = FriendsAdapter(profile.friend)

                // Set the click listener on the balance card to navigate to the overview
                binding.balanceCard.setOnClickListener {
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
        binding.homeBtn.setOnClickListener {
            // Already on the home screen
        }

        binding.marketBtn.setOnClickListener {
            startActivity(Intent(this, MarketActivity::class.java))
            overridePendingTransition(0, 0)
        }

        binding.tradeBtn.setOnClickListener {
            startActivity(Intent(this, TradeActivity::class.java))
            overridePendingTransition(0, 0)
        }

        binding.chartBtn.setOnClickListener {
            startActivity(Intent(this, ChartActivity::class.java))
            overridePendingTransition(0, 0)
        }

        binding.profileBtn.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
            overridePendingTransition(0, 0)
        }
    }
}
