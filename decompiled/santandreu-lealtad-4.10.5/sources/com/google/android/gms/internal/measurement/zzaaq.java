package com.google.android.gms.internal.measurement;

import java.util.Set;
import java.util.logging.Level;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@23.2.0 */
/* loaded from: classes3.dex */
public final class zzaaq implements zzaai {
    private final String zza;
    private final Level zzb;
    private final Set zzc;
    private final zzzq zzd;
    private final int zze;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private zzaaq() {
        /*
            r8 = this;
            java.util.Set r6 = com.google.android.gms.internal.measurement.zzaas.zzf()
            com.google.android.gms.internal.measurement.zzzq r7 = com.google.android.gms.internal.measurement.zzaas.zzg()
            java.util.logging.Level r4 = java.util.logging.Level.ALL
            r3 = 2
            r5 = 0
            java.lang.String r1 = ""
            r2 = 1
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzaaq.<init>():void");
    }

    private zzaaq(String str, boolean z, int i, Level level, boolean z2, Set set, zzzq zzzqVar) {
        this.zza = "";
        this.zze = 2;
        this.zzb = level;
        this.zzc = set;
        this.zzd = zzzqVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    /* synthetic */ zzaaq(byte[] r9) {
        /*
            r8 = this;
            java.util.Set r6 = com.google.android.gms.internal.measurement.zzaas.zzf()
            com.google.android.gms.internal.measurement.zzzq r7 = com.google.android.gms.internal.measurement.zzaas.zzg()
            java.util.logging.Level r4 = java.util.logging.Level.ALL
            r3 = 2
            r5 = 0
            java.lang.String r1 = ""
            r2 = 1
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzaaq.<init>(byte[]):void");
    }

    @Override // com.google.android.gms.internal.measurement.zzaai
    public final zzzf zza(String str) {
        return new zzaas(this.zza, str, true, 2, this.zzb, this.zzc, this.zzd, null);
    }

    public final zzaaq zzb(boolean z) {
        Set set = this.zzc;
        zzzq zzzqVar = this.zzd;
        return new zzaaq(this.zza, true, 2, Level.OFF, false, set, zzzqVar);
    }
}
