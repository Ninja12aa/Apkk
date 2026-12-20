package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzln extends zzadk implements zzaes {
    private static final zzln zzb;
    private int zze;
    private int zzg;
    private int zzh;
    private int zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private int zzn;
    private String zzf = "";
    private String zzi = "";

    static {
        zzln zzlnVar = new zzln();
        zzb = zzlnVar;
        zzadk.zzG(zzln.class, zzlnVar);
    }

    private zzln() {
    }

    public static zzli zza() {
        return (zzli) zzb.zzx();
    }

    static /* synthetic */ void zzd(zzln zzlnVar, String str) {
        zzlnVar.zze |= 1;
        zzlnVar.zzf = str;
    }

    static /* synthetic */ void zze(zzln zzlnVar, int i10) {
        zzlnVar.zze |= 2;
        zzlnVar.zzg = i10;
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဈ\u0000\u0002င\u0001\u0003င\u0002\u0004ဈ\u0003\u0005င\u0004\u0006ဌ\u0005\u0007ဌ\u0006\bဌ\u0007\tဌ\b", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", zzlj.zza, "zzl", zzll.zza, "zzm", zzlk.zza, "zzn", zzlm.zza});
        }
        if (i11 == 3) {
            return new zzln();
        }
        zzlh zzlhVar = null;
        if (i11 == 4) {
            return new zzli(zzlhVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
