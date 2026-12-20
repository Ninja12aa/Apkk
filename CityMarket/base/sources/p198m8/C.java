package p198m8;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2286l0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2296n0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2311q0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2307p1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.O1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.W1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.X1;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C extends AbstractC2272i1 implements O1 {
    private static final C zzb;
    private int zzd;
    private C2296n0 zze;
    private InterfaceC2307p1 zzh;
    private InterfaceC2307p1 zzi;
    private InterfaceC2307p1 zzj;
    private InterfaceC2307p1 zzk;
    private String zzl;
    private byte zzm = 2;
    private String zzf = "";
    private String zzg = "";

    static {
        C c10 = new C();
        zzb = c10;
        AbstractC2272i1.j(C.class, c10);
    }

    private C() {
        W1 w10 = W1.f19202d;
        this.zzh = w10;
        this.zzi = w10;
        this.zzj = w10;
        this.zzk = w10;
        this.zzl = "";
    }

    public static C v() {
        return zzb;
    }

    public final InterfaceC2307p1 A() {
        return this.zzh;
    }

    public final InterfaceC2307p1 B() {
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzm);
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0004\u0001\u0001ဉ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004\u001b\u0005\u001b\u0006\u001a\u0007Л\bဈ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", C2311q0.class, "zzi", H.class, "zzj", "zzk", C2286l0.class, "zzl"});
        }
        if (i11 == 3) {
            return new C();
        }
        C3102b c3102b = null;
        if (i11 == 4) {
            return new B(c3102b);
        }
        if (i11 == 5) {
            return zzb;
        }
        this.zzm = abstractC2272i1 == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final C2296n0 t() {
        C2296n0 c2296n0 = this.zze;
        return c2296n0 == null ? C2296n0.u() : c2296n0;
    }

    public final String w() {
        return this.zzf;
    }

    public final String x() {
        return this.zzg;
    }

    public final InterfaceC2307p1 y() {
        return this.zzk;
    }

    public final InterfaceC2307p1 z() {
        return this.zzi;
    }
}
