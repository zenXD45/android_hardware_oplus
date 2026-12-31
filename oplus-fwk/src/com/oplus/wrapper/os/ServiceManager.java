/*
 * Copyright (C) 2024 The LineageOS Project
 *
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.wrapper.os;

import android.os.IBinder;

public class ServiceManager {
    public static IBinder getService(String name) {
        return android.os.ServiceManager.getService(name);
    }
}
