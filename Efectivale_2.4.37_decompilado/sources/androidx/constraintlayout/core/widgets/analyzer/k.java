package androidx.constraintlayout.core.widgets.analyzer;

import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class k {

    /* renamed from: h, reason: collision with root package name */
    public static int f2042h;

    /* renamed from: c, reason: collision with root package name */
    n f2045c;

    /* renamed from: d, reason: collision with root package name */
    n f2046d;

    /* renamed from: f, reason: collision with root package name */
    int f2048f;

    /* renamed from: g, reason: collision with root package name */
    int f2049g;

    /* renamed from: a, reason: collision with root package name */
    public int f2043a = 0;

    /* renamed from: b, reason: collision with root package name */
    public boolean f2044b = false;

    /* renamed from: e, reason: collision with root package name */
    ArrayList f2047e = new ArrayList();

    public k(n nVar, int i6) {
        this.f2045c = null;
        this.f2046d = null;
        int i7 = f2042h;
        this.f2048f = i7;
        f2042h = i7 + 1;
        this.f2045c = nVar;
        this.f2046d = nVar;
        this.f2049g = i6;
    }

    private long c(d dVar, long j6) {
        n nVar = dVar.f2018d;
        if (nVar instanceof i) {
            return j6;
        }
        int size = dVar.f2025k.size();
        long j7 = j6;
        for (int i6 = 0; i6 < size; i6++) {
            Dependency dependency = (Dependency) dVar.f2025k.get(i6);
            if (dependency instanceof d) {
                d dVar2 = (d) dependency;
                if (dVar2.f2018d != nVar) {
                    j7 = Math.min(j7, c(dVar2, dVar2.f2020f + j6));
                }
            }
        }
        if (dVar == nVar.f2076i) {
            long j8 = j6 - nVar.j();
            return Math.min(Math.min(j7, c(nVar.f2075h, j8)), j8 - nVar.f2075h.f2020f);
        }
        return j7;
    }

    private long d(d dVar, long j6) {
        n nVar = dVar.f2018d;
        if (nVar instanceof i) {
            return j6;
        }
        int size = dVar.f2025k.size();
        long j7 = j6;
        for (int i6 = 0; i6 < size; i6++) {
            Dependency dependency = (Dependency) dVar.f2025k.get(i6);
            if (dependency instanceof d) {
                d dVar2 = (d) dependency;
                if (dVar2.f2018d != nVar) {
                    j7 = Math.max(j7, d(dVar2, dVar2.f2020f + j6));
                }
            }
        }
        if (dVar == nVar.f2075h) {
            long j8 = j6 + nVar.j();
            return Math.max(Math.max(j7, d(nVar.f2076i, j8)), j8 - nVar.f2076i.f2020f);
        }
        return j7;
    }

    public void a(n nVar) {
        this.f2047e.add(nVar);
        this.f2046d = nVar;
    }

    public long b(n.f fVar, int i6) {
        n nVar;
        n nVar2;
        long j6;
        int i7;
        n nVar3 = this.f2045c;
        long j7 = 0;
        if (nVar3 instanceof b) {
            if (((b) nVar3).f2073f != i6) {
                return 0L;
            }
        } else if (i6 == 0) {
            if (!(nVar3 instanceof j)) {
                return 0L;
            }
        } else if (!(nVar3 instanceof l)) {
            return 0L;
        }
        if (i6 == 0) {
            nVar = fVar.f13779e;
        } else {
            nVar = fVar.f13781f;
        }
        d dVar = nVar.f2075h;
        if (i6 == 0) {
            nVar2 = fVar.f13779e;
        } else {
            nVar2 = fVar.f13781f;
        }
        d dVar2 = nVar2.f2076i;
        boolean contains = nVar3.f2075h.f2026l.contains(dVar);
        boolean contains2 = this.f2045c.f2076i.f2026l.contains(dVar2);
        long j8 = this.f2045c.j();
        if (contains && contains2) {
            long d6 = d(this.f2045c.f2075h, 0L);
            long c7 = c(this.f2045c.f2076i, 0L);
            long j9 = d6 - j8;
            n nVar4 = this.f2045c;
            int i8 = nVar4.f2076i.f2020f;
            if (j9 >= (-i8)) {
                j9 += i8;
            }
            int i9 = nVar4.f2075h.f2020f;
            long j10 = ((-c7) - j8) - i9;
            if (j10 >= i9) {
                j10 -= i9;
            }
            float q6 = nVar4.f2069b.q(i6);
            if (q6 > 0.0f) {
                j7 = (((float) j10) / q6) + (((float) j9) / (1.0f - q6));
            }
            float f6 = (float) j7;
            long j11 = (f6 * q6) + 0.5f + j8 + (f6 * (1.0f - q6)) + 0.5f;
            j6 = r12.f2075h.f2020f + j11;
            i7 = this.f2045c.f2076i.f2020f;
        } else {
            if (contains) {
                return Math.max(d(this.f2045c.f2075h, r12.f2020f), this.f2045c.f2075h.f2020f + j8);
            }
            if (contains2) {
                return Math.max(-c(this.f2045c.f2076i, r12.f2020f), (-this.f2045c.f2076i.f2020f) + j8);
            }
            j6 = r12.f2075h.f2020f + this.f2045c.j();
            i7 = this.f2045c.f2076i.f2020f;
        }
        return j6 - i7;
    }
}
