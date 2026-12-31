/*
 * Copyright (C) 2024 The LineageOS Project
 *
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.wrapper.view;

import android.os.IBinder;
import android.os.RemoteException;

public interface IWindowManager {
    int getInitialDisplayDensity(int displayId) throws RemoteException;

    boolean hasNavigationBar(int displayId) throws RemoteException;

    abstract class Stub {
        public static IWindowManager asInterface(IBinder obj) {
            final android.view.IWindowManager wm =
                    android.view.IWindowManager.Stub.asInterface(obj);
            if (wm == null) {
                return null;
            }
            return new IWindowManager() {
                @Override
                public int getInitialDisplayDensity(int displayId) throws RemoteException {
                    return wm.getInitialDisplayDensity(displayId);
                }

                @Override
                public boolean hasNavigationBar(int displayId) throws RemoteException {
                    return wm.hasNavigationBar(displayId);
                }
            };
        }
    }
}
