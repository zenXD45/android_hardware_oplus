/*
 * Copyright (C) 2024 The LineageOS Project
 *
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

public class OplusNetworkUtil {
    private static boolean hasTransport(Context context, int transport) {
        if (context == null) {
            return false;
        }
        ConnectivityManager cm = context.getSystemService(ConnectivityManager.class);
        if (cm == null) {
            return false;
        }
        Network active = cm.getActiveNetwork();
        NetworkCapabilities caps = active != null ? cm.getNetworkCapabilities(active) : null;
        return caps != null && caps.hasTransport(transport);
    }

    public static boolean isMobileDataConnected(Context context) {
        return hasTransport(context, NetworkCapabilities.TRANSPORT_CELLULAR);
    }

    public static boolean isWifiConnected(Context context) {
        return hasTransport(context, NetworkCapabilities.TRANSPORT_WIFI);
    }
}
