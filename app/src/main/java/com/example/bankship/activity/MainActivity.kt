package com.example.bankship.activity

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.example.bankship.Adapter.FriendsAdapter
import com.example.bankship.ViewModel.ProfileViewModel
import com.example.bankship.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initPopular()

        binding.detailLayout.setOnClickListener {
            startActivity(
                Intent(
                    this@MainActivity,
                    OverviewActivity::class.java
                )
            )
        }
    }
    private fun initPopular() {
        binding.progressBar.visibility = View.VISIBLE
        binding.scrollView2.visibility = View.GONE

        val viewModel = ViewModelProvider(this)[ProfileViewModel::class.java]

        viewModel.profileLiveData.observe(this) { profile ->
            if (profile != null) {
                binding.progressBar.visibility = View.GONE
                binding.scrollView2.visibility = View.VISIBLE

                binding.nameTxt.text = profile.profileName
                binding.totalTxt.text = profile.totalbalance
                binding.income.text = profile.income
                binding.outcome.text = profile.outcome

                Glide.with(this@MainActivity)
                    .load(profile.profileImage)
                    .into(binding.profileImg)

                Glide.with(this@MainActivity)
                    .load(profile.banner)
                    .into(binding.banner)

                binding.friendsList.layoutManager = LinearLayoutManager(
                    this,
                    LinearLayoutManager.HORIZONTAL,
                    false
                )
                binding.friendsList.adapter = FriendsAdapter(profile.friend)
                binding.detailLayout.setOnClickListener {

                    val intent = Intent(this@MainActivity, OverviewActivity::class.java)
                    intent.putExtra("object",profile)
                    startActivity(intent)
                }
            }
        }
    }
}