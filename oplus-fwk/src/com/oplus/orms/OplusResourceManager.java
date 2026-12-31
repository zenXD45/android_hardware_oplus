/*
 * Copyright (C) 2024 The LineageOS Project
 *
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.orms;

import com.oplus.orms.info.OrmsSaParam;

public class OplusResourceManager {
    private static final OplusResourceManager sInstance = new OplusResourceManager();

    public static OplusResourceManager getInstance(Class<?> clazz) {
        return sInstance;
    }

    public long ormsSetSceneAction(OrmsSaParam param) {
        return -1L;
    }

    public void ormsClrSceneAction(long handle) {}
}
