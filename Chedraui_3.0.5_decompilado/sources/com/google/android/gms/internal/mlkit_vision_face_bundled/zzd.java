package com.google.android.gms.internal.mlkit_vision_face_bundled;

import android.database.ContentObserver;
import android.os.Handler;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public final class zzd extends ContentObserver {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzd(Handler handler) {
        super(null);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        AtomicBoolean atomicBoolean;
        atomicBoolean = zze.zzk;
        atomicBoolean.set(true);
    }
}
