/*
 * Copyright (C) 2024 The LineageOS Project
 *
 * SPDX-License-Identifier: Apache-2.0
 */

package android.hardware.camera2;

public interface IOplusCameraManager {
    enum Cmd {
        CMD_NONE,
        CMD_PRE_CAPTURE,
        CMD_PRE_EVLIST,
        CMD_PRE_OPEN,
        CMD_READ_MEM
    }
}
