package u2;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import t2.C1709e;
import t2.InterfaceC1708d;
import v2.AbstractC1844f;
import v2.C1834D;
import v2.C1842d;
import v2.C1847i;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class y implements b3.d {

    /* renamed from: H, reason: collision with root package name */
    public final C1807f f13576H;

    /* renamed from: L, reason: collision with root package name */
    public final int f13577L;

    /* renamed from: M, reason: collision with root package name */
    public final C1803b f13578M;

    /* renamed from: Q, reason: collision with root package name */
    public final long f13579Q;

    /* renamed from: X, reason: collision with root package name */
    public final long f13580X;

    public y(C1807f c1807f, int i6, C1803b c1803b, long j, long j6) {
        this.f13576H = c1807f;
        this.f13577L = i6;
        this.f13578M = c1803b;
        this.f13579Q = j;
        this.f13580X = j6;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0031 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C1842d a(t tVar, AbstractC1844f abstractC1844f, int i6) {
        C1842d c1842d;
        C1834D c1834d = abstractC1844f.f13778u;
        if (c1834d == null) {
            c1842d = null;
        } else {
            c1842d = c1834d.f13712Q;
        }
        if (c1842d != null && c1842d.f13738L) {
            int[] iArr = c1842d.f13740Q;
            int i7 = 0;
            if (iArr == null) {
                int[] iArr2 = c1842d.f13742Y;
                if (iArr2 != null) {
                    while (i7 < iArr2.length) {
                        if (iArr2[i7] == i6) {
                            break;
                        }
                        i7++;
                    }
                }
                if (tVar.f13565p >= c1842d.f13741X) {
                    return c1842d;
                }
            } else {
                while (i7 < iArr.length) {
                    if (iArr[i7] == i6) {
                        if (tVar.f13565p >= c1842d.f13741X) {
                            break;
                        }
                    } else {
                        i7++;
                    }
                }
            }
        }
        return null;
    }

    @Override // b3.d
    public final void h(b3.i iVar) {
        boolean z3;
        int i6;
        int i7;
        int i8;
        int i9;
        long j;
        long j6;
        if (this.f13576H.b()) {
            v2.l lVar = (v2.l) v2.k.b().f13795a;
            if (lVar == null || lVar.f13797L) {
                t tVar = (t) this.f13576H.j.get(this.f13578M);
                if (tVar != null) {
                    InterfaceC1708d interfaceC1708d = tVar.f13556f;
                    if (interfaceC1708d instanceof AbstractC1844f) {
                        AbstractC1844f abstractC1844f = (AbstractC1844f) interfaceC1708d;
                        boolean z4 = true;
                        int i10 = 0;
                        if (this.f13579Q > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        int i11 = abstractC1844f.f13773p;
                        int i12 = 100;
                        if (lVar != null) {
                            z3 &= lVar.f13798M;
                            int i13 = lVar.f13799Q;
                            int i14 = lVar.f13800X;
                            i6 = lVar.f13796H;
                            if (abstractC1844f.f13778u != null && !abstractC1844f.g()) {
                                C1842d a6 = a(tVar, abstractC1844f, this.f13577L);
                                if (a6 != null) {
                                    if (!a6.f13739M || this.f13579Q <= 0) {
                                        z4 = false;
                                    }
                                    i14 = a6.f13741X;
                                    z3 = z4;
                                } else {
                                    return;
                                }
                            }
                            i8 = i13;
                            i7 = i14;
                        } else {
                            i6 = 0;
                            i7 = 100;
                            i8 = 5000;
                        }
                        C1807f c1807f = this.f13576H;
                        int i15 = -1;
                        if (iVar.g()) {
                            i9 = 0;
                        } else {
                            if (!((b3.o) iVar).f6247d) {
                                Exception c6 = iVar.c();
                                if (c6 instanceof C1709e) {
                                    Status status = ((C1709e) c6).f13020H;
                                    i12 = status.f6536H;
                                    s2.b bVar = status.f6539Q;
                                    if (bVar != null) {
                                        i10 = bVar.f12765L;
                                        i9 = i12;
                                    }
                                } else {
                                    i9 = 101;
                                    i10 = -1;
                                }
                            }
                            i9 = i12;
                            i10 = -1;
                        }
                        if (z3) {
                            long j7 = this.f13579Q;
                            long j8 = this.f13580X;
                            long currentTimeMillis = System.currentTimeMillis();
                            i15 = (int) (SystemClock.elapsedRealtime() - j8);
                            j6 = currentTimeMillis;
                            j = j7;
                        } else {
                            j = 0;
                            j6 = 0;
                        }
                        z zVar = new z(new C1847i(this.f13577L, i9, i10, j, j6, null, null, i11, i15), i6, i8, i7);
                        I2.e eVar = c1807f.f13532n;
                        eVar.sendMessage(eVar.obtainMessage(18, zVar));
                    }
                }
            }
        }
    }
}
