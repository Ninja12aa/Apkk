package p198m8;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.O1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.X1;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class A extends AbstractC2272i1 implements O1 {
    private static final A zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private y zzj;
    private y zzk;

    static {
        A a10 = new A();
        zzb = a10;
        AbstractC2272i1.j(A.class, a10);
    }

    private A() {
    }

    public static A w() {
        return zzb;
    }

    public final String A() {
        return this.zzi;
    }

    public final String B() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဉ\u0005\u0007ဉ\u0006", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i11 == 3) {
            return new A();
        }
        C3102b c3102b = null;
        if (i11 == 4) {
            return new z(c3102b);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }

    public final y t() {
        y yVar = this.zzk;
        return yVar == null ? y.A() : yVar;
    }

    public final y u() {
        y yVar = this.zzj;
        return yVar == null ? y.A() : yVar;
    }

    public final String x() {
        return this.zzf;
    }

    public final String y() {
        return this.zzg;
    }

    public final String z() {
        return this.zzh;
    }
}
