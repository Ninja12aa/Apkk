package com.google.android.gms.internal.mlkit_vision_face_bundled;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public final class zzbc extends zzns<zzbc, zzbb> implements zzow {
    private static final zzbc zzb;
    private int zze;
    private boolean zzj;
    private boolean zzk;
    private boolean zzn;
    private zzbe zzo;
    private zzao zzp;
    private zzbj zzq;
    private float zzf = 0.1f;
    private int zzg = 1;
    private int zzh = 1;
    private int zzi = 1;
    private float zzl = 45.0f;
    private float zzm = 0.5f;

    static {
        zzbc zzbcVar = new zzbc();
        zzb = zzbcVar;
        zzns.zzD(zzbc.class, zzbcVar);
    }

    private zzbc() {
    }

    public static zzbb zzb() {
        return zzb.zzv();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zze(zzbc zzbcVar, float f) {
        zzbcVar.zze |= 1;
        zzbcVar.zzf = f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzf(zzbc zzbcVar, boolean z) {
        zzbcVar.zze |= 32;
        zzbcVar.zzk = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzg(zzbc zzbcVar, boolean z) {
        zzbcVar.zze |= 256;
        zzbcVar.zzn = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzi(zzbc zzbcVar, zzbe zzbeVar) {
        zzbeVar.getClass();
        zzbcVar.zzo = zzbeVar;
        zzbcVar.zze |= 512;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzj(zzbc zzbcVar, zzao zzaoVar) {
        zzaoVar.getClass();
        zzbcVar.zzp = zzaoVar;
        zzbcVar.zze |= 1024;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzk(zzbc zzbcVar, zzbj zzbjVar) {
        zzbjVar.getClass();
        zzbcVar.zzq = zzbjVar;
        zzbcVar.zze |= 2048;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzl(zzbc zzbcVar, zzbh zzbhVar) {
        zzbcVar.zzg = zzbhVar.zza();
        zzbcVar.zze |= 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzm(zzbc zzbcVar, zzar zzarVar) {
        zzbcVar.zzh = zzarVar.zza();
        zzbcVar.zze |= 4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzn(zzbc zzbcVar, zzbm zzbmVar) {
        zzbcVar.zzi = zzbmVar.zza();
        zzbcVar.zze |= 8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzo(zzbc zzbcVar, boolean z) {
        zzbcVar.zze |= 16;
        zzbcVar.zzj = z;
    }

    public final zzar zza() {
        zzar zzb2 = zzar.zzb(this.zzh);
        return zzb2 == null ? zzar.NO_CLASSIFICATION : zzb2;
    }

    public final zzbh zzd() {
        zzbh zzb2 = zzbh.zzb(this.zzg);
        return zzb2 == null ? zzbh.NO_LANDMARK : zzb2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzns
    public final Object zzh(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzC(zzb, "\u0001\f\u0000\u0001\u0001\f\f\u0000\u0000\u0000\u0001ခ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဌ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007ခ\u0006\bခ\u0007\tဇ\b\nဉ\t\u000bဉ\n\fဉ\u000b", new Object[]{"zze", "zzf", "zzg", zzbh.zzc(), "zzh", zzar.zzc(), "zzi", zzbm.zzc(), "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq"});
        }
        if (i2 == 3) {
            return new zzbc();
        }
        zzam zzamVar = null;
        if (i2 == 4) {
            return new zzbb(zzamVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
