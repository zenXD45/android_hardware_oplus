/*
 * Copyright (C) 2024 The LineageOS Project
 *
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.flexiblewindow;

public class FlexibleWindowManager {
    private static final FlexibleWindowManager sInstance = new FlexibleWindowManager();

    public static FlexibleWindowManager getInstance() {
        return sInstance;
    }

    public void removeEmbeddedContainerTask(int containerId, int taskId) {}
}
