package com.google.android.gms.internal.p002firebaseauthapi;

import u7.AbstractC1330t;

/* loaded from: classes.dex */
final class zzap {
    private final Object zza;
    private final Object zzb;
    private final Object zzc;

    public zzap(Object obj, Object obj2, Object obj3) {
        this.zza = obj;
        this.zzb = obj2;
        this.zzc = obj3;
    }

    public final IllegalArgumentException zza() {
        String valueOf = String.valueOf(this.zza);
        String valueOf2 = String.valueOf(this.zzb);
        String valueOf3 = String.valueOf(this.zza);
        String valueOf4 = String.valueOf(this.zzc);
        StringBuilder f9 = AbstractC1330t.f("Multiple entries with same key: ", valueOf, "=", valueOf2, " and ");
        f9.append(valueOf3);
        f9.append("=");
        f9.append(valueOf4);
        return new IllegalArgumentException(f9.toString());
    }
}
