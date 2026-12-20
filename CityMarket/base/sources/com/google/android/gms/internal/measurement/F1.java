package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class F1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final F1 f17397d = new F1(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H2 f17398a = new H2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f17399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17400c;

    private F1() {
    }

    private F1(boolean z10) {
        a();
        a();
    }

    public static void d(AbstractC1923w1 abstractC1923w1, zzaig zzaigVar, int i10, Object obj) {
        if (zzaigVar == zzaig.zzj) {
            abstractC1923w1.c(i10, 3);
            ((InterfaceC1806p2) obj).d(abstractC1923w1);
            abstractC1923w1.c(i10, 4);
            return;
        }
        abstractC1923w1.c(i10, zzaigVar.zzb());
        zzaih zzaihVar = zzaih.INT;
        switch (zzaigVar.ordinal()) {
            case 0:
                abstractC1923w1.v(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                abstractC1923w1.t(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                abstractC1923w1.u(((Long) obj).longValue());
                break;
            case 3:
                abstractC1923w1.u(((Long) obj).longValue());
                break;
            case 4:
                abstractC1923w1.r(((Integer) obj).intValue());
                break;
            case 5:
                abstractC1923w1.v(((Long) obj).longValue());
                break;
            case 6:
                abstractC1923w1.t(((Integer) obj).intValue());
                break;
            case 7:
                abstractC1923w1.q(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof AbstractC1754m1)) {
                    abstractC1923w1.w((String) obj);
                } else {
                    abstractC1923w1.l((AbstractC1754m1) obj);
                }
                break;
            case 9:
                ((InterfaceC1806p2) obj).d(abstractC1923w1);
                break;
            case 10:
                abstractC1923w1.p((InterfaceC1806p2) obj);
                break;
            case 11:
                if (!(obj instanceof AbstractC1754m1)) {
                    byte[] bArr = (byte[]) obj;
                    abstractC1923w1.m(bArr.length, bArr);
                } else {
                    abstractC1923w1.l((AbstractC1754m1) obj);
                }
                break;
            case 12:
                abstractC1923w1.s(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof Q1)) {
                    abstractC1923w1.r(((Integer) obj).intValue());
                } else {
                    abstractC1923w1.r(((Q1) obj).zza());
                }
                break;
            case 14:
                abstractC1923w1.t(((Integer) obj).intValue());
                break;
            case 15:
                abstractC1923w1.v(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                abstractC1923w1.s((iIntValue >> 31) ^ (iIntValue + iIntValue));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                abstractC1923w1.u((jLongValue >> 63) ^ (jLongValue + jLongValue));
                break;
        }
    }

    public static int e(zzaig zzaigVar, int i10, Object obj) {
        int iNumberOfLeadingZeros;
        int iB;
        int iC;
        int iC2;
        int iC3 = androidx.camera.camera2.pipe.internal.j.c(i10 << 3, 9, 352) >>> 6;
        if (zzaigVar == zzaig.zzj) {
            iC3 += iC3;
        }
        zzaig zzaigVar2 = zzaig.zza;
        zzaih zzaihVar = zzaih.INT;
        int iG = 4;
        switch (zzaigVar.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                iG = 8;
                return iG + iC3;
            case 1:
                ((Float) obj).getClass();
                return iG + iC3;
            case 2:
                iNumberOfLeadingZeros = Long.numberOfLeadingZeros(((Long) obj).longValue());
                iC2 = 640 - (iNumberOfLeadingZeros * 9);
                iG = iC2 >>> 6;
                return iG + iC3;
            case 3:
                iNumberOfLeadingZeros = Long.numberOfLeadingZeros(((Long) obj).longValue());
                iC2 = 640 - (iNumberOfLeadingZeros * 9);
                iG = iC2 >>> 6;
                return iG + iC3;
            case 4:
                iNumberOfLeadingZeros = Long.numberOfLeadingZeros(((Integer) obj).intValue());
                iC2 = 640 - (iNumberOfLeadingZeros * 9);
                iG = iC2 >>> 6;
                return iG + iC3;
            case 5:
                ((Long) obj).getClass();
                iG = 8;
                return iG + iC3;
            case 6:
                ((Integer) obj).getClass();
                return iG + iC3;
            case 7:
                ((Boolean) obj).getClass();
                iG = 1;
                return iG + iC3;
            case 8:
                if (obj instanceof AbstractC1754m1) {
                    iB = ((AbstractC1754m1) obj).c();
                    iC = androidx.camera.camera2.pipe.internal.j.c(iB, 9, 352);
                } else {
                    iB = V2.b((String) obj);
                    iC = androidx.camera.camera2.pipe.internal.j.c(iB, 9, 352);
                }
                iG = (iC >>> 6) + iB;
                return iG + iC3;
            case 9:
                iG = ((InterfaceC1806p2) obj).g();
                return iG + iC3;
            case 10:
                if (obj instanceof C1569b2) {
                    C1569b2 c1569b2 = (C1569b2) obj;
                    iB = c1569b2.f17895c != null ? c1569b2.f17895c.c() : c1569b2.f17896d.g();
                    iC = androidx.camera.camera2.pipe.internal.j.c(iB, 9, 352);
                } else {
                    iB = ((InterfaceC1806p2) obj).g();
                    iC = androidx.camera.camera2.pipe.internal.j.c(iB, 9, 352);
                }
                iG = (iC >>> 6) + iB;
                return iG + iC3;
            case 11:
                if (obj instanceof AbstractC1754m1) {
                    iB = ((AbstractC1754m1) obj).c();
                    iC = androidx.camera.camera2.pipe.internal.j.c(iB, 9, 352);
                } else {
                    iB = ((byte[]) obj).length;
                    iC = androidx.camera.camera2.pipe.internal.j.c(iB, 9, 352);
                }
                iG = (iC >>> 6) + iB;
                return iG + iC3;
            case 12:
                iG = (352 - (Integer.numberOfLeadingZeros(((Integer) obj).intValue()) * 9)) >>> 6;
                return iG + iC3;
            case 13:
                iNumberOfLeadingZeros = obj instanceof Q1 ? Long.numberOfLeadingZeros(((Q1) obj).zza()) : Long.numberOfLeadingZeros(((Integer) obj).intValue());
                iC2 = 640 - (iNumberOfLeadingZeros * 9);
                iG = iC2 >>> 6;
                return iG + iC3;
            case 14:
                ((Integer) obj).getClass();
                return iG + iC3;
            case 15:
                ((Long) obj).getClass();
                iG = 8;
                return iG + iC3;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                iC2 = androidx.camera.camera2.pipe.internal.j.c((iIntValue >> 31) ^ (iIntValue + iIntValue), 9, 352);
                iG = iC2 >>> 6;
                return iG + iC3;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                iNumberOfLeadingZeros = Long.numberOfLeadingZeros((jLongValue >> 63) ^ (jLongValue + jLongValue));
                iC2 = 640 - (iNumberOfLeadingZeros * 9);
                iG = iC2 >>> 6;
                return iG + iC3;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int f(E1 e10, Object obj) {
        e10.zzb();
        throw null;
    }

    public final void a() {
        if (this.f17399b) {
            return;
        }
        H2 h10 = this.f17398a;
        h10.d();
        int i10 = h10.f17455b;
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = h10.a(i11).f17373b;
            if (obj instanceof O1) {
                O1 o10 = (O1) obj;
                o10.getClass();
                C1975z2.f18520b.b(o10.getClass()).a(o10);
                o10.m();
            }
        }
        if (!h10.f17456c) {
            h10.d();
            Object[] objArr = h10.f17454a;
            if (objArr != null && h10.f17455b > 0) {
                ((E2) objArr[0]).f17372a.zzd();
                throw null;
            }
            h10.f17456c = true;
        }
        this.f17399b = true;
    }

    public final Iterator b() {
        H2 h10 = this.f17398a;
        if (h10.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.f17400c ? new C1552a2(((G2) h10.entrySet()).iterator()) : ((G2) h10.entrySet()).iterator();
    }

    public final boolean c() {
        H2 h10 = this.f17398a;
        h10.d();
        if (h10.f17455b <= 0) {
            return true;
        }
        h10.a(0).f17372a.zzc();
        throw null;
    }

    public final Object clone() {
        F1 f10 = new F1();
        H2 h10 = this.f17398a;
        h10.d();
        if (h10.f17455b <= 0) {
            f10.f17400c = this.f17400c;
            return f10;
        }
        E2 e2A = h10.a(0);
        E1 e10 = e2A.f17372a;
        Object obj = e2A.f17373b;
        e10.zzd();
        throw null;
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F1)) {
            return false;
        }
        H2 h10 = ((F1) obj).f17398a;
        H2 h11 = this.f17398a;
        h11.d();
        int i10 = h11.f17455b;
        h10.d();
        if (i10 == h10.f17455b && h11.keySet().equals(h10.keySet())) {
            for (Map.Entry entry : (G2) h11.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                Object obj2 = h10.get(key);
                if (value == obj2) {
                    zEquals = true;
                } else if (value == null || obj2 == null) {
                    zEquals = false;
                } else if (value instanceof C1569b2) {
                    zEquals = value.equals(obj2);
                } else {
                    zEquals = obj2 instanceof C1569b2 ? obj2.equals(value) : value.equals(obj2);
                }
                if (!zEquals) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f17398a.hashCode();
    }
}
