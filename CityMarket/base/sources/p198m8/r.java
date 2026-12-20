package p198m8;

import B8.h;
import K6.C;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2277j1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2311q0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.G0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.H0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2302o1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2307p1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.O1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.W1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.X1;
import okio.Segment;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class r extends AbstractC2272i1 implements O1 {
    private static final r zzb;
    private byte zzA = 2;
    private int zzd;
    private int zze;
    private H0 zzf;
    private String zzg;
    private C3106f zzh;
    private int zzi;
    private C zzj;
    private H zzk;
    private C2311q0 zzl;
    private C3110j zzm;
    private p zzn;
    private m zzo;
    private L zzp;
    private A zzq;
    private E zzr;
    private w zzs;
    private InterfaceC2307p1 zzt;
    private InterfaceC2302o1 zzu;
    private String zzv;
    private InterfaceC2307p1 zzw;
    private boolean zzx;
    private double zzy;
    private H0 zzz;

    static {
        r rVar = new r();
        zzb = rVar;
        AbstractC2272i1.j(r.class, rVar);
    }

    private r() {
        G0 g10 = H0.f19146b;
        this.zzf = g10;
        this.zzg = "";
        W1 w10 = W1.f19202d;
        this.zzt = w10;
        this.zzu = C2277j1.f19252d;
        this.zzv = "";
        this.zzw = w10;
        this.zzx = true;
        this.zzz = g10;
    }

    public static void I(r rVar, int i10, C3108h c3108h) {
        InterfaceC2307p1 interfaceC2307p1 = rVar.zzt;
        if (!interfaceC2307p1.zzc()) {
            int size = interfaceC2307p1.size();
            rVar.zzt = interfaceC2307p1.u(size == 0 ? 10 : size + size);
        }
        rVar.zzt.set(i10, c3108h);
    }

    public final H A() {
        H h10 = this.zzk;
        return h10 == null ? H.u() : h10;
    }

    public final L B() {
        L l9 = this.zzp;
        return l9 == null ? L.w() : l9;
    }

    public final C3110j C() {
        C3110j c3110j = this.zzm;
        return c3110j == null ? C3110j.u() : c3110j;
    }

    public final m D() {
        m mVar = this.zzo;
        return mVar == null ? m.u() : mVar;
    }

    public final p E() {
        p pVar = this.zzn;
        return pVar == null ? p.u() : pVar;
    }

    public final H0 F() {
        return this.zzf;
    }

    public final String G() {
        return this.zzg;
    }

    public final InterfaceC2307p1 H() {
        return this.zzt;
    }

    public final boolean J() {
        return (this.zzd & 4096) != 0;
    }

    public final boolean K() {
        return (this.zzd & 32) != 0;
    }

    public final boolean L() {
        return (this.zzd & Segment.SIZE) != 0;
    }

    public final boolean M() {
        return (this.zzd & 64) != 0;
    }

    public final boolean N() {
        return (this.zzd & 2048) != 0;
    }

    public final boolean O() {
        return (this.zzd & 128) != 0;
    }

    public final boolean P() {
        return (this.zzd & 256) != 0;
    }

    public final boolean Q() {
        return (this.zzd & 1024) != 0;
    }

    public final boolean R() {
        return (this.zzd & 512) != 0;
    }

    public final int S() {
        int iC = h.C(this.zze);
        if (iC == 0) {
            return 1;
        }
        return iC;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzA);
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0004\u0016\u0000\u0001\u0001\u0017\u0016\u0000\u0003\u000b\u0001ᴌ\u0000\u0002ᔊ\u0001\u0003ᔈ\u0002\u0004ᴌ\u0004\u0005ᐉ\u0005\u0006ဉ\u0006\u0007ဉ\u0007\bᐉ\b\tᐉ\t\nᐉ\n\u000bЛ\fဈ\u000f\rЛ\u000eည\u0012\u000fᐉ\u000b\u0010ဉ\f\u0011ဉ\r\u0012\u0016\u0013ဉ\u000e\u0014ဇ\u0010\u0015က\u0011\u0017ဉ\u0003", new Object[]{"zzd", "zze", s.f33394a, "zzf", "zzg", "zzi", t.f33395a, "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzt", C3108h.class, "zzv", "zzw", C3108h.class, "zzz", "zzp", "zzq", "zzr", "zzu", "zzs", "zzx", "zzy", "zzh"});
        }
        if (i11 == 3) {
            return new r();
        }
        C3102b c3102b = null;
        if (i11 == 4) {
            return new q(c3102b);
        }
        if (i11 == 5) {
            return zzb;
        }
        this.zzA = abstractC2272i1 == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final int t() {
        int iD = C.d(this.zzi);
        if (iD == 0) {
            return 1;
        }
        return iD;
    }

    public final int u() {
        return this.zzt.size();
    }

    public final C2311q0 v() {
        C2311q0 c2311q0 = this.zzl;
        return c2311q0 == null ? C2311q0.u() : c2311q0;
    }

    public final A x() {
        A a10 = this.zzq;
        return a10 == null ? A.w() : a10;
    }

    public final C y() {
        C c10 = this.zzj;
        return c10 == null ? C.v() : c10;
    }

    public final E z() {
        E e10 = this.zzr;
        return e10 == null ? E.u() : e10;
    }
}
