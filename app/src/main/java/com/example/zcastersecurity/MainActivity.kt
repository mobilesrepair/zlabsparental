package com.example.test2

import android.app.admin.DevicePolicyManager
import android.content.ComponentName
import android.content.Context
import android.os.Bundle
import android.os.UserManager
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val dpm = getSystemService(Context.DEVICE_POLICY_SERVICE) as DevicePolicyManager
        val adminComponent = ComponentName(this, MyAdminReceiver::class.java)

        if (dpm.isDeviceOwnerApp(packageName)) {
            // 1. SEKAT RESET: Butang factory reset dalam Settings akan mati
            dpm.addUserRestriction(adminComponent, UserManager.DISALLOW_FACTORY_RESET)

            // 2. SEKAT UNINSTALL: Pengguna tidak boleh delete app ini
            dpm.setUninstallBlocked(adminComponent, packageName, true)

            // 3. AUTO-PERMISSION: Semua kebenaran diberikan secara automatik
            dpm.setPermissionPolicy(adminComponent, DevicePolicyManager.PERMISSION_POLICY_AUTO_GRANT)

            // 4. PREVENT SLEEP: Pastikan sistem tidak "kill" app ini
            dpm.setApplicationHidden(adminComponent, packageName, false)
        }
    }
}