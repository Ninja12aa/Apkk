package p198m8;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.O1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.X1;

/* JADX INFO: renamed from: m8.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3110j extends AbstractC2272i1 implements O1 {
    private static final C3110j zzb;
    private int zzd;
    private byte zzg = 2;
    private String zze = "";
    private String zzf = "";

    static {
        C3110j c3110j = new C3110j();
        zzb = c3110j;
        AbstractC2272i1.j(C3110j.class, c3110j);
    }

    private C3110j() {
    }

    public static C3110j u() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzg);
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ဈ\u0000\u0002ᔈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new C3110j();
        }
        C3102b c3102b = null;
        if (i11 == 4) {
            return new C3109i(c3102b);
        }
        if (i11 == 5) {
            return zzb;
        }
        this.zzg = abstractC2272i1 == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final String v() {
        return this.zze;
    }

    public final String w() {
        return this.zzf;
    }
}
