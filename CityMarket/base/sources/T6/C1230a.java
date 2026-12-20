package T6;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.O1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.X1;

/* JADX INFO: renamed from: T6.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1230a extends AbstractC2272i1<C1230a, o> implements O1 {
    private static final C1230a zzb;
    private int zzd;
    private m zze;
    private e zzf;
    private u zzg;

    static {
        C1230a c1230a = new C1230a();
        zzb = c1230a;
        AbstractC2272i1.j(C1230a.class, c1230a);
    }

    private C1230a() {
    }

    public static o t() {
        return (o) zzb.d();
    }

    public static /* synthetic */ void v(C1230a c1230a, m mVar) {
        c1230a.zze = mVar;
        c1230a.zzd |= 1;
    }

    public static /* synthetic */ void w(C1230a c1230a, e eVar) {
        c1230a.zzf = eVar;
        c1230a.zzd |= 2;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    @NonNull
    public final Object q(int i10, @NonNull AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new C1230a();
        }
        n nVar = null;
        if (i11 == 4) {
            return new o(nVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
