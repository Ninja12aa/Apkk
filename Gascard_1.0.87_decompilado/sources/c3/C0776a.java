package c3;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC0829d0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC0837h0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.F0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC0870y0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: c3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0776a extends AbstractC0837h0 implements InterfaceC0870y0 {
    private static final C0776a zzb;
    private int zzd;
    private i zze;
    private C0778c zzf;
    private m zzg;

    /* JADX WARN: Type inference failed for: r0v0, types: [c3.a, com.google.android.gms.internal.mlkit_vision_barcode_bundled.h0] */
    static {
        ?? abstractC0837h0 = new AbstractC0837h0();
        zzb = abstractC0837h0;
        AbstractC0837h0.h(C0776a.class, abstractC0837h0);
    }

    public static j n() {
        return (j) zzb.d();
    }

    public static /* synthetic */ void o(C0776a c0776a, i iVar) {
        c0776a.zze = iVar;
        c0776a.zzd |= 1;
    }

    public static /* synthetic */ void p(C0776a c0776a, C0778c c0778c) {
        c0776a.zzf = c0778c;
        c0776a.zzd |= 2;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC0837h0
    public final Object m(int i6, AbstractC0837h0 abstractC0837h0) {
        int i7 = i6 - 1;
        if (i7 != 0) {
            if (i7 != 2) {
                if (i7 != 3) {
                    if (i7 != 4) {
                        if (i7 != 5) {
                            return null;
                        }
                        return zzb;
                    }
                    return new AbstractC0829d0(zzb);
                }
                return new AbstractC0837h0();
            }
            return new F0(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
