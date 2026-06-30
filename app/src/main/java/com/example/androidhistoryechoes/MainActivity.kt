package com.example.androidhistoryechoes

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.androidhistoryechoes.databinding.ActivityMainBinding
import com.example.androidhistoryechoes.view.activity.HistoryEchoesDetailActivity
import com.example.androidhistoryechoes.view.adpater.HistoryEchoesAdapter
import com.example.androidhistoryechoes.viewmodel.MainViewModel
import com.google.android.material.datepicker.MaterialDatePicker
import java.text.SimpleDateFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val mainViewModel: MainViewModel by viewModels()
    private val adapter = HistoryEchoesAdapter()
    private var selectedDateTime = System.currentTimeMillis()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.e("MainActivity", "==========页面成功执行onCreate了！")
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val simpleDateFormat = SimpleDateFormat("MM月dd日", Locale.getDefault())
        binding.tvDate.text = simpleDateFormat.format(System.currentTimeMillis())
        adapter.setOnItemHistoryEchoesClickListener { view, data ->
            // 这里是你真正要执行的点击逻辑
            HistoryEchoesDetailActivity.start(this, data.id)
        }
        binding.rvHistoryEchoes.adapter = adapter
        mainViewModel.getHistoryEchoesList(binding.tvDate.text.toString())

        mainViewModel.historyEchoesListLiveData.observe(this) {
            adapter.mData = it
        }

        binding.tvDate.setOnClickListener {
            showDatePickerDialog()
        }
    }

    private fun showDatePickerDialog() {
        val picker = MaterialDatePicker.Builder.datePicker()
            .setTitleText("选择日期")
            .setSelection(selectedDateTime)
            .build()
        picker.addOnPositiveButtonClickListener {
            selectedDateTime = it
            val simpleDateFormat = SimpleDateFormat("MM月dd日", Locale.getDefault())
            binding.tvDate.text = simpleDateFormat.format(selectedDateTime)
            mainViewModel.getHistoryEchoesList(binding.tvDate.text.toString())
        }
        picker.show(supportFragmentManager, "date_picker")
    }
}