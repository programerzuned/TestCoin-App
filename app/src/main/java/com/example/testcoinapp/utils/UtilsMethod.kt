package com.stark.pay.utils
import android.app.Activity
import android.content.Context
import android.net.ConnectivityManager
import android.widget.Toast


object UtilMethods {

    @JvmStatic
    fun showToastMessage(activity: Activity, message: String?) {
        Toast.makeText(activity, message, Toast.LENGTH_SHORT).show()
    }

    @JvmStatic
    fun isConnectionAvailable(activity: Activity): Boolean {
        val connectivityManager =
            activity.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val netInfo = connectivityManager.activeNetworkInfo
        if (netInfo != null && netInfo.isConnected && netInfo.isAvailable) {
            return true
        }
        return false
    }

    @JvmStatic
    fun isNetworkAvailable(context: Context): Boolean {
        val connectivityManager =
            context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        return connectivityManager.isDefaultNetworkActive
    }

}


