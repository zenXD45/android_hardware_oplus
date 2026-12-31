/*
 * Copyright (C) 2024 The LineageOS Project
 *
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.wrapper.view;

import android.view.SurfaceControl;

public class ViewRootImpl {
    private final android.view.ViewRootImpl mViewRootImpl;

    ViewRootImpl(android.view.ViewRootImpl viewRootImpl) {
        mViewRootImpl = viewRootImpl;
    }

    public SurfaceControl getSurfaceControl() {
        return mViewRootImpl.getSurfaceControl();
    }
}
