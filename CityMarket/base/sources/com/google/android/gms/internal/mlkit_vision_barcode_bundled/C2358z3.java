package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.z3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2358z3 extends AbstractC2272i1 implements O1 {
    private static final C2358z3 zzb;
    private int zzd;
    private InterfaceC2307p1 zzf;
    private int zzg;
    private f4 zzh;
    private b4 zzi;
    private V3 zzj;
    private int zzk;
    private InterfaceC2307p1 zzl;
    private byte zzm = 2;
    private int zze = 17;

    static {
        C2358z3 c2358z3 = new C2358z3();
        zzb = c2358z3;
        AbstractC2272i1.j(C2358z3.class, c2358z3);
    }

    private C2358z3() {
        W1 w10 = W1.f19202d;
        this.zzf = w10;
        this.zzl = w10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzm);
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0001\b\u0000\u0001\u0001\u000f\b\u0000\u0002\u0004\u0001᠌\u0000\u0003Л\u0004င\u0001\u0005ᐉ\u0002\u0006ᐉ\u0003\u0007င\u0005\b\u001b\u000fᐉ\u0004", new Object[]{"zzd", "zze", Y2.f19214a, "zzf", C2270i.class, "zzg", "zzh", "zzi", "zzk", "zzl", C2285l.class, "zzj"});
        }
        if (i11 == 3) {
            return new C2358z3();
        }
        C2238b2 c2238b2 = null;
        if (i11 == 4) {
            return new A2(c2238b2);
        }
        if (i11 == 5) {
            return zzb;
        }
        this.zzm = abstractC2272i1 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
