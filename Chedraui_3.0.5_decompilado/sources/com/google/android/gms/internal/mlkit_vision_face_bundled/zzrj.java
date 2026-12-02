package com.google.android.gms.internal.mlkit_vision_face_bundled;

import java.util.List;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public final class zzrj extends zzns<zzrj, zzri> implements zzow {
    private static final zzrj zzb;
    private byte zzf = 2;
    private zznx<zzrg> zze = zzA();

    static {
        zzrj zzrjVar = new zzrj();
        zzb = zzrjVar;
        zzns.zzD(zzrj.class, zzrjVar);
    }

    private zzrj() {
    }

    public static zzrj zze() {
        return zzb;
    }

    public final List<zzrg> zzf() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzns
    public final Object zzh(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzf);
        }
        if (i2 == 2) {
            return zzC(zzb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001Л", new Object[]{"zze", zzrg.class});
        }
        if (i2 == 3) {
            return new zzrj();
        }
        if (i2 == 4) {
            return new zzri(null);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzf = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
