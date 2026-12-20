package com.medallia.digital.mobilesdk;

import android.media.MediaMetadataRetriever;

/* loaded from: classes3.dex */
class g5 extends MediaMetadataRetriever {
    g5() {
    }

    @Override // android.media.MediaMetadataRetriever, java.lang.AutoCloseable
    public void close() {
        super.release();
    }
}
