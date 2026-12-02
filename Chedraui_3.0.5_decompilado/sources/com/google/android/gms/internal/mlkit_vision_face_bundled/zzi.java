package com.google.android.gms.internal.mlkit_vision_face_bundled;

import android.database.ContentObserver;
import android.os.Handler;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
final class zzi extends ContentObserver {
    final /* synthetic */ zzj zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzi(zzj zzjVar, Handler handler) {
        super(null);
        this.zza = zzjVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.zza.zze();
    }
}
