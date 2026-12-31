/*
 * Copyright (C) 2024 The LineageOS Project
 *
 * SPDX-License-Identifier: Apache-2.0
 */

package android.os;

import android.content.Context;
import android.util.ArrayMap;

public class OplusKeyEventManager {
    private static final OplusKeyEventManager sInstance = new OplusKeyEventManager();

    public interface OnKeyEventObserver {}

    public static OplusKeyEventManager getInstance() {
        return sInstance;
    }

    public boolean registerKeyEventInterceptor(
            Context context,
            String observerFingerPrint,
            OnKeyEventObserver observer,
            ArrayMap<Integer, Integer> actionMap) {
        return false;
    }

    public boolean unregisterKeyEventInterceptor(
            Context context, String observerFingerPrint, OnKeyEventObserver observer) {
        return false;
    }
}
