/*
 * Copyright (C) 2024 The LineageOS Project
 *
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.app;

import android.content.Context;

public class OplusAppSwitchManager {
    private static final OplusAppSwitchManager sInstance = new OplusAppSwitchManager();

    public interface OnAppSwitchObserver {}

    public static OplusAppSwitchManager getInstance() {
        return sInstance;
    }

    public boolean registerAppSwitchObserver(
            Context context, OnAppSwitchObserver observer, OplusAppSwitchConfig config) {
        return false;
    }

    public boolean unregisterAppSwitchObserver(Context context, OnAppSwitchObserver observer) {
        return false;
    }
}
