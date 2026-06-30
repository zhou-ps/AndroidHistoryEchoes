package com.example.androidhistoryechoes.view.activity

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.scopeNetLife
import com.drake.net.Get
import com.drake.net.utils.scopeNetLife
import com.example.androidhistoryechoes.R
import com.example.androidhistoryechoes.databinding.ActivityHistoryEchoesDetailBinding
import com.example.androidhistoryechoes.model.HistoryEchoes
import com.example.androidhistoryechoes.model.HistoryEchoesDetail
import com.example.androidhistoryechoes.network.Api

class HistoryEchoesDetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHistoryEchoesDetailBinding
    private lateinit var id: String
    companion object{
        fun start(context: Context, id: String) {
            val intent = Intent(context, HistoryEchoesDetailActivity::class.java)
            intent.putExtra("id", id)
            context.startActivity(intent)
        }
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityHistoryEchoesDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        id = intent.getStringExtra("id") !!
        scopeNetLife {
            try {
                val userInfo = Get<HistoryEchoesDetail>(Api.HISTORY_ECHOES_DETAIL) {
                    param("id", id)
                }.await()
                binding.tvYear.text = userInfo.data.year.toString()
                binding.tvData.text = "${userInfo.data.monthday}月${userInfo.data.day}日"
                binding.tvTitle.text = userInfo.data.title
                binding.tvContent.text = userInfo.data.content
            } catch (e: Exception) {
                // 打印完整异常堆栈，真机90%问题在这里
                Log.e("HistoryEchoesDetailActivity", "网络请求异常", e)
            }
        }
    }
}