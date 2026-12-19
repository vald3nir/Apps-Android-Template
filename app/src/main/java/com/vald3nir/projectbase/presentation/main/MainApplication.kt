package com.vald3nir.projectbase.presentation.main

import android.content.Context
import androidx.hilt.work.HiltWorkerFactory
import androidx.work.Configuration
import com.vald3nir.projectbase.domain.workers.ExemploWorker
import com.vald3nir.toolkit.core.baseclasses.BaseApplication
import com.vald3nir.toolkit.core.services.threads.ProfileVerifierLogger
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

@HiltAndroidApp
class MainApplication : BaseApplication(), Configuration.Provider {

    @Inject
    lateinit var profileVerifierLogger: ProfileVerifierLogger

    @Inject
    lateinit var workerFactory: HiltWorkerFactory

    override fun onCreate() {
        super.onCreate()
        setStrictModePolicy()
        Sync.initialize(context = this)
        profileVerifierLogger()
    }

    override fun onTerminate() {
        super.onTerminate()
        Sync.cleanup(context = this)
    }

    override val workManagerConfiguration: Configuration
        get() = Configuration.Builder()
            .setWorkerFactory(workerFactory)
            .setMinimumLoggingLevel(android.util.Log.DEBUG)
            .build()
}

internal object Sync {

    fun initialize(context: Context) {
        val applicationContext = context.applicationContext
        ExemploWorker.scheduleSyncWork(applicationContext)
    }

    fun cleanup(context: Context) {
        ExemploWorker.cancelSyncWork(context)
    }
}