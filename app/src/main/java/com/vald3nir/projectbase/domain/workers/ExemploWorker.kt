package com.vald3nir.projectbase.domain.workers

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import com.vald3nir.projectbase.repository.usecases.ExemploUseCase
import com.vald3nir.toolkit.core.services.analytics.AnalyticsHelper
import com.vald3nir.toolkit.core.services.threads.Dispatcher
import com.vald3nir.toolkit.core.services.threads.JobScope
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.suspendCancellableCoroutine
import java.util.concurrent.TimeUnit

@HiltWorker
internal class ExemploWorker @AssistedInject constructor(
    @Assisted private val appContext: Context,
    @Assisted workerParams: WorkerParameters,
    private val exemploUseCase: ExemploUseCase,
    @Dispatcher(JobScope.IO) private val ioDispatcher: CoroutineDispatcher,
    private val analyticsHelper: AnalyticsHelper,
) : CoroutineWorker(appContext, workerParams) {

    override suspend fun doWork(): Result = try {
        suspendCancellableCoroutine {
            GlobalScope.launch(ioDispatcher) {
                exemploUseCase.fillDatabase()
            }
        }
    } catch (e: Exception) {
        analyticsHelper.onLog("Dashboard sync worker error: ${e.message}")
        Result.retry()
    }

    companion object {
        private const val WORK_NAME = "ExemploWorker"
        private const val WORK_NAME_FOREGROUND = "ExemploWorkerForeground"

        fun scheduleSyncWork(context: Context) {
            val workManager = WorkManager.getInstance(context)
            val immediateRequest = OneTimeWorkRequestBuilder<ExemploWorker>().build()
            val periodicRequest = PeriodicWorkRequestBuilder<ExemploWorker>(
                15, // O WorkManager não permite PeriodicWork com intervalo de 1 segundo (o mínimo é 15 minutos).
                TimeUnit.MINUTES
            ).build()
            workManager.enqueueUniqueWork(
                WORK_NAME_FOREGROUND,
                ExistingWorkPolicy.KEEP,
                immediateRequest
            )
            workManager.enqueueUniquePeriodicWork(
                WORK_NAME,
                ExistingPeriodicWorkPolicy.KEEP,
                periodicRequest
            )
        }

        fun cancelSyncWork(context: Context) {
            WorkManager.getInstance(context).cancelUniqueWork(WORK_NAME)
            WorkManager.getInstance(context).cancelUniqueWork(WORK_NAME_FOREGROUND)
        }
    }
}