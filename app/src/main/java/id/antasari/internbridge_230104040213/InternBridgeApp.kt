package id.antasari.internbridge_230104040213

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * =====================================================
 * InternBridgeApp
 * -----------------------------------------------------
 * Root Application class
 *
 * - Lifecycle global app
 * - Tempat init:
 *   - DI (Hilt)
 *   - Logger
 *   - Analytics
 *   - Session bootstrap
 *
 * Jangan taruh logic UI di sini.
 * =====================================================
 */
@HiltAndroidApp
class InternBridgeApp : Application() {

    override fun onCreate() {
        super.onCreate()

        // future:
        // initLogger()
        // initSession()
        // initDI()
    }
}
