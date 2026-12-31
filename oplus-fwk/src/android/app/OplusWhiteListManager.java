/*
 * Copyright (C) 2024 The LineageOS Project
 *
 * SPDX-License-Identifier: Apache-2.0
 */

package android.app;

import android.content.Context;

import java.util.ArrayList;

public class OplusWhiteListManager {
    public OplusWhiteListManager(Context context) {}

    public void addStageProtectInfo(String pkg, long timeout) {}

    public ArrayList<String> getStageProtectListFromPkg(String callerPkg, int type) {
        return new ArrayList<>();
    }

    public void removeStageProtectInfo(String pkg) {}
}
