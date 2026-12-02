package okio;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class q0 {

    /* renamed from: a, reason: collision with root package name */
    public int f14227a;

    /* renamed from: b, reason: collision with root package name */
    public c[] f14228b = new c[8];

    private final void c(int i6, c cVar) {
        c cVar2;
        while (true) {
            int i7 = i6 << 1;
            int i8 = i7 + 1;
            int i9 = this.f14227a;
            if (i8 <= i9) {
                cVar2 = this.f14228b[i7];
                s5.h.c(cVar2);
                c cVar3 = this.f14228b[i8];
                s5.h.c(cVar3);
                if (s5.h.i(0L, cVar3.timeoutNanos() - cVar2.timeoutNanos()) >= 0) {
                    cVar2 = cVar3;
                }
            } else {
                if (i7 > i9) {
                    break;
                }
                cVar2 = this.f14228b[i7];
                s5.h.c(cVar2);
            }
            if (s5.h.i(0L, cVar2.timeoutNanos() - cVar.timeoutNanos()) <= 0) {
                break;
            }
            int i10 = cVar2.index;
            cVar2.index = i6;
            this.f14228b[i6] = cVar2;
            i6 = i10;
        }
        this.f14228b[i6] = cVar;
        cVar.index = i6;
    }

    private final void d(int i6, c cVar) {
        while (true) {
            int i7 = i6 >> 1;
            if (i7 == 0) {
                break;
            }
            c cVar2 = this.f14228b[i7];
            s5.h.c(cVar2);
            if (s5.h.i(0L, cVar.timeoutNanos() - cVar2.timeoutNanos()) <= 0) {
                break;
            }
            cVar2.index = i6;
            this.f14228b[i6] = cVar2;
            i6 = i7;
        }
        this.f14228b[i6] = cVar;
        cVar.index = i6;
    }

    public final void a(c cVar) {
        s5.h.f(cVar, "node");
        int i6 = this.f14227a + 1;
        this.f14227a = i6;
        c[] cVarArr = this.f14228b;
        if (i6 == cVarArr.length) {
            c[] cVarArr2 = new c[i6 * 2];
            kotlin.collections.g.g(cVarArr, cVarArr2, 0, 0, 0, 14, null);
            this.f14228b = cVarArr2;
        }
        d(i6, cVar);
    }

    public final c b() {
        return this.f14228b[1];
    }

    public final void e(c cVar) {
        s5.h.f(cVar, "node");
        int i6 = cVar.index;
        if (i6 != -1) {
            int i7 = this.f14227a;
            c cVar2 = this.f14228b[i7];
            s5.h.c(cVar2);
            cVar.index = -1;
            this.f14228b[i7] = null;
            this.f14227a = i7 - 1;
            if (cVar == cVar2) {
                return;
            }
            int i8 = s5.h.i(0L, cVar2.timeoutNanos() - cVar.timeoutNanos());
            if (i8 == 0) {
                this.f14228b[i6] = cVar2;
                cVar2.index = i6;
                return;
            } else if (i8 < 0) {
                c(i6, cVar2);
                return;
            } else {
                d(i6, cVar2);
                return;
            }
        }
        throw new IllegalArgumentException("Failed requirement.");
    }
}
