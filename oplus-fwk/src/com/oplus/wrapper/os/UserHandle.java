/*
 * Copyright (C) 2024 The LineageOS Project
 *
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.wrapper.os;

public class UserHandle {
    public static int myUserId() {
        return android.os.UserHandle.myUserId();
    }
}
