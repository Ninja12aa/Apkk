package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
final class zzmh extends zzmf {
    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzmf
    public final /* synthetic */ int zza(Object obj) {
        return ((zzme) obj).zza();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzmf
    public final /* synthetic */ int zzb(Object obj) {
        return ((zzme) obj).zzb();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzmf
    public final /* synthetic */ Object zzc(Object obj) {
        zzme zzmeVar = ((zzjk) obj).zzb;
        if (zzmeVar != zzme.zzc()) {
            return zzmeVar;
        }
        zzme zzd = zzme.zzd();
        zza(obj, zzd);
        return zzd;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzmf
    public final /* synthetic */ Object zzd(Object obj) {
        return ((zzjk) obj).zzb;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzmf
    public final /* synthetic */ Object zza(Object obj, Object obj2) {
        zzme zzmeVar = (zzme) obj;
        zzme zzmeVar2 = (zzme) obj2;
        if (zzme.zzc().equals(zzmeVar2)) {
            return zzmeVar;
        }
        if (zzme.zzc().equals(zzmeVar)) {
            return zzme.zza(zzmeVar, zzmeVar2);
        }
        return zzmeVar.zza(zzmeVar2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzmf
    public final /* synthetic */ void zza(Object obj, int i, zzia zziaVar) {
        ((zzme) obj).zza((i << 3) | 2, zziaVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzmf
    public final /* synthetic */ void zzb(Object obj, int i, long j) {
        ((zzme) obj).zza(i << 3, Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzmf
    public final void zzf(Object obj) {
        ((zzjk) obj).zzb.zze();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzmf
    public final /* synthetic */ void zzb(Object obj, Object obj2) {
        zza(obj, (zzme) obj2);
    }

    private static void zza(Object obj, zzme zzmeVar) {
        ((zzjk) obj).zzb = zzmeVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzmf
    public final /* synthetic */ void zzc(Object obj, Object obj2) {
        zza(obj, (zzme) obj2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzmf
    public final /* synthetic */ void zza(Object obj, zzna zznaVar) {
        ((zzme) obj).zza(zznaVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzmf
    public final /* synthetic */ void zzb(Object obj, zzna zznaVar) {
        ((zzme) obj).zzb(zznaVar);
    }
}
