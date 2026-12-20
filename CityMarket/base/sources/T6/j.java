package T6;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2307p1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.O1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.W1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.X1;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class j extends AbstractC2272i1 implements O1 {
    private static final j zzb;
    private InterfaceC2307p1 zzd = W1.f19202d;

    static {
        j jVar = new j();
        zzb = jVar;
        AbstractC2272i1.j(j.class, jVar);
    }

    private j() {
    }

    public static i t() {
        return (i) zzb.d();
    }

    public static void v(j jVar, g gVar) {
        InterfaceC2307p1 interfaceC2307p1 = jVar.zzd;
        if (!interfaceC2307p1.zzc()) {
            int size = interfaceC2307p1.size();
            jVar.zzd = interfaceC2307p1.u(size == 0 ? 10 : size + size);
        }
        jVar.zzd.add(gVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", g.class});
        }
        if (i11 == 3) {
            return new j();
        }
        h hVar = null;
        if (i11 == 4) {
            return new i(hVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
