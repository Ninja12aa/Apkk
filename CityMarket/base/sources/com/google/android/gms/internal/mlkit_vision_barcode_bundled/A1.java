package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class A1 extends AbstractC2272i1 implements O1 {
    private static final A1 zzb;
    private int zzd;
    private InterfaceC2307p1 zzf;
    private InterfaceC2307p1 zzg;
    private InterfaceC2307p1 zzh;
    private V3 zzi;
    private A1 zzj;
    private i4 zzk;
    private byte zzl = 2;
    private String zze = "";

    static {
        A1 a10 = new A1();
        zzb = a10;
        AbstractC2272i1.j(A1.class, a10);
        new C2267h1(V3.v(), a10, a10, new C2262g1(null, 12208774, zzhf.zzk, false, false), A1.class);
    }

    private A1() {
        W1 w10 = W1.f19202d;
        this.zzf = w10;
        this.zzg = w10;
        this.zzh = w10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzl);
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0001\u0007\u0000\u0001\u0002Ǵ\u0007\u0000\u0003\u0004\u0002Л\u0005Л\u0006\u001b\bᐉ\u0001\nဈ\u0000\u000bᐉ\u0002Ǵဉ\u0003", new Object[]{"zzd", "zzf", C2358z3.class, "zzh", C2358z3.class, "zzg", Y3.class, "zzi", "zze", "zzj", "zzk"});
        }
        if (i11 == 3) {
            return new A1();
        }
        C0 c10 = null;
        if (i11 == 4) {
            return new C2237b1(c10);
        }
        if (i11 == 5) {
            return zzb;
        }
        this.zzl = abstractC2272i1 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
