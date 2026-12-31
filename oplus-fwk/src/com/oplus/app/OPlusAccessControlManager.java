/*
 * Copyright (C) 2024 The LineageOS Project
 *
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.app;

public class OPlusAccessControlManager {
    public static final int USER_CURRENT = -2;
    private static final OPlusAccessControlManager sInstance = new OPlusAccessControlManager();

    public static OPlusAccessControlManager getInstance() {
        return sInstance;
    }

    public boolean isEncryptPass(String packageName, int userId) {
        return false;
    }

    public boolean isEncryptedPackage(String packageName, int userId) {
        return false;
    }
}
