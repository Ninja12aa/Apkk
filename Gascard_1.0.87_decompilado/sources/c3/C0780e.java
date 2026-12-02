package c3;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC0829d0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC0837h0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C0823b0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.F0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC0845l0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC0870y0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.K;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: c3.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0780e extends AbstractC0837h0 implements InterfaceC0870y0 {
    private static final C0780e zzb;
    private int zzd;
    private InterfaceC0845l0 zze;
    private InterfaceC0845l0 zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;

    static {
        C0780e c0780e = new C0780e();
        zzb = c0780e;
        AbstractC0837h0.h(C0780e.class, c0780e);
    }

    public C0780e() {
        C0823b0 c0823b0 = C0823b0.f6792Q;
        this.zze = c0823b0;
        this.zzf = c0823b0;
    }

    public static C0779d n() {
        return (C0779d) zzb.d();
    }

    public static /* synthetic */ void o(C0780e c0780e, int i6) {
        c0780e.zzd |= 2;
        c0780e.zzh = i6;
    }

    public static void p(C0780e c0780e, float f2) {
        int i6;
        RandomAccess randomAccess = c0780e.zze;
        if (!((K) randomAccess).f6737H) {
            C0823b0 c0823b0 = (C0823b0) randomAccess;
            int i7 = c0823b0.f6794M;
            if (i7 == 0) {
                i6 = 10;
            } else {
                i6 = i7 + i7;
            }
            if (i6 >= i7) {
                c0780e.zze = new C0823b0(Arrays.copyOf(c0823b0.f6793L, i6), c0823b0.f6794M, true);
            } else {
                throw new IllegalArgumentException();
            }
        }
        ((C0823b0) c0780e.zze).e(f2);
    }

    public static void q(C0780e c0780e, float f2) {
        int i6;
        RandomAccess randomAccess = c0780e.zzf;
        if (!((K) randomAccess).f6737H) {
            C0823b0 c0823b0 = (C0823b0) randomAccess;
            int i7 = c0823b0.f6794M;
            if (i7 == 0) {
                i6 = 10;
            } else {
                i6 = i7 + i7;
            }
            if (i6 >= i7) {
                c0780e.zzf = new C0823b0(Arrays.copyOf(c0823b0.f6793L, i6), c0823b0.f6794M, true);
            } else {
                throw new IllegalArgumentException();
            }
        }
        ((C0823b0) c0780e.zzf).e(f2);
    }

    public static /* synthetic */ void r(C0780e c0780e, int i6) {
        c0780e.zzd |= 1;
        c0780e.zzg = i6;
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
                return new C0780e();
            }
            return new F0(zzb, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0002\u0000\u0001\u0013\u0002\u0013\u0003ဋ\u0000\u0004ဋ\u0001\u0005ဋ\u0002\u0006ဋ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        return (byte) 1;
    }
}
