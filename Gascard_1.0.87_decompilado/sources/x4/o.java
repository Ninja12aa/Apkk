package x4;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC0829d0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC0837h0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.E0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.F0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.G;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.H;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.I;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC0849n0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC0870y0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class o extends AbstractC0837h0 implements InterfaceC0870y0 {
    private static final o zzb;
    private int zzd;
    private H zze;
    private InterfaceC0849n0 zzh;
    private InterfaceC0849n0 zzi;
    private InterfaceC0849n0 zzj;
    private InterfaceC0849n0 zzk;
    private String zzl;
    private byte zzm = 2;
    private String zzf = "";
    private String zzg = "";

    static {
        o oVar = new o();
        zzb = oVar;
        AbstractC0837h0.h(o.class, oVar);
    }

    public o() {
        E0 e02 = E0.f6714Q;
        this.zzh = e02;
        this.zzi = e02;
        this.zzj = e02;
        this.zzk = e02;
        this.zzl = "";
    }

    public static o o() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC0837h0
    public final Object m(int i6, AbstractC0837h0 abstractC0837h0) {
        byte b6;
        int i7 = i6 - 1;
        if (i7 != 0) {
            if (i7 != 2) {
                if (i7 != 3) {
                    if (i7 != 4) {
                        if (i7 != 5) {
                            if (abstractC0837h0 == null) {
                                b6 = 0;
                            } else {
                                b6 = 1;
                            }
                            this.zzm = b6;
                            return null;
                        }
                        return zzb;
                    }
                    return new AbstractC0829d0(zzb);
                }
                return new o();
            }
            return new F0(zzb, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0004\u0001\u0001ဉ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004\u001b\u0005\u001b\u0006\u001a\u0007Л\bဈ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", I.class, "zzi", q.class, "zzj", "zzk", G.class, "zzl"});
        }
        return Byte.valueOf(this.zzm);
    }

    public final H n() {
        H h6 = this.zze;
        if (h6 == null) {
            return H.n();
        }
        return h6;
    }

    public final String p() {
        return this.zzf;
    }

    public final String q() {
        return this.zzg;
    }

    public final InterfaceC0849n0 r() {
        return this.zzk;
    }

    public final InterfaceC0849n0 s() {
        return this.zzi;
    }

    public final InterfaceC0849n0 t() {
        return this.zzh;
    }

    public final InterfaceC0849n0 u() {
        return this.zzj;
    }
}
