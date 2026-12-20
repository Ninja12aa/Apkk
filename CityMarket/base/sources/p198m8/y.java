package p198m8;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.O1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.X1;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class y extends AbstractC2272i1 implements O1 {
    private static final y zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private boolean zzk;

    static {
        y yVar = new y();
        zzb = yVar;
        AbstractC2272i1.j(y.class, yVar);
    }

    private y() {
    }

    public static y A() {
        return zzb;
    }

    public final boolean B() {
        return this.zzk;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004\u0006င\u0005\u0007ဇ\u0006", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i11 == 3) {
            return new y();
        }
        C3102b c3102b = null;
        if (i11 == 4) {
            return new x(c3102b);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }

    public final int t() {
        return this.zzg;
    }

    public final int u() {
        return this.zzh;
    }

    public final int v() {
        return this.zzi;
    }

    public final int w() {
        return this.zzf;
    }

    public final int x() {
        return this.zzj;
    }

    public final int y() {
        return this.zze;
    }
}
