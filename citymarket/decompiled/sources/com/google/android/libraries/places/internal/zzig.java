package com.google.android.libraries.places.internal;

import com.google.firebase.analytics.FirebaseAnalytics;

/* loaded from: classes2.dex */
final class zzig extends zzhs {
    static final zzhs zza = new zzig(new Object[0], 0);
    final transient Object[] zzb;
    private final transient int zzc;

    zzig(Object[] objArr, int i10) {
        this.zzb = objArr;
        this.zzc = i10;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        zzha.zza(i10, this.zzc, FirebaseAnalytics.Param.INDEX);
        Object obj = this.zzb[i10];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzhs, com.google.android.libraries.places.internal.zzhp
    final int zza(Object[] objArr, int i10) {
        System.arraycopy(this.zzb, 0, objArr, 0, this.zzc);
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzhp
    final int zzb() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzhp
    final int zzc() {
        return 0;
    }

    @Override // com.google.android.libraries.places.internal.zzhp
    final boolean zzf() {
        return false;
    }

    @Override // com.google.android.libraries.places.internal.zzhp
    final Object[] zzg() {
        return this.zzb;
    }
}
