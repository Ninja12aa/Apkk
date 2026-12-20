package com.google.android.libraries.places.internal;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;

/* loaded from: classes2.dex */
final class zzhr extends zzhs {
    final transient int zza;
    final transient int zzb;
    final /* synthetic */ zzhs zzc;

    zzhr(zzhs zzhsVar, int i10, int i11) {
        this.zzc = zzhsVar;
        this.zza = i10;
        this.zzb = i11;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        zzha.zza(i10, this.zzb, FirebaseAnalytics.Param.INDEX);
        return this.zzc.get(i10 + this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzhs, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }

    @Override // com.google.android.libraries.places.internal.zzhp
    final int zzb() {
        return this.zzc.zzc() + this.zza + this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzhp
    final int zzc() {
        return this.zzc.zzc() + this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzhp
    final boolean zzf() {
        return true;
    }

    @Override // com.google.android.libraries.places.internal.zzhp
    final Object[] zzg() {
        return this.zzc.zzg();
    }

    @Override // com.google.android.libraries.places.internal.zzhs
    /* renamed from: zzh */
    public final zzhs subList(int i10, int i11) {
        zzha.zzg(i10, i11, this.zzb);
        zzhs zzhsVar = this.zzc;
        int i12 = this.zza;
        return zzhsVar.subList(i10 + i12, i11 + i12);
    }
}
