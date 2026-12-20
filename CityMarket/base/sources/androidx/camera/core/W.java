package androidx.camera.core;

import androidx.camera.core.impl.utils.ExifData;

/* JADX INFO: compiled from: ImageInfo.java */
/* JADX INFO: loaded from: classes.dex */
public interface W {
    O.q0 a();

    int b();

    default int d() {
        return 0;
    }

    void e(ExifData.b bVar);

    long getTimestamp();
}
