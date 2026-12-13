package U;

/* loaded from: classes.dex */
public abstract class e0 {

    /* renamed from: a, reason: collision with root package name */
    public final q0 f6673a;

    /* renamed from: b, reason: collision with root package name */
    public L.c[] f6674b;

    public e0() {
        this(new q0());
    }

    public final void a() {
        L.c[] cVarArr = this.f6674b;
        if (cVarArr != null) {
            L.c cVar = cVarArr[0];
            L.c cVar2 = cVarArr[1];
            q0 q0Var = this.f6673a;
            if (cVar2 == null) {
                cVar2 = q0Var.f6712a.f(2);
            }
            if (cVar == null) {
                cVar = q0Var.f6712a.f(1);
            }
            g(L.c.a(cVar, cVar2));
            L.c cVar3 = this.f6674b[P7.i.m(16)];
            if (cVar3 != null) {
                f(cVar3);
            }
            L.c cVar4 = this.f6674b[P7.i.m(32)];
            if (cVar4 != null) {
                d(cVar4);
            }
            L.c cVar5 = this.f6674b[P7.i.m(64)];
            if (cVar5 != null) {
                h(cVar5);
            }
        }
    }

    public abstract q0 b();

    public void c(int i9, L.c cVar) {
        if (this.f6674b == null) {
            this.f6674b = new L.c[10];
        }
        for (int i10 = 1; i10 <= 512; i10 <<= 1) {
            if ((i9 & i10) != 0) {
                this.f6674b[P7.i.m(i10)] = cVar;
            }
        }
    }

    public abstract void e(L.c cVar);

    public abstract void g(L.c cVar);

    public e0(q0 q0Var) {
        this.f6673a = q0Var;
    }

    public void d(L.c cVar) {
    }

    public void f(L.c cVar) {
    }

    public void h(L.c cVar) {
    }
}
