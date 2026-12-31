/*
 * Copyright (C) 2024 The LineageOS Project
 *
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.osense;

import com.oplus.osense.eventinfo.EventConfig;
import com.oplus.osense.eventinfo.OsenseEventCallback;

public class OsenseResEventClient {
    private static final OsenseResEventClient sInstance = new OsenseResEventClient();

    public static OsenseResEventClient getInstance() {
        return sInstance;
    }

    public int registerEventCallback(OsenseEventCallback callback, EventConfig config) {
        return 0;
    }

    public int unregisterEventCallback(OsenseEventCallback callback) {
        return 0;
    }
}
