package com.imagepicker;

import android.media.MediaMetadataRetriever;
import java.io.IOException;

/* compiled from: VideoMetadata.java */
/* loaded from: classes3.dex */
class CustomMediaMetadataRetriever extends MediaMetadataRetriever implements AutoCloseable {
    @Override // android.media.MediaMetadataRetriever, java.lang.AutoCloseable
    public void close() throws IOException {
        release();
    }
}
