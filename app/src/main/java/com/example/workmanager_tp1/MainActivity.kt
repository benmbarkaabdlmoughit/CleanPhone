package com.example.workmanager_tp1

import java.util.concurrent.TimeUnit
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.work.Constraints
import androidx.work.WorkManager
import androidx.work.WorkInfo
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.workDataOf


class MainActivity : AppCompatActivity() {

    private lateinit var btn1 : Button
    private lateinit var btn2 : Button
    private lateinit var texte : TextView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        btn1 = findViewById(R.id.btn1)
        btn2 = findViewById(R.id.btn2)
        texte = findViewById(R.id.texte)

        btn1.setOnClickListener {
            Nettoyer()
        }

        btn2.setOnClickListener {

        }

    }

    private fun Nettoyer(){
        val constriants = Constraints.Builder()
            .setRequiresCharging(true)
            .setRequiresBatteryNotLow(true)
            .build()

        val request = OneTimeWorkRequestBuilder<CleanCacheWorker>()
            .setInputData(workDataOf("folder" to "Images "))
            .setConstraints(constriants)
            .setInitialDelay(5, TimeUnit.SECONDS)
            .build()

        WorkManager.getInstance(this).enqueue(request)

        val wm = WorkManager.getInstance(this)
        wm.getWorkInfoByIdLiveData(request.id)
            .observe(this){ info ->
                if (info == null) return@observe
                texte.text = "Etat : ${info.state}"
                if (info.state == WorkInfo.State.SUCCEEDED){
                    val deleted = info.outputData
                        .getInt("deleted", 0)
                    texte.text = "$deleted fichiers supprimés "
                }
            }
    }
}