package id.antasari.internbridge_230104040213.core.di

import android.content.Context
import id.antasari.internbridge_230104040213.core.security.SessionManager

object AppModule {

    private lateinit var appContext: Context

    fun init(context: Context) {
        appContext = context.applicationContext
    }

    fun provideContext(): Context = appContext

    fun provideSessionManager(): SessionManager {
        return SessionManager(appContext)
    }
}
