package x4;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC0829d0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC0837h0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C0855q0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.E0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.F0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC0849n0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC0870y0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.M;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.N0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.T;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.X;
import java.io.IOException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: x4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1891a extends AbstractC0837h0 implements InterfaceC0870y0 {
    private static final C1891a zzb;
    private int zzd;
    private int zzf;
    private byte zzi = 2;
    private InterfaceC0849n0 zze = E0.f6714Q;
    private String zzg = "";
    private T zzh = T.f6768L;

    static {
        C1891a c1891a = new C1891a();
        zzb = c1891a;
        AbstractC0837h0.h(C1891a.class, c1891a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.google.android.gms.internal.mlkit_vision_barcode_bundled.J0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, com.google.android.gms.internal.mlkit_vision_barcode_bundled.h0] */
    public static C1891a n(byte[] bArr, X x6) {
        C1891a c1891a = zzb;
        int length = bArr.length;
        if (length != 0) {
            ?? r22 = (AbstractC0837h0) c1891a.m(4, null);
            try {
                ?? a6 = D0.f6711c.a(r22.getClass());
                a6.d(r22, bArr, 0, length, new M(x6));
                a6.b(r22);
                c1891a = r22;
            } catch (N0 e5) {
                throw new IOException(e5.getMessage());
            } catch (C0855q0 e6) {
                throw e6;
            } catch (IOException e7) {
                if (e7.getCause() instanceof C0855q0) {
                    throw ((C0855q0) e7.getCause());
                }
                throw new IOException(e7.getMessage(), e7);
            } catch (IndexOutOfBoundsException unused) {
                throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
        }
        if (c1891a != null && !AbstractC0837h0.j(c1891a, true)) {
            throw new IOException(new N0().getMessage());
        }
        return c1891a;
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
                return new C1891a();
            }
            return new F0(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0002\u0001Л\u0002ᴌ\u0000\u0003ဈ\u0001\u0004ည\u0002", new Object[]{"zzd", "zze", k.class, "zzf", C1897g.f14074b, "zzg", "zzh"});
        }
        return Byte.valueOf(this.zzi);
    }

    public final InterfaceC0849n0 o() {
        return this.zze;
    }
}
