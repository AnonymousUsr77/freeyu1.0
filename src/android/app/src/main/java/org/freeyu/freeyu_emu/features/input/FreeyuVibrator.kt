// SPDX-FileCopyrightText: 2024 yuzu Emulator Project
// SPDX-License-Identifier: GPL-2.0-or-later

package org.freeyu.freeyu_emu.features.input

import android.content.Context
import android.os.Build
import android.os.CombinedVibration
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import android.view.InputDevice
import androidx.annotation.Keep
import androidx.annotation.RequiresApi
import org.freeyu.freeyu_emu.FreeyuApplication

@Keep
@Suppress("DEPRECATION")
interface FreeyuVibrator {
    fun supportsVibration(): Boolean

    fun vibrate(intensity: Float)

    companion object {
        fun getControllerVibrator(device: InputDevice): FreeyuVibrator =
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                FreeyuVibratorManager(device.vibratorManager)
            } else {
                FreeyuVibratorManagerCompat(device.vibrator)
            }

        fun getSystemVibrator(): FreeyuVibrator =
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                val vibratorManager = FreeyuApplication.appContext
                    .getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as VibratorManager
                FreeyuVibratorManager(vibratorManager)
            } else {
                val vibrator = FreeyuApplication.appContext
                    .getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
                FreeyuVibratorManagerCompat(vibrator)
            }

        fun getVibrationEffect(intensity: Float): VibrationEffect? {
            if (intensity > 0f) {
                return VibrationEffect.createOneShot(
                    50,
                    (255.0 * intensity).toInt().coerceIn(1, 255)
                )
            }
            return null
        }
    }
}

@RequiresApi(Build.VERSION_CODES.S)
class FreeyuVibratorManager(private val vibratorManager: VibratorManager) : FreeyuVibrator {
    override fun supportsVibration(): Boolean {
        return vibratorManager.vibratorIds.isNotEmpty()
    }

    override fun vibrate(intensity: Float) {
        val vibration = FreeyuVibrator.getVibrationEffect(intensity) ?: return
        vibratorManager.vibrate(CombinedVibration.createParallel(vibration))
    }
}

class FreeyuVibratorManagerCompat(private val vibrator: Vibrator) : FreeyuVibrator {
    override fun supportsVibration(): Boolean {
        return vibrator.hasVibrator()
    }

    override fun vibrate(intensity: Float) {
        val vibration = FreeyuVibrator.getVibrationEffect(intensity) ?: return
        vibrator.vibrate(vibration)
    }
}
