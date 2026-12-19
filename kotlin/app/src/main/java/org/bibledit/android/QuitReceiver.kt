package org.bibledit.android

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Process

class QuitReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val activity = MainActivity.instance
        if (activity != null) {
            // Clean quit: onDestroy() shuts the library down, then kills the process.
            activity.quitRequested = true
            activity.finishAndRemoveTask()
        } else {
            // Activity already gone, only the process is left.
            Process.killProcess(Process.myPid())
        }
    }
}
