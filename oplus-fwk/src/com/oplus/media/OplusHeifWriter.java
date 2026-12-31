/*
 * Copyright (C) 2024 The LineageOS Project
 *
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.media;

import java.io.FileDescriptor;

public class OplusHeifWriter {
    public OplusHeifWriter() {}

    public boolean createPrimaryImage(
            int width,
            int height,
            int stride,
            int sliceHeight,
            int quality,
            int rotation,
            int colorFormat) {
        return false;
    }

    public boolean processPrimaryImage(byte[] yuvData, byte[] exifData, FileDescriptor fd) {
        return false;
    }
}
