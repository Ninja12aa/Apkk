package p198m8;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.O1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.X1;

/* JADX INFO: renamed from: m8.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3108h extends AbstractC2272i1 implements O1 {
    private static final C3108h zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private byte zzg = 2;

    static {
        C3108h c3108h = new C3108h();
        zzb = c3108h;
        AbstractC2272i1.j(C3108h.class, c3108h);
    }

    private C3108h() {
    }

    public static C3107g v() {
        return (C3107g) zzb.d();
    }

    public static /* synthetic */ void x(C3108h c3108h, int i10) {
        c3108h.zzd |= 1;
        c3108h.zze = i10;
    }

    public static /* synthetic */ void y(C3108h c3108h, int i10) {
        c3108h.zzd |= 2;
        c3108h.zzf = i10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzg);
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔄ\u0000\u0002ᔄ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new C3108h();
        }
        C3102b c3102b = null;
        if (i11 == 4) {
            return new C3107g(c3102b);
        }
        if (i11 == 5) {
            return zzb;
        }
        this.zzg = abstractC2272i1 == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final int t() {
        return this.zze;
    }

    public final int u() {
        return this.zzf;
    }
}
