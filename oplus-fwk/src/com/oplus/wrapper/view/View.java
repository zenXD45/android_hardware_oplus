/*
 * Copyright (C) 2024 The LineageOS Project
 *
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.wrapper.view;

public class View {
    private final android.view.View mView;

    public View(android.view.View view) {
        mView = view;
    }

    public ViewRootImpl getViewRootImpl() {
        android.view.ViewRootImpl root = mView.getViewRootImpl();
        return root != null ? new ViewRootImpl(root) : null;
    }
}
