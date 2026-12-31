/*
 * Copyright (C) 2024 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.os;

public class OplusBuild {
    public static int getOplusOSVERSION() {
        return VERSION.SDK_VERSION;
    }

    public static class VERSION {
        public static final String RELEASE = "V13.1.0";
        public static final int SDK_VERSION = 27;
        public static final int SDK_SUB_VERSION = 0;
    }
}
