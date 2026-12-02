package com.google.android.gms.internal.mlkit_vision_face_bundled;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public final class zzp extends ContentObserver {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzp(zzq zzqVar, Handler handler) {
        super(null);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        zzaa.zzd();
    }
}
