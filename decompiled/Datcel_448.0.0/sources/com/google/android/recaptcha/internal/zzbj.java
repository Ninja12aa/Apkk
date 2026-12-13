package com.google.android.recaptcha.internal;

import P7.h;
import u7.AbstractC1330t;

/* loaded from: classes.dex */
public final class zzbj implements Comparable {
    private int zza;
    private long zzb;
    private long zzc;

    public final String toString() {
        String K8 = h.K(10, String.valueOf(this.zzb / this.zza));
        String K9 = h.K(10, String.valueOf(this.zzc));
        String K10 = h.K(10, String.valueOf(this.zzb));
        String K11 = h.K(5, String.valueOf(this.zza));
        StringBuilder f9 = AbstractC1330t.f("avgExecutionTime: ", K8, " us| maxExecutionTime: ", K9, " us| totalTime: ");
        f9.append(K10);
        f9.append(" us| #Usages: ");
        f9.append(K11);
        return f9.toString();
    }

    @Override // java.lang.Comparable
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zzbj zzbjVar) {
        Long valueOf = Long.valueOf(this.zzb);
        Long valueOf2 = Long.valueOf(zzbjVar.zzb);
        if (valueOf == valueOf2) {
            return 0;
        }
        return valueOf.compareTo(valueOf2);
    }

    public final int zzb() {
        return this.zza;
    }

    public final long zzc() {
        return this.zzc;
    }

    public final long zzd() {
        return this.zzb;
    }

    public final void zze(long j9) {
        this.zzc = j9;
    }

    public final void zzf(long j9) {
        this.zzb = j9;
    }

    public final void zzg(int i9) {
        this.zza = i9;
    }
}
