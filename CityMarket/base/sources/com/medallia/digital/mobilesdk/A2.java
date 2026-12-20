package com.medallia.digital.mobilesdk;

import android.media.MediaMetadataRetriever;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
class A2 extends MediaMetadataRetriever {
    @Override // android.media.MediaMetadataRetriever, java.lang.AutoCloseable
    public void close() throws IOException {
        super.release();
    }
}
