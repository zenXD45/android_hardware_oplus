/*
 * Copyright (C) 2024 The LineageOS Project
 *
 * SPDX-License-Identifier: Apache-2.0
 */

package android.content;

public class OplusBaseIntent {
    private int mOplusFlags;

    public void setOplusFlags(int flags) {
        mOplusFlags = flags;
    }

    public int getOplusFlags() {
        return mOplusFlags;
    }
}
