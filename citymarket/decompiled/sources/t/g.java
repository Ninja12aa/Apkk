package t;

import t.d;
import t.e;

/* loaded from: classes.dex */
public class g extends e {

    /* renamed from: w0, reason: collision with root package name */
    protected float f34198w0 = -1.0f;

    /* renamed from: x0, reason: collision with root package name */
    protected int f34199x0 = -1;

    /* renamed from: y0, reason: collision with root package name */
    protected int f34200y0 = -1;

    /* renamed from: z0, reason: collision with root package name */
    private d f34201z0 = this.C;
    private int A0 = 0;
    private int B0 = 0;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f34202a;

        static {
            int[] iArr = new int[d.b.values().length];
            f34202a = iArr;
            try {
                iArr[d.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34202a[d.b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34202a[d.b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f34202a[d.b.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f34202a[d.b.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f34202a[d.b.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f34202a[d.b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f34202a[d.b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f34202a[d.b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public g() {
        this.K.clear();
        this.K.add(this.f34201z0);
        int length = this.J.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.J[i10] = this.f34201z0;
        }
    }

    @Override // t.e
    public void F0(s.d dVar) {
        if (E() == null) {
            return;
        }
        int y10 = dVar.y(this.f34201z0);
        if (this.A0 == 1) {
            B0(y10);
            C0(0);
            e0(E().t());
            A0(0);
            return;
        }
        B0(0);
        C0(y10);
        A0(E().N());
        e0(0);
    }

    public int G0() {
        return this.A0;
    }

    public int H0() {
        return this.f34199x0;
    }

    public int I0() {
        return this.f34200y0;
    }

    public float J0() {
        return this.f34198w0;
    }

    public void K0(int i10) {
        if (i10 > -1) {
            this.f34198w0 = -1.0f;
            this.f34199x0 = i10;
            this.f34200y0 = -1;
        }
    }

    public void L0(int i10) {
        if (i10 > -1) {
            this.f34198w0 = -1.0f;
            this.f34199x0 = -1;
            this.f34200y0 = i10;
        }
    }

    public void M0(float f10) {
        if (f10 > -1.0f) {
            this.f34198w0 = f10;
            this.f34199x0 = -1;
            this.f34200y0 = -1;
        }
    }

    public void N0(int i10) {
        if (this.A0 == i10) {
            return;
        }
        this.A0 = i10;
        this.K.clear();
        this.f34201z0 = this.A0 == 1 ? this.B : this.C;
        this.K.add(this.f34201z0);
        int length = this.J.length;
        for (int i11 = 0; i11 < length; i11++) {
            this.J[i11] = this.f34201z0;
        }
    }

    @Override // t.e
    public void f(s.d dVar) {
        f fVar = (f) E();
        if (fVar == null) {
            return;
        }
        d k10 = fVar.k(d.b.LEFT);
        d k11 = fVar.k(d.b.RIGHT);
        e eVar = this.N;
        boolean z10 = eVar != null && eVar.M[0] == e.b.WRAP_CONTENT;
        if (this.A0 == 0) {
            k10 = fVar.k(d.b.TOP);
            k11 = fVar.k(d.b.BOTTOM);
            e eVar2 = this.N;
            z10 = eVar2 != null && eVar2.M[1] == e.b.WRAP_CONTENT;
        }
        if (this.f34199x0 != -1) {
            s.i q10 = dVar.q(this.f34201z0);
            dVar.e(q10, dVar.q(k10), this.f34199x0, 8);
            if (z10) {
                dVar.h(dVar.q(k11), q10, 0, 5);
                return;
            }
            return;
        }
        if (this.f34200y0 == -1) {
            if (this.f34198w0 != -1.0f) {
                dVar.d(s.d.s(dVar, dVar.q(this.f34201z0), dVar.q(k11), this.f34198w0));
                return;
            }
            return;
        }
        s.i q11 = dVar.q(this.f34201z0);
        s.i q12 = dVar.q(k11);
        dVar.e(q11, q12, -this.f34200y0, 8);
        if (z10) {
            dVar.h(q11, dVar.q(k10), 0, 5);
            dVar.h(q12, q11, 0, 5);
        }
    }

    @Override // t.e
    public boolean g() {
        return true;
    }

    @Override // t.e
    public d k(d.b bVar) {
        switch (a.f34202a[bVar.ordinal()]) {
            case 1:
            case 2:
                if (this.A0 == 1) {
                    return this.f34201z0;
                }
                break;
            case 3:
            case 4:
                if (this.A0 == 0) {
                    return this.f34201z0;
                }
                break;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
        }
        throw new AssertionError(bVar.name());
    }
}
