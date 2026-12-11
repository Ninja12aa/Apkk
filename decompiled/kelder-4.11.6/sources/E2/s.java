package E2;

import F2.AbstractC0129e;
import F2.C0131g;
import F2.C0138n;
import F2.C0139o;
import F2.C0140p;
import F2.K;
import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import k3.AbstractC1497j;
import k3.C1504q;
import k3.InterfaceC1491d;

/* loaded from: classes.dex */
public final class s implements InterfaceC1491d {

    /* renamed from: S, reason: collision with root package name */
    public final C0123d f1387S;

    /* renamed from: T, reason: collision with root package name */
    public final int f1388T;

    /* renamed from: U, reason: collision with root package name */
    public final C0120a f1389U;

    /* renamed from: V, reason: collision with root package name */
    public final long f1390V;

    /* renamed from: W, reason: collision with root package name */
    public final long f1391W;

    public s(C0123d c0123d, int i5, C0120a c0120a, long j, long j6) {
        this.f1387S = c0123d;
        this.f1388T = i5;
        this.f1389U = c0120a;
        this.f1390V = j;
        this.f1391W = j6;
    }

    public static C0131g a(n nVar, AbstractC0129e abstractC0129e, int i5) {
        K k6 = abstractC0129e.f1554w;
        C0131g c0131g = k6 == null ? null : k6.f1507V;
        if (c0131g != null && c0131g.f1559T) {
            int[] iArr = c0131g.f1561V;
            int i6 = 0;
            if (iArr == null) {
                int[] iArr2 = c0131g.f1563X;
                if (iArr2 != null) {
                    while (i6 < iArr2.length) {
                        if (iArr2[i6] == i5) {
                            return null;
                        }
                        i6++;
                    }
                }
            } else {
                while (i6 < iArr.length) {
                    if (iArr[i6] != i5) {
                        i6++;
                    }
                }
            }
            if (nVar.f1375n < c0131g.f1562W) {
                return c0131g;
            }
        }
        return null;
    }

    @Override // k3.InterfaceC1491d
    public final void onComplete(AbstractC1497j abstractC1497j) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        long j;
        long j6;
        C0123d c0123d = this.f1387S;
        if (c0123d.f()) {
            C0140p c0140p = (C0140p) C0139o.b().f1596a;
            if (c0140p == null || c0140p.f1598T) {
                n nVar = (n) c0123d.j.get(this.f1389U);
                if (nVar != null) {
                    Object obj = nVar.f1366d;
                    if (obj instanceof AbstractC0129e) {
                        AbstractC0129e abstractC0129e = (AbstractC0129e) obj;
                        long j7 = this.f1390V;
                        int i10 = 0;
                        boolean z2 = j7 > 0;
                        int i11 = abstractC0129e.f1548q;
                        if (c0140p != null) {
                            z2 &= c0140p.f1599U;
                            i5 = c0140p.f1600V;
                            i7 = c0140p.f1601W;
                            i6 = c0140p.f1597S;
                            if (abstractC0129e.f1554w != null && !abstractC0129e.s()) {
                                C0131g a3 = a(nVar, abstractC0129e, this.f1388T);
                                if (a3 == null) {
                                    return;
                                }
                                boolean z6 = a3.f1560U && j7 > 0;
                                i7 = a3.f1562W;
                                z2 = z6;
                            }
                        } else {
                            i5 = 5000;
                            i6 = 0;
                            i7 = 100;
                        }
                        int i12 = i5;
                        int i13 = -1;
                        if (abstractC1497j.k()) {
                            i9 = 0;
                        } else if (((C1504q) abstractC1497j).f10517d) {
                            i10 = -1;
                            i9 = 100;
                        } else {
                            Exception h6 = abstractC1497j.h();
                            if (h6 instanceof D2.d) {
                                Status status = ((D2.d) h6).f1196S;
                                i8 = status.f6718S;
                                C2.b bVar = status.f6721V;
                                if (bVar != null) {
                                    i9 = i8;
                                    i10 = bVar.f807T;
                                }
                            } else {
                                i8 = 101;
                            }
                            i9 = i8;
                            i10 = -1;
                        }
                        if (z2) {
                            long j8 = this.f1391W;
                            long currentTimeMillis = System.currentTimeMillis();
                            i13 = (int) (SystemClock.elapsedRealtime() - j8);
                            j6 = currentTimeMillis;
                            j = j7;
                        } else {
                            j = 0;
                            j6 = 0;
                        }
                        t tVar = new t(new C0138n(this.f1388T, i9, i10, j, j6, null, null, i11, i13), i6, i12, i7);
                        R2.f fVar = c0123d.f1346n;
                        fVar.sendMessage(fVar.obtainMessage(18, tVar));
                    }
                }
            }
        }
    }
}
