package com.google.firebase.analytics;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzbs;
import com.google.android.gms.measurement.internal.zzgp;
import com.google.android.gms.measurement.internal.zzgq;
import com.google.android.gms.measurement.internal.zzhs;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
final class zzc implements zzhs {
    final /* synthetic */ zzbs zza;

    zzc(zzbs zzbsVar) {
        this.zza = zzbsVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzhs
    public final void zza(String str, String str2, Bundle bundle) {
        this.zza.zzh(str, str2, bundle);
    }

    @Override // com.google.android.gms.measurement.internal.zzhs
    public final void zzb(String str, String str2, Bundle bundle, long j10) {
        this.zza.zzi(str, str2, bundle, j10);
    }

    @Override // com.google.android.gms.measurement.internal.zzhs
    public final Map<String, Object> zzc(String str, String str2, boolean z10) {
        return this.zza.zzB(str, str2, z10);
    }

    @Override // com.google.android.gms.measurement.internal.zzhs
    public final void zzd(zzgp zzgpVar) {
        this.zza.zzd(zzgpVar);
    }

    @Override // com.google.android.gms.measurement.internal.zzhs
    public final void zze(zzgq zzgqVar) {
        this.zza.zze(zzgqVar);
    }

    @Override // com.google.android.gms.measurement.internal.zzhs
    public final void zzf(zzgq zzgqVar) {
        this.zza.zzf(zzgqVar);
    }

    @Override // com.google.android.gms.measurement.internal.zzhs
    public final String zzg() {
        return this.zza.zzz();
    }

    @Override // com.google.android.gms.measurement.internal.zzhs
    public final String zzh() {
        return this.zza.zzA();
    }

    @Override // com.google.android.gms.measurement.internal.zzhs
    public final String zzi() {
        return this.zza.zzx();
    }

    @Override // com.google.android.gms.measurement.internal.zzhs
    public final String zzj() {
        return this.zza.zzw();
    }

    @Override // com.google.android.gms.measurement.internal.zzhs
    public final long zzk() {
        return this.zza.zzy();
    }

    @Override // com.google.android.gms.measurement.internal.zzhs
    public final void zzl(String str) {
        this.zza.zzu(str);
    }

    @Override // com.google.android.gms.measurement.internal.zzhs
    public final void zzm(String str) {
        this.zza.zzv(str);
    }

    @Override // com.google.android.gms.measurement.internal.zzhs
    public final void zzn(Bundle bundle) {
        this.zza.zzk(bundle);
    }

    @Override // com.google.android.gms.measurement.internal.zzhs
    public final void zzo(String str, String str2, Bundle bundle) {
        this.zza.zzl(str, str2, bundle);
    }

    @Override // com.google.android.gms.measurement.internal.zzhs
    public final List<Bundle> zzp(String str, String str2) {
        return this.zza.zzm(str, str2);
    }

    @Override // com.google.android.gms.measurement.internal.zzhs
    public final int zzq(String str) {
        return this.zza.zzE(str);
    }

    @Override // com.google.android.gms.measurement.internal.zzhs
    public final Object zzr(int i10) {
        return this.zza.zzH(i10);
    }
}
