package u;

import java.util.ArrayList;

/* loaded from: classes.dex */
class k {

    /* renamed from: h, reason: collision with root package name */
    public static int f34327h;

    /* renamed from: c, reason: collision with root package name */
    m f34330c;

    /* renamed from: d, reason: collision with root package name */
    m f34331d;

    /* renamed from: f, reason: collision with root package name */
    int f34333f;

    /* renamed from: g, reason: collision with root package name */
    int f34334g;

    /* renamed from: a, reason: collision with root package name */
    public int f34328a = 0;

    /* renamed from: b, reason: collision with root package name */
    public boolean f34329b = false;

    /* renamed from: e, reason: collision with root package name */
    ArrayList f34332e = new ArrayList();

    public k(m mVar, int i10) {
        this.f34330c = null;
        this.f34331d = null;
        int i11 = f34327h;
        this.f34333f = i11;
        f34327h = i11 + 1;
        this.f34330c = mVar;
        this.f34331d = mVar;
        this.f34334g = i10;
    }

    private long c(f fVar, long j10) {
        m mVar = fVar.f34306d;
        if (mVar instanceof i) {
            return j10;
        }
        int size = fVar.f34313k.size();
        long j11 = j10;
        for (int i10 = 0; i10 < size; i10++) {
            d dVar = (d) fVar.f34313k.get(i10);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f34306d != mVar) {
                    j11 = Math.min(j11, c(fVar2, fVar2.f34308f + j10));
                }
            }
        }
        if (fVar != mVar.f34346i) {
            return j11;
        }
        long j12 = j10 - mVar.j();
        return Math.min(Math.min(j11, c(mVar.f34345h, j12)), j12 - mVar.f34345h.f34308f);
    }

    private long d(f fVar, long j10) {
        m mVar = fVar.f34306d;
        if (mVar instanceof i) {
            return j10;
        }
        int size = fVar.f34313k.size();
        long j11 = j10;
        for (int i10 = 0; i10 < size; i10++) {
            d dVar = (d) fVar.f34313k.get(i10);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f34306d != mVar) {
                    j11 = Math.max(j11, d(fVar2, fVar2.f34308f + j10));
                }
            }
        }
        if (fVar != mVar.f34345h) {
            return j11;
        }
        long j12 = j10 + mVar.j();
        return Math.max(Math.max(j11, d(mVar.f34346i, j12)), j12 - mVar.f34346i.f34308f);
    }

    public void a(m mVar) {
        this.f34332e.add(mVar);
        this.f34331d = mVar;
    }

    public long b(t.f fVar, int i10) {
        long j10;
        m mVar;
        long j11;
        long j12;
        m mVar2 = this.f34330c;
        if (mVar2 instanceof c) {
            if (((c) mVar2).f34343f != i10) {
                return 0L;
            }
        } else if (i10 == 0) {
            if (!(mVar2 instanceof j)) {
                return 0L;
            }
        } else if (!(mVar2 instanceof l)) {
            return 0L;
        }
        f fVar2 = (i10 == 0 ? fVar.f34149e : fVar.f34151f).f34345h;
        f fVar3 = (i10 == 0 ? fVar.f34149e : fVar.f34151f).f34346i;
        boolean contains = mVar2.f34345h.f34314l.contains(fVar2);
        boolean contains2 = this.f34330c.f34346i.f34314l.contains(fVar3);
        long j13 = this.f34330c.j();
        if (!contains || !contains2) {
            if (contains) {
                j12 = d(this.f34330c.f34345h, r13.f34308f);
                j11 = this.f34330c.f34345h.f34308f + j13;
            } else if (contains2) {
                j11 = (-this.f34330c.f34346i.f34308f) + j13;
                j12 = -c(this.f34330c.f34346i, r13.f34308f);
            } else {
                j10 = r13.f34345h.f34308f + this.f34330c.j();
                mVar = this.f34330c;
            }
            return Math.max(j12, j11);
        }
        long d10 = d(this.f34330c.f34345h, 0L);
        long c10 = c(this.f34330c.f34346i, 0L);
        long j14 = d10 - j13;
        m mVar3 = this.f34330c;
        int i11 = mVar3.f34346i.f34308f;
        if (j14 >= (-i11)) {
            j14 += i11;
        }
        int i12 = mVar3.f34345h.f34308f;
        long j15 = ((-c10) - j13) - i12;
        if (j15 >= i12) {
            j15 -= i12;
        }
        float m10 = mVar3.f34339b.m(i10);
        float f10 = m10 > 0.0f ? (long) ((j15 / m10) + (j14 / (1.0f - m10))) : 0L;
        long j16 = ((long) ((f10 * m10) + 0.5f)) + j13 + ((long) ((f10 * (1.0f - m10)) + 0.5f));
        mVar = this.f34330c;
        j10 = mVar.f34345h.f34308f + j16;
        return j10 - mVar.f34346i.f34308f;
    }
}
