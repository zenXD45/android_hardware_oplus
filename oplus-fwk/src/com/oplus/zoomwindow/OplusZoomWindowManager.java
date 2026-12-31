/*
 * Copyright (C) 2024 The LineageOS Project
 *
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.zoomwindow;

import android.content.Intent;
import android.os.Bundle;

public class OplusZoomWindowManager {
    private static final OplusZoomWindowManager sInstance = new OplusZoomWindowManager();

    public static OplusZoomWindowManager getInstance() {
        return sInstance;
    }

    public OplusZoomWindowInfo getCurrentZoomWindowState() {
        return new OplusZoomWindowInfo();
    }

    public boolean isSupportZoomMode(String target, int userId, String callPkg, Bundle extension) {
        return false;
    }

    public int startZoomWindow(Intent intent, Bundle options, int userId, String callPkg) {
        return -1;
    }
}
