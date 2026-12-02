package x4;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC0829d0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC0837h0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.F0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC0870y0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: x4.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1899i extends AbstractC0837h0 implements InterfaceC0870y0 {
    private static final C1899i zzb;
    private int zzd;
    private int zzf;
    private boolean zzh;
    private byte zzi = 2;
    private String zze = "";
    private String zzg = "";

    static {
        C1899i c1899i = new C1899i();
        zzb = c1899i;
        AbstractC0837h0.h(C1899i.class, c1899i);
    }

    public static C1899i n() {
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
                            this.zzi = b6;
                            return null;
                        }
                        return zzb;
                    }
                    return new AbstractC0829d0(zzb);
                }
                return new C1899i();
            }
            return new F0(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0001\u0001ᔈ\u0000\u0002᠌\u0001\u0003ဈ\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", "zzf", C1897g.f14075c, "zzg", "zzh"});
        }
        return Byte.valueOf(this.zzi);
    }

    public final String o() {
        return this.zzg;
    }

    public final String p() {
        return this.zze;
    }

    public final int q() {
        int i6;
        int i7 = this.zzf;
        if (i7 != 0) {
            i6 = 2;
            if (i7 != 1) {
                if (i7 != 2) {
                    i6 = 4;
                    if (i7 != 3) {
                        if (i7 != 4) {
                            i6 = 0;
                        } else {
                            i6 = 5;
                        }
                    }
                } else {
                    i6 = 3;
                }
            }
        } else {
            i6 = 1;
        }
        if (i6 == 0) {
            return 1;
        }
        return i6;
    }
}
