/*
 * Copyright (C) 2024 The LineageOS Project
 *
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.util;

public class OplusTypeCastingHelper {
    public static <T> T typeCasting(Class<T> clazz, Object object) {
        if (clazz != null && clazz.isInstance(object)) {
            return clazz.cast(object);
        }
        return null;
    }
}
