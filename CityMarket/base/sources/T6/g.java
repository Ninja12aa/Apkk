package T6;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2330u0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2232a1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2297n1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.O1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.X1;
import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends AbstractC2272i1 implements O1 {
    private static final g zzb;
    private int zzd;
    private InterfaceC2297n1 zze;
    private InterfaceC2297n1 zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;

    static {
        g gVar = new g();
        zzb = gVar;
        AbstractC2272i1.j(g.class, gVar);
    }

    private g() {
        C2232a1 c2232a1 = C2232a1.f19220d;
        this.zze = c2232a1;
        this.zzf = c2232a1;
    }

    public static f t() {
        return (f) zzb.d();
    }

    public static /* synthetic */ void v(g gVar, int i10) {
        gVar.zzd |= 2;
        gVar.zzh = i10;
    }

    public static void w(g gVar, float f10) {
        List list = gVar.zze;
        if (!((AbstractC2330u0) list).f19336a) {
            int size = list.size();
            gVar.zze = ((C2232a1) list).u(size == 0 ? 10 : size + size);
        }
        ((C2232a1) gVar.zze).d(f10);
    }

    public static void x(g gVar, float f10) {
        List list = gVar.zzf;
        if (!((AbstractC2330u0) list).f19336a) {
            int size = list.size();
            gVar.zzf = ((C2232a1) list).u(size == 0 ? 10 : size + size);
        }
        ((C2232a1) gVar.zzf).d(f10);
    }

    public static /* synthetic */ void y(g gVar, int i10) {
        gVar.zzd |= 1;
        gVar.zzg = i10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0002\u0000\u0001\u0013\u0002\u0013\u0003ဋ\u0000\u0004ဋ\u0001\u0005ဋ\u0002\u0006ဋ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new g();
        }
        C1231b c1231b = null;
        if (i11 == 4) {
            return new f(c1231b);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
