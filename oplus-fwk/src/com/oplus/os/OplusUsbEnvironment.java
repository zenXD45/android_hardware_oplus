/*
 * Copyright (C) 2024 The LineageOS Project
 *
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.os;

import android.content.Context;
import android.os.Environment;

import java.io.File;

public class OplusUsbEnvironment {
    public static File getInternalSdDirectory(Context context) {
        return Environment.getExternalStorageDirectory();
    }

    public static String getInternalSdState(Context context) {
        return Environment.getExternalStorageState();
    }

    public static File getExternalSdDirectory(Context context) {
        return null;
    }

    public static String getExternalSdState(Context context) {
        return Environment.MEDIA_UNMOUNTED;
    }
}
