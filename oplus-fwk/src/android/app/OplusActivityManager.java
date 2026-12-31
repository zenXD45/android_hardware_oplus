/*
 * Copyright (C) 2024 The LineageOS Project
 *
 * SPDX-License-Identifier: Apache-2.0
 */

package android.app;

import com.oplus.app.OplusAppInfo;

import java.util.ArrayList;
import java.util.List;

public class OplusActivityManager {
    public OplusActivityManager() {}

    public List<OplusAppInfo> getAllTopAppInfos() {
        return new ArrayList<>();
    }

    public boolean requestDeviceFolded(int mode, boolean folded) {
        return false;
    }
}
