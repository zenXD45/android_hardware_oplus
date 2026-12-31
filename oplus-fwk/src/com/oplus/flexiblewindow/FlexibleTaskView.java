/*
 * Copyright (C) 2024 The LineageOS Project
 *
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.flexiblewindow;

import android.content.ComponentName;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;

import java.util.concurrent.Executor;

public class FlexibleTaskView extends View {
    public interface Listener {
        void onInitialized(boolean success);

        void onTaskChanged(int taskId, ComponentName componentName, Rect bounds);
    }

    public FlexibleTaskView(Context context) {
        super(context);
    }

    public void release() {}

    public void resize(Rect bounds) {}

    public void setListener(Executor executor, Listener listener) {}
}
