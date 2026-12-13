package com.google.android.gms.internal.common;

import java.util.Objects;

/* loaded from: classes.dex */
final class zzai extends zzaj {
    final transient int zza;
    final transient int zzb;
    final /* synthetic */ zzaj zzc;

    public zzai(zzaj zzajVar, int i9, int i10) {
        Objects.requireNonNull(zzajVar);
        this.zzc = zzajVar;
        this.zza = i9;
        this.zzb = i10;
    }

    @Override // java.util.List
    public final Object get(int i9) {
        zzt.zzb(i9, this.zzb, "index");
        return this.zzc.get(i9 + this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.common.zzae
    public final Object[] zzb() {
        return this.zzc.zzb();
    }

    @Override // com.google.android.gms.internal.common.zzae
    public final int zzc() {
        return this.zzc.zzc() + this.zza;
    }

    @Override // com.google.android.gms.internal.common.zzae
    public final int zzd() {
        return this.zzc.zzc() + this.zza + this.zzb;
    }

    @Override // com.google.android.gms.internal.common.zzae
    public final boolean zzf() {
        return true;
    }

    @Override // com.google.android.gms.internal.common.zzaj, java.util.List
    /* renamed from: zzi */
    public final zzaj subList(int i9, int i10) {
        zzt.zzd(i9, i10, this.zzb);
        int i11 = this.zza;
        return this.zzc.subList(i9 + i11, i10 + i11);
    }
}
