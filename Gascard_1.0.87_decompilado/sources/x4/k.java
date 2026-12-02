package x4;

import P2.AbstractC0492l;
import P2.AbstractC0498m;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC0829d0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC0837h0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C0839i0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.E0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.F0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.I;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC0847m0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC0849n0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC0870y0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.K;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.S;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.T;
import com.google.android.libraries.barhopper.RecognitionOptions;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k extends AbstractC0837h0 implements InterfaceC0870y0 {
    private static final k zzb;
    private byte zzA = 2;
    private int zzd;
    private int zze;
    private T zzf;
    private String zzg;
    private C1893c zzh;
    private int zzi;
    private o zzj;
    private q zzk;
    private I zzl;
    private C1896f zzm;
    private C1899i zzn;
    private C1898h zzo;
    private s zzp;
    private n zzq;
    private p zzr;
    private l zzs;
    private InterfaceC0849n0 zzt;
    private InterfaceC0847m0 zzu;
    private String zzv;
    private InterfaceC0849n0 zzw;
    private boolean zzx;
    private double zzy;
    private T zzz;

    static {
        k kVar = new k();
        zzb = kVar;
        AbstractC0837h0.h(k.class, kVar);
    }

    public k() {
        S s6 = T.f6768L;
        this.zzf = s6;
        this.zzg = "";
        E0 e02 = E0.f6714Q;
        this.zzt = e02;
        this.zzu = C0839i0.f6840Q;
        this.zzv = "";
        this.zzw = e02;
        this.zzx = true;
        this.zzz = s6;
    }

    public static void B(k kVar, int i6, C1895e c1895e) {
        int i7;
        InterfaceC0849n0 interfaceC0849n0 = kVar.zzt;
        if (!((K) interfaceC0849n0).f6737H) {
            int size = interfaceC0849n0.size();
            if (size == 0) {
                i7 = 10;
            } else {
                i7 = size + size;
            }
            kVar.zzt = interfaceC0849n0.b(i7);
        }
        kVar.zzt.set(i6, c1895e);
    }

    public final InterfaceC0849n0 A() {
        return this.zzt;
    }

    public final boolean C() {
        if ((this.zzd & RecognitionOptions.AZTEC) != 0) {
            return true;
        }
        return false;
    }

    public final boolean D() {
        if ((this.zzd & 32) != 0) {
            return true;
        }
        return false;
    }

    public final boolean E() {
        if ((this.zzd & 8192) != 0) {
            return true;
        }
        return false;
    }

    public final boolean F() {
        if ((this.zzd & 64) != 0) {
            return true;
        }
        return false;
    }

    public final boolean G() {
        if ((this.zzd & RecognitionOptions.PDF417) != 0) {
            return true;
        }
        return false;
    }

    public final boolean H() {
        if ((this.zzd & RecognitionOptions.ITF) != 0) {
            return true;
        }
        return false;
    }

    public final boolean I() {
        if ((this.zzd & RecognitionOptions.QR_CODE) != 0) {
            return true;
        }
        return false;
    }

    public final boolean J() {
        if ((this.zzd & RecognitionOptions.UPC_E) != 0) {
            return true;
        }
        return false;
    }

    public final boolean K() {
        if ((this.zzd & RecognitionOptions.UPC_A) != 0) {
            return true;
        }
        return false;
    }

    public final int L() {
        int a6 = AbstractC0492l.a(this.zze);
        if (a6 == 0) {
            return 1;
        }
        return a6;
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
                            this.zzA = b6;
                            return null;
                        }
                        return zzb;
                    }
                    return new AbstractC0829d0(zzb);
                }
                return new k();
            }
            return new F0(zzb, "\u0004\u0016\u0000\u0001\u0001\u0017\u0016\u0000\u0003\u000b\u0001ᴌ\u0000\u0002ᔊ\u0001\u0003ᔈ\u0002\u0004ᴌ\u0004\u0005ᐉ\u0005\u0006ဉ\u0006\u0007ဉ\u0007\bᐉ\b\tᐉ\t\nᐉ\n\u000bЛ\fဈ\u000f\rЛ\u000eည\u0012\u000fᐉ\u000b\u0010ဉ\f\u0011ဉ\r\u0012\u0016\u0013ဉ\u000e\u0014ဇ\u0010\u0015က\u0011\u0017ဉ\u0003", new Object[]{"zzd", "zze", C1897g.f14076d, "zzf", "zzg", "zzi", C1897g.f14077e, "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzt", C1895e.class, "zzv", "zzw", C1895e.class, "zzz", "zzp", "zzq", "zzr", "zzu", "zzs", "zzx", "zzy", "zzh"});
        }
        return Byte.valueOf(this.zzA);
    }

    public final int n() {
        int a6 = AbstractC0498m.a(this.zzi);
        if (a6 == 0) {
            return 1;
        }
        return a6;
    }

    public final int o() {
        return this.zzt.size();
    }

    public final I p() {
        I i6 = this.zzl;
        if (i6 == null) {
            return I.n();
        }
        return i6;
    }

    public final n q() {
        n nVar = this.zzq;
        if (nVar == null) {
            return n.p();
        }
        return nVar;
    }

    public final o r() {
        o oVar = this.zzj;
        if (oVar == null) {
            return o.o();
        }
        return oVar;
    }

    public final p s() {
        p pVar = this.zzr;
        if (pVar == null) {
            return p.n();
        }
        return pVar;
    }

    public final q t() {
        q qVar = this.zzk;
        if (qVar == null) {
            return q.n();
        }
        return qVar;
    }

    public final s u() {
        s sVar = this.zzp;
        if (sVar == null) {
            return s.p();
        }
        return sVar;
    }

    public final C1896f v() {
        C1896f c1896f = this.zzm;
        if (c1896f == null) {
            return C1896f.n();
        }
        return c1896f;
    }

    public final C1898h w() {
        C1898h c1898h = this.zzo;
        if (c1898h == null) {
            return C1898h.n();
        }
        return c1898h;
    }

    public final C1899i x() {
        C1899i c1899i = this.zzn;
        if (c1899i == null) {
            return C1899i.n();
        }
        return c1899i;
    }

    public final T y() {
        return this.zzf;
    }

    public final String z() {
        return this.zzg;
    }
}
