/*
 * Copyright (C) 2024 The LineageOS Project
 *
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.tblplayer;

import android.net.Uri;
import android.view.Surface;

public interface IMediaPlayer {
    interface OnCompletionListener {}

    interface OnErrorListener {}

    interface OnPreparedListener {}

    void pause();

    void prepareAsync();

    void release();

    void reset();

    void setDataSource(Uri uri);

    void setOnCompletionListener(OnCompletionListener listener);

    void setOnErrorListener(OnErrorListener listener);

    void setOnPreparedListener(OnPreparedListener listener);

    void setSurface(Surface surface);

    void setVolume(float volume);

    void start();

    void stop();
}
