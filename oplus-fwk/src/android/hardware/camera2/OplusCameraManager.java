/*
 * Copyright (C) 2024 The LineageOS Project
 *
 * SPDX-License-Identifier: Apache-2.0
 */

package android.hardware.camera2;

import android.content.Context;
import android.hardware.camera2.impl.CameraMetadataNative;
import android.os.IBinder;

public class OplusCameraManager {
    private static volatile OplusCameraManager sInstance;

    private OplusCameraManager() {}

    public static OplusCameraManager getInstance() {
        if (sInstance == null) {
            synchronized (OplusCameraManager.class) {
                if (sInstance == null) {
                    sInstance = new OplusCameraManager();
                }
            }
        }
        return sInstance;
    }

    public boolean isAuthedClient(Context context) {
        return true;
    }

    public void preOpenCamera(Context context) {}

    public void sendOplusExtCamCmd(
            Context context, IOplusCameraManager.Cmd cmd, int[] param) {}

    public void setCallInfo() {}

    public void setDeathRecipient(IBinder client) {}

    public Object getEmptyCameraMetadataNative(long[] keys) {
        return new CameraMetadataNative();
    }

    public TotalCaptureResult generateTotalCaptureResult(Object metadata, long sequenceId) {
        if (metadata instanceof CameraMetadataNative) {
            return new TotalCaptureResult((CameraMetadataNative) metadata, (int) sequenceId);
        }
        return null;
    }
}
