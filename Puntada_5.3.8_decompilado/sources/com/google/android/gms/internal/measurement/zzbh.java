package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzbh implements Comparator {
    private final /* synthetic */ zzal zza;
    private final /* synthetic */ zzh zzb;

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        zzaq zzaqVar = (zzaq) obj;
        zzaq zzaqVar2 = (zzaq) obj2;
        zzal zzalVar = this.zza;
        zzh zzhVar = this.zzb;
        if (zzaqVar instanceof zzax) {
            return !(zzaqVar2 instanceof zzax) ? 1 : 0;
        }
        if (zzaqVar2 instanceof zzax) {
            return -1;
        }
        return zzalVar == null ? zzaqVar.zzf().compareTo(zzaqVar2.zzf()) : (int) zzg.zza(zzalVar.zza(zzhVar, Arrays.asList(zzaqVar, zzaqVar2)).zze().doubleValue());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbh(zzal zzalVar, zzh zzhVar) {
        this.zza = zzalVar;
        this.zzb = zzhVar;
    }
}
