package com.example.androidhistoryechoes.viewmodel

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.scopeNetLife
import com.drake.net.Get
import com.example.androidhistoryechoes.model.Data
import com.example.androidhistoryechoes.model.HistoryEchoes
import com.example.androidhistoryechoes.network.Api

class MainViewModel : ViewModel() {
    val historyEchoesListLiveData = MutableLiveData<List<Data>>()
    fun getHistoryEchoesList(time: String) {
        val pair = extractMonthAndDay(time)
        val month = pair.first
        val day = pair.second
        scopeNetLife {
            try {
                val userInfo = Get<HistoryEchoes>(Api.HISTORY_ECHOES) {
                    param("month", month)
                    param("day", day)
                }.await()
                historyEchoesListLiveData.postValue(userInfo.data)
            } catch (e: Exception) {
                // 打印完整异常堆栈，真机90%问题在这里
                Log.e("MainViewModel", "网络请求异常", e)
            }
        }
    }

    private fun extractMonthAndDay(time: String): Pair<Int, Int> {
        val parts = time.split("月", "日")
        val month = parts[0].toInt()
        val day = parts[1].toInt()
        return Pair(month, day)
    }
}