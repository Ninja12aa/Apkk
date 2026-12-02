package com.google.android.gms.tflite.dynamite.internal;

import android.os.IBinder;
import com.google.android.gms.dynamite.DynamiteModule;

/* compiled from: com.google.android.gms:play-services-tflite-impl@@16.3.0 */
/* loaded from: classes2.dex */
public final class zzi {
    private final DynamiteModule zza;
    private final int zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzi(DynamiteModule dynamiteModule, int i) {
        this.zza = dynamiteModule;
        this.zzb = i;
    }

    public final int zza() {
        return this.zzb;
    }

    public final IBinder zzb(String str) throws DynamiteModule.LoadingException {
        return this.zza.instantiate(str);
    }
}
