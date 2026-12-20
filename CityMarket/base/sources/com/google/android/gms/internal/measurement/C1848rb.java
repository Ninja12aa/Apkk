package com.google.android.gms.internal.measurement;

import java.io.FileInputStream;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.rb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1848rb extends O1 implements InterfaceC1823q2 {
    private static final U1 zzk = new C1815pb();
    private static final C1848rb zzq;
    private int zzb;
    private boolean zze;
    private long zzg;
    private Y1 zzh;
    private Y1 zzi;
    private T1 zzj;
    private C1916vb zzl;
    private boolean zzm;
    private boolean zzn;
    private C1798ob zzo;
    private boolean zzp;
    private AbstractC1754m1 zzd = AbstractC1754m1.f18152b;
    private String zzf = "";

    static {
        C1848rb c1848rb = new C1848rb();
        zzq = c1848rb;
        O1.t(C1848rb.class, c1848rb);
    }

    private C1848rb() {
        A2 a10 = A2.f17269e;
        this.zzh = a10;
        this.zzi = a10;
        this.zzj = P1.f17628e;
    }

    public static C1848rb M(FileInputStream fileInputStream, A1 a10) throws C1603d2 {
        O1 o1J = O1.j(zzq, AbstractC1805p1.h(fileInputStream), a10);
        O1.w(o1J);
        return (C1848rb) o1J;
    }

    public static C1832qb N() {
        return (C1832qb) zzq.o();
    }

    public static C1848rb O() {
        return zzq;
    }

    public final boolean A() {
        return this.zze;
    }

    public final String B() {
        return this.zzf;
    }

    public final long C() {
        return this.zzg;
    }

    public final Y1 D() {
        return this.zzh;
    }

    public final List E() {
        return this.zzi;
    }

    public final V1 F() {
        return new V1(this.zzj, zzk);
    }

    public final boolean G() {
        return (this.zzb & 16) != 0;
    }

    public final C1916vb H() {
        C1916vb c1916vb = this.zzl;
        return c1916vb == null ? C1916vb.A() : c1916vb;
    }

    public final boolean I() {
        return this.zzm;
    }

    public final boolean J() {
        return this.zzn;
    }

    public final C1798ob K() {
        C1798ob c1798ob = this.zzo;
        return c1798ob == null ? C1798ob.y() : c1798ob;
    }

    public final boolean L() {
        return this.zzp;
    }

    public final /* synthetic */ void P(long j10) {
        this.zzb |= 8;
        this.zzg = j10;
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzq, "\u0004\f\u0000\u0001\u0001\r\f\u0000\u0003\u0000\u0001ည\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005\u001a\u0006\u001a\u0007ࠬ\bဉ\u0004\nဇ\u0005\u000bဇ\u0006\fဉ\u0007\rဇ\b", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", zzaea.zzc(), "zzl", "zzm", "zzn", "zzo", "zzp"});
        }
        if (i11 == 3) {
            return new C1848rb();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1832qb(bArr);
        }
        if (i11 == 5) {
            return zzq;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(C1848rb.class);
    }

    public final boolean y() {
        return (this.zzb & 1) != 0;
    }

    public final AbstractC1754m1 z() {
        return this.zzd;
    }
}
