package com.google.android.gms.internal.mlkit_vision_face_bundled;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public final class zzba extends zzns<zzba, zzaz> implements zzow {
    private static final zzba zzb;
    private int zze;
    private zzrj zzf;
    private byte zzg = 2;

    static {
        zzba zzbaVar = new zzba();
        zzb = zzbaVar;
        zzns.zzD(zzba.class, zzbaVar);
    }

    private zzba() {
    }

    public static zzba zzb(byte[] bArr, zznd zzndVar) throws zzoa {
        return (zzba) zzns.zzy(zzb, bArr, zzndVar);
    }

    public final zzrj zzc() {
        zzrj zzrjVar = this.zzf;
        return zzrjVar == null ? zzrj.zze() : zzrjVar;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzns
    public final Object zzh(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzg);
        }
        if (i2 == 2) {
            return zzC(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᐉ\u0000", new Object[]{"zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzba();
        }
        if (i2 == 4) {
            return new zzaz(null);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzg = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
