package com.roby.test1.ui

import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.roby.test1.R
import kotlinx.coroutines.flow.collectLatest

class UserActivity : ComponentActivity() {

    private val userViewModel: UserViewModel by viewModels()
    private lateinit var userAdapter: UserAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val recyclerView = findViewById<RecyclerView>(R.id.rvUsers)
        val progressBar = findViewById<ProgressBar>(R.id.progressBar)
        val tvError = findViewById<TextView>(R.id.tvError)

        recyclerView.layoutManager = LinearLayoutManager(this)
        userAdapter = UserAdapter(emptyList())
        recyclerView.adapter = userAdapter

        userViewModel.fetcUsers()

        lifecycleScope.launchWhenStarted {
            userViewModel.users.collectLatest { users ->
                if (users.isNotEmpty()) {
                    recyclerView.visibility = View.VISIBLE
                    tvError.visibility = View.GONE
                    userAdapter.setData(users)
                }
            }
        }

        lifecycleScope.launchWhenStarted {
            userViewModel.isLoading.collectLatest { loading ->
                progressBar.visibility = if (loading) View.VISIBLE else View.GONE
            }
        }

        lifecycleScope.launchWhenStarted {
            userViewModel.errorMessage.collectLatest { error ->
                if (error != null) {
                    recyclerView.visibility = View.GONE
                    tvError.visibility = View.VISIBLE
                    tvError.text = "Koneksi Terputus"
                }
            }
        }
    }
}
