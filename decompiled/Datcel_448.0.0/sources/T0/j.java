package T0;

import A0.A;
import R2.C;
import a1.n;
import v0.C1372o;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public final class j extends e {

    /* renamed from: w, reason: collision with root package name */
    public final d f6421w;

    /* renamed from: x, reason: collision with root package name */
    public C f6422x;

    /* renamed from: y, reason: collision with root package name */
    public long f6423y;

    /* renamed from: z, reason: collision with root package name */
    public volatile boolean f6424z;

    public j(A0.h hVar, A0.k kVar, C1372o c1372o, int i9, Object obj, d dVar) {
        super(hVar, kVar, 2, c1372o, i9, obj, -9223372036854775807L, -9223372036854775807L);
        this.f6421w = dVar;
    }

    @Override // W0.k
    public final void a() {
        if (this.f6423y == 0) {
            this.f6421w.a(this.f6422x, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            A0.k a2 = this.f6377b.a(this.f6423y);
            A a4 = this.f6384v;
            n nVar = new n(a4, a2.f44e, a4.z(a2));
            while (!this.f6424z) {
                try {
                    int d4 = this.f6421w.f6367a.d(nVar, d.f6366w);
                    boolean z8 = false;
                    AbstractC1506a.i(d4 != 1);
                    if (d4 == 0) {
                        z8 = true;
                    }
                    if (!z8) {
                        break;
                    }
                } finally {
                    this.f6423y = nVar.f8368d - this.f6377b.f44e;
                    boolean z9 = this.f6421w.f6374u instanceof a1.l;
                }
            }
        } finally {
            D2.e.g(this.f6384v);
        }
    }

    @Override // W0.k
    public final void b() {
        this.f6424z = true;
    }
}
