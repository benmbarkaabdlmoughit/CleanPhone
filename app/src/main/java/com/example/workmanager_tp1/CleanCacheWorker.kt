package com.example.workmanager_tp1

import android.content.Context
import android.util.Log
import androidx.work.WorkerParameters
import androidx.work.Worker
import androidx.work.workDataOf

class CleanCacheWorker
    (context : Context,
     params : WorkerParameters): Worker(context , params)
{
    override fun doWork(): Result {

        val dossier = inputData.getString("folder")
            ?: return Result.failure()

        val deleted = (10..50).random()
        for (i in 1..deleted){
            Thread.sleep(100)
        }

        Log.d("dossier suprimer " , "$deleted fichiers supprimés, $dossier")
        return Result.success(workDataOf("deleted" to deleted))
    }
}