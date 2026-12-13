package com.google.android.gms.internal.common;

import java.util.Objects;

/* loaded from: classes.dex */
final class zzal extends zzaj {
    static final zzaj zza = new zzal(new Object[0], 0);
    final transient Object[] zzb;
    private final transient int zzc;

    public zzal(Object[] objArr, int i9) {
        this.zzb = objArr;
        this.zzc = i9;
    }

    @Override // java.util.List
    public final Object get(int i9) {
        zzt.zzb(i9, this.zzc, "index");
        Object obj = this.zzb[i9];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.common.zzae
    public final Object[] zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.common.zzae
    public final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.common.zzae
    public final int zzd() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.common.zzae
    public final boolean zzf() {
        return false;
    }

    @Override // com.google.android.gms.internal.common.zzaj, com.google.android.gms.internal.common.zzae
    public final int zzg(Object[] objArr, int i9) {
        Object[] objArr2 = this.zzb;
        int i10 = this.zzc;
        System.arraycopy(objArr2, 0, objArr, 0, i10);
        return i10;
    }
}
