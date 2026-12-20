package com.google.android.libraries.places.internal;

import com.google.auto.value.AutoValue;

@AutoValue.Builder
/* loaded from: classes2.dex */
public abstract class zzes {
    abstract zzes zzb(int i10);

    abstract zzet zzc();

    public abstract zzes zzd(int i10);

    public final zzet zze() {
        zzet zzc = zzc();
        zzha.zzi(!zzc.zzb().isEmpty(), "Package name must not be empty.");
        return zzc;
    }
}
