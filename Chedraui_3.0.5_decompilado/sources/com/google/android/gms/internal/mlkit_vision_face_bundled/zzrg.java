package com.google.android.gms.internal.mlkit_vision_face_bundled;

import java.util.List;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public final class zzrg extends zzno<zzrg, zzqv> implements zzow {
    private static final zzrg zze;
    private int zzf;
    private zzqu zzg;
    private float zzi;
    private float zzj;
    private float zzk;
    private float zzl;
    private float zzm;
    private long zzp;
    private long zzq;
    private long zzr;
    private float zzs;
    private byte zzt = 2;
    private zznx<zzrf> zzh = zzA();
    private zznx<zzqx> zzn = zzA();
    private zznx<zzqs> zzo = zzA();

    static {
        zzrg zzrgVar = new zzrg();
        zze = zzrgVar;
        zzns.zzD(zzrg.class, zzrgVar);
    }

    private zzrg() {
    }

    public static zzrg zzn() {
        return zze;
    }

    public final List<zzrf> zzE() {
        return this.zzh;
    }

    public final boolean zzF() {
        return (this.zzf & 2) != 0;
    }

    public final float zzf() {
        return this.zzi;
    }

    public final float zzg() {
        return this.zzk;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzns
    public final Object zzh(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzt);
        }
        if (i2 == 2) {
            return zzC(zze, "\u0001\r\u0000\u0001\u0001\r\r\u0000\u0003\u0000\u0001ဉ\u0000\u0002\u001b\u0003ခ\u0001\u0004ခ\u0002\u0005ခ\u0003\u0006ခ\u0004\u0007\u001b\b\u001b\tဃ\u0007\nခ\t\u000bဃ\b\fဃ\u0006\rခ\u0005", new Object[]{"zzf", "zzg", "zzh", zzrf.class, "zzi", "zzj", "zzk", "zzl", "zzn", zzqx.class, "zzo", zzqs.class, "zzq", "zzs", "zzr", "zzp", "zzm"});
        }
        if (i2 == 3) {
            return new zzrg();
        }
        if (i2 == 4) {
            return new zzqv(null);
        }
        if (i2 == 5) {
            return zze;
        }
        this.zzt = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final float zzi() {
        return this.zzj;
    }

    public final float zzj() {
        return this.zzl;
    }

    public final long zzk() {
        return this.zzq;
    }

    public final zzqu zzl() {
        zzqu zzquVar = this.zzg;
        return zzquVar == null ? zzqu.zzj() : zzquVar;
    }

    public final List<zzqs> zzo() {
        return this.zzo;
    }
}
