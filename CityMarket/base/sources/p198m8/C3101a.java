package p198m8;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2317r2;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2321s1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2340w0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.H0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2263g2;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2307p1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.O1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.U0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.V1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.W1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.X1;
import java.io.IOException;

/* JADX INFO: renamed from: m8.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3101a extends AbstractC2272i1<C3101a, u> implements O1 {
    private static final C3101a zzb;
    private int zzd;
    private int zzf;
    private byte zzi = 2;
    private InterfaceC2307p1 zze = W1.f19202d;
    private String zzg = "";
    private H0 zzh = H0.f19146b;

    static {
        C3101a c3101a = new C3101a();
        zzb = c3101a;
        AbstractC2272i1.j(C3101a.class, c3101a);
    }

    private C3101a() {
    }

    public static C3101a u(byte[] bArr, U0 u10) throws C2321s1 {
        AbstractC2272i1 abstractC2272i1 = zzb;
        int length = bArr.length;
        if (length != 0) {
            abstractC2272i1 = (AbstractC2272i1) abstractC2272i1.q(4, null);
            try {
                InterfaceC2263g2 interfaceC2263g2A = V1.f19195c.a(abstractC2272i1.getClass());
                interfaceC2263g2A.c(abstractC2272i1, bArr, 0, length, new C2340w0(u10));
                interfaceC2263g2A.b(abstractC2272i1);
            } catch (C2317r2 e10) {
                throw new C2321s1(e10.getMessage());
            } catch (C2321s1 e11) {
                throw e11;
            } catch (IOException e12) {
                if (e12.getCause() instanceof C2321s1) {
                    throw ((C2321s1) e12.getCause());
                }
                throw new C2321s1(e12);
            } catch (IndexOutOfBoundsException unused) {
                throw new C2321s1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
        }
        if (abstractC2272i1 == null || AbstractC2272i1.l(abstractC2272i1, true)) {
            return (C3101a) abstractC2272i1;
        }
        throw new C2321s1(new C2317r2(abstractC2272i1).getMessage());
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    @NonNull
    public final Object q(int i10, @NonNull AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzi);
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0002\u0001Л\u0002ᴌ\u0000\u0003ဈ\u0001\u0004ည\u0002", new Object[]{"zzd", "zze", r.class, "zzf", C3111k.f33392a, "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new C3101a();
        }
        C3102b c3102b = null;
        if (i11 == 4) {
            return new u(c3102b);
        }
        if (i11 == 5) {
            return zzb;
        }
        this.zzi = abstractC2272i1 == null ? (byte) 0 : (byte) 1;
        return null;
    }

    @NonNull
    public final InterfaceC2307p1 v() {
        return this.zze;
    }
}
