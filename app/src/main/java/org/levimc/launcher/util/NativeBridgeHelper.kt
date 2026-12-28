package org.levimc.launcher.util

import android.content.Context
import android.content.SharedPreferences
import androidx.annotation.Keep

@Keep
object NativeBridgeHelper {
    @JvmStatic
    fun getAppContext(): Context =
        org.sunshine.launcher.util.NativeBridgeHelper.getAppContext()

    @JvmStatic
    fun getPrefs(name: String): SharedPreferences =
        org.sunshine.launcher.util.NativeBridgeHelper.getPrefs(name)

    @JvmStatic
    fun getBoolean(prefsName: String, key: String, defaultValue: Boolean = false): Boolean =
        org.sunshine.launcher.util.NativeBridgeHelper.getBoolean(prefsName, key, defaultValue)

    @JvmStatic
    fun putBoolean(prefsName: String, key: String, value: Boolean) =
        org.sunshine.launcher.util.NativeBridgeHelper.putBoolean(prefsName, key, value)

    @JvmStatic
    fun getString(prefsName: String, key: String, defaultValue: String? = null): String? =
        org.sunshine.launcher.util.NativeBridgeHelper.getString(prefsName, key, defaultValue)

    @JvmStatic
    fun putString(prefsName: String, key: String, value: String) =
        org.sunshine.launcher.util.NativeBridgeHelper.putString(prefsName, key, value)

    @JvmStatic
    fun isLauncherManagedLoginEnabled(): Boolean =
        org.sunshine.launcher.util.NativeBridgeHelper.isLauncherManagedLoginEnabled()

    @JvmStatic
    fun showInvalidLicenseOverlay() =
        org.sunshine.launcher.util.NativeBridgeHelper.showInvalidLicenseOverlay()

    @JvmStatic
    external fun nativeScanImage(inputPath: String): Boolean

    @JvmStatic
    external fun nativeRewriteImage(inputPath: String, outputPath: String): Boolean

    @JvmStatic
    external fun nativeBootstrapGxCore()

    @JvmStatic
    external fun nativeLoadMinecraftRuntime(libraryPath: String, telemetryPath: String?): String?
}