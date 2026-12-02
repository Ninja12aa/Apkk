package com.google.android.gms.internal.mlkit_vision_face_bundled;

import java.util.List;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public final class zzay extends zzns<zzay, zzas> implements zzow {
    private static final zzay zzb;
    private int zze;
    private int zzf;
    private zznx<zzau> zzg = zzA();

    static {
        zzay zzayVar = new zzay();
        zzb = zzayVar;
        zzns.zzD(zzay.class, zzayVar);
    }

    private zzay() {
    }

    public static zzay zzc() {
        return zzb;
    }

    public final zzax zza() {
        zzax zzb2 = zzax.zzb(this.zzf);
        return zzb2 == null ? zzax.CONTOUR_UNKNOWN : zzb2;
    }

    public final List<zzau> zzd() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzns
    public final Object zzh(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzC(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဌ\u0000\u0002\u001b", new Object[]{"zze", "zzf", zzax.zzc(), "zzg", zzau.class});
        }
        if (i2 == 3) {
            return new zzay();
        }
        if (i2 == 4) {
            return new zzas(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
