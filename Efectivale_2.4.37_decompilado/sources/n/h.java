package n;

import androidx.constraintlayout.core.LinearSystem;
import n.d;
import n.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class h extends e {
    protected float L0 = -1.0f;
    protected int M0 = -1;
    protected int N0 = -1;
    protected boolean O0 = true;
    private d P0 = this.P;
    private int Q0 = 0;
    private int R0 = 0;
    private boolean S0;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13889a;

        static {
            int[] iArr = new int[d.b.values().length];
            f13889a = iArr;
            try {
                iArr[d.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13889a[d.b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13889a[d.b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13889a[d.b.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13889a[d.b.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13889a[d.b.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13889a[d.b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f13889a[d.b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f13889a[d.b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public h() {
        this.X.clear();
        this.X.add(this.P0);
        int length = this.W.length;
        for (int i6 = 0; i6 < length; i6++) {
            this.W[i6] = this.P0;
        }
    }

    public void A1(int i6) {
        if (this.Q0 != i6) {
            this.Q0 = i6;
            this.X.clear();
            if (this.Q0 == 1) {
                this.P0 = this.O;
            } else {
                this.P0 = this.P;
            }
            this.X.add(this.P0);
            int length = this.W.length;
            for (int i7 = 0; i7 < length; i7++) {
                this.W[i7] = this.P0;
            }
        }
    }

    @Override // n.e
    public void g(LinearSystem linearSystem, boolean z6) {
        boolean z7;
        f fVar = (f) K();
        if (fVar != null) {
            d o6 = fVar.o(d.b.LEFT);
            d o7 = fVar.o(d.b.RIGHT);
            e eVar = this.f13772a0;
            boolean z8 = true;
            if (eVar != null && eVar.Z[0] == e.b.WRAP_CONTENT) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (this.Q0 == 0) {
                o6 = fVar.o(d.b.TOP);
                o7 = fVar.o(d.b.BOTTOM);
                e eVar2 = this.f13772a0;
                if (eVar2 == null || eVar2.Z[1] != e.b.WRAP_CONTENT) {
                    z8 = false;
                }
                z7 = z8;
            }
            if (this.S0 && this.P0.n()) {
                androidx.constraintlayout.core.f q6 = linearSystem.q(this.P0);
                linearSystem.f(q6, this.P0.e());
                if (this.M0 != -1) {
                    if (z7) {
                        linearSystem.h(linearSystem.q(o7), q6, 0, 5);
                    }
                } else if (this.N0 != -1 && z7) {
                    androidx.constraintlayout.core.f q7 = linearSystem.q(o7);
                    linearSystem.h(q6, linearSystem.q(o6), 0, 5);
                    linearSystem.h(q7, q6, 0, 5);
                }
                this.S0 = false;
                return;
            }
            if (this.M0 != -1) {
                androidx.constraintlayout.core.f q8 = linearSystem.q(this.P0);
                linearSystem.e(q8, linearSystem.q(o6), this.M0, 8);
                if (z7) {
                    linearSystem.h(linearSystem.q(o7), q8, 0, 5);
                    return;
                }
                return;
            }
            if (this.N0 != -1) {
                androidx.constraintlayout.core.f q9 = linearSystem.q(this.P0);
                androidx.constraintlayout.core.f q10 = linearSystem.q(o7);
                linearSystem.e(q9, q10, -this.N0, 8);
                if (z7) {
                    linearSystem.h(q9, linearSystem.q(o6), 0, 5);
                    linearSystem.h(q10, q9, 0, 5);
                    return;
                }
                return;
            }
            if (this.L0 != -1.0f) {
                linearSystem.d(LinearSystem.s(linearSystem, linearSystem.q(this.P0), linearSystem.q(o7), this.L0));
            }
        }
    }

    @Override // n.e
    public boolean h() {
        return true;
    }

    @Override // n.e
    public boolean n0() {
        return this.S0;
    }

    @Override // n.e
    public d o(d.b bVar) {
        int i6 = a.f13889a[bVar.ordinal()];
        if (i6 != 1 && i6 != 2) {
            if ((i6 == 3 || i6 == 4) && this.Q0 == 0) {
                return this.P0;
            }
            return null;
        }
        if (this.Q0 == 1) {
            return this.P0;
        }
        return null;
    }

    @Override // n.e
    public boolean o0() {
        return this.S0;
    }

    @Override // n.e
    public void q1(LinearSystem linearSystem, boolean z6) {
        if (K() == null) {
            return;
        }
        int x6 = linearSystem.x(this.P0);
        if (this.Q0 == 1) {
            m1(x6);
            n1(0);
            L0(K().x());
            k1(0);
            return;
        }
        m1(0);
        n1(x6);
        k1(K().W());
        L0(0);
    }

    public d r1() {
        return this.P0;
    }

    public int s1() {
        return this.Q0;
    }

    public int t1() {
        return this.M0;
    }

    public int u1() {
        return this.N0;
    }

    public float v1() {
        return this.L0;
    }

    public void w1(int i6) {
        this.P0.t(i6);
        this.S0 = true;
    }

    public void x1(int i6) {
        if (i6 > -1) {
            this.L0 = -1.0f;
            this.M0 = i6;
            this.N0 = -1;
        }
    }

    public void y1(int i6) {
        if (i6 > -1) {
            this.L0 = -1.0f;
            this.M0 = -1;
            this.N0 = i6;
        }
    }

    public void z1(float f6) {
        if (f6 > -1.0f) {
            this.L0 = f6;
            this.M0 = -1;
            this.N0 = -1;
        }
    }
}
