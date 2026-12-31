/*
 * Copyright (C) 2024 The LineageOS Project
 *
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.uah;

import com.oplus.uah.info.UAHEventRequest;

public class UAHResClient {
    private static final UAHResClient sInstance = new UAHResClient();

    public static UAHResClient get(Class<?> clazz) {
        return sInstance;
    }

    public int acquireEvent(UAHEventRequest request) {
        return -1;
    }

    public void release(int handle) {}
}
