package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1890u2 implements C2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1806p2 f18404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f18405b;

    private C1890u2(L2 l9, B1 b10, InterfaceC1806p2 interfaceC1806p2) {
        this.f18405b = interfaceC1806p2 instanceof L1;
        this.f18404a = interfaceC1806p2;
    }

    public static C1890u2 j(N2 n10, C1 c10, InterfaceC1806p2 interfaceC1806p2) {
        return new C1890u2(n10, c10, interfaceC1806p2);
    }

    @Override // com.google.android.gms.internal.measurement.C2
    public final void a(Object obj) {
        ((O1) obj).zzc.c();
        ((L1) obj).zzb.a();
    }

    @Override // com.google.android.gms.internal.measurement.C2
    public final int b(O1 o10) {
        int iHashCode = o10.zzc.hashCode();
        if (!this.f18405b) {
            return iHashCode;
        }
        return ((L1) o10).zzb.f17398a.hashCode() + (iHashCode * 53);
    }

    @Override // com.google.android.gms.internal.measurement.C2
    public final void c(Object obj, Object obj2) {
        D2.a(obj, obj2);
        if (!this.f18405b || ((L1) obj2).zzb.f17398a.isEmpty()) {
            return;
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.C2
    public final void d(Object obj, byte[] bArr, int i10, int i11, C1602d1 c1602d1) {
        O1 o10 = (O1) obj;
        if (o10.zzc == M2.f17560f) {
            o10.zzc = M2.a();
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.C2
    public final boolean e(Object obj) {
        ((L1) obj).zzb.c();
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.C2
    public final int f(O1 o10) {
        M2 m10 = o10.zzc;
        int iE = m10.f17564d;
        if (iE == -1) {
            iE = 0;
            for (int i10 = 0; i10 < m10.f17561a; i10++) {
                int i11 = m10.f17562b[i10] >>> 3;
                AbstractC1754m1 abstractC1754m1 = (AbstractC1754m1) m10.f17563c[i10];
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(8) * 9;
                int iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(16) * 9;
                int iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i11) * 9;
                int iNumberOfLeadingZeros4 = Integer.numberOfLeadingZeros(24) * 9;
                int iC = abstractC1754m1.c();
                int i12 = (352 - iNumberOfLeadingZeros) >>> 6;
                iE = p246p8.a.e((352 - iNumberOfLeadingZeros4) >>> 6, (androidx.camera.camera2.pipe.internal.j.c(iC, 9, 352) >>> 6) + iC, ((352 - iNumberOfLeadingZeros2) >>> 6) + ((352 - iNumberOfLeadingZeros3) >>> 6) + i12 + i12, iE);
            }
            m10.f17564d = iE;
        }
        if (!this.f18405b) {
            return iE;
        }
        H2 h10 = ((L1) o10).zzb.f17398a;
        h10.d();
        if (h10.f17455b <= 0) {
            return iE;
        }
        E2 e2A = h10.a(0);
        E1 e10 = e2A.f17372a;
        Object obj = e2A.f17373b;
        e10.zzc();
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.C2
    public final void g(Object obj, C1940x1 c1940x1) {
        Iterator itB = ((L1) obj).zzb.b();
        if (itB.hasNext()) {
            ((E1) ((Map.Entry) itB.next()).getKey()).zzc();
            throw null;
        }
        M2 m10 = ((O1) obj).zzc;
        for (int i10 = 0; i10 < m10.f17561a; i10++) {
            int i11 = m10.f17562b[i10] >>> 3;
            Object obj2 = m10.f17563c[i10];
            c1940x1.getClass();
            boolean z10 = obj2 instanceof AbstractC1754m1;
            AbstractC1923w1 abstractC1923w1 = c1940x1.f18465a;
            if (z10) {
                abstractC1923w1.o(i11, (AbstractC1754m1) obj2);
            } else {
                abstractC1923w1.n(i11, (InterfaceC1806p2) obj2);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.C2
    public final boolean h(O1 o10, Object obj) {
        if (!o10.zzc.equals(((O1) obj).zzc)) {
            return false;
        }
        if (this.f18405b) {
            return ((L1) o10).zzb.equals(((L1) obj).zzb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.C2
    public final void i(Object obj, C1822q1 c1822q1, A1 a10) {
        N2.i(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.C2
    public final O1 zza() {
        InterfaceC1806p2 interfaceC1806p2 = this.f18404a;
        return interfaceC1806p2 instanceof O1 ? ((O1) interfaceC1806p2).n() : ((J1) interfaceC1806p2.f()).o();
    }
}
