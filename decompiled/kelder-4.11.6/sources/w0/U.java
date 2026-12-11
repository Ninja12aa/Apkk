package w0;

import Y2.I4;
import android.graphics.Rect;
import java.util.List;

/* loaded from: classes.dex */
public abstract class U {

    /* renamed from: a, reason: collision with root package name */
    public final g0 f12302a;

    /* renamed from: b, reason: collision with root package name */
    public o0.b[] f12303b;

    /* renamed from: c, reason: collision with root package name */
    public final Rect[][] f12304c;

    /* renamed from: d, reason: collision with root package name */
    public final Rect[][] f12305d;

    public U() {
        this(new g0());
    }

    public final void a() {
        o0.b[] bVarArr = this.f12303b;
        if (bVarArr != null) {
            o0.b bVar = bVarArr[0];
            o0.b bVar2 = bVarArr[1];
            g0 g0Var = this.f12302a;
            if (bVar2 == null) {
                bVar2 = g0Var.f12346a.h(2);
            }
            if (bVar == null) {
                bVar = g0Var.f12346a.h(1);
            }
            h(o0.b.a(bVar, bVar2));
            o0.b bVar3 = this.f12303b[I4.a(16)];
            if (bVar3 != null) {
                g(bVar3);
            }
            o0.b bVar4 = this.f12303b[I4.a(32)];
            if (bVar4 != null) {
                e(bVar4);
            }
            o0.b bVar5 = this.f12303b[I4.a(64)];
            if (bVar5 != null) {
                i(bVar5);
            }
        }
    }

    public abstract g0 b();

    public void c(g0 g0Var) {
        for (int i5 = 1; i5 <= 512; i5 <<= 1) {
            List<Rect> e6 = g0Var.f12346a.e(i5);
            int a3 = I4.a(i5);
            this.f12304c[a3] = (Rect[]) e6.toArray(new Rect[e6.size()]);
            if (i5 != 8) {
                List<Rect> f6 = g0Var.f12346a.f(i5);
                this.f12305d[a3] = (Rect[]) f6.toArray(new Rect[f6.size()]);
            }
        }
    }

    public void d(int i5, o0.b bVar) {
        if (this.f12303b == null) {
            this.f12303b = new o0.b[10];
        }
        for (int i6 = 1; i6 <= 512; i6 <<= 1) {
            if ((i5 & i6) != 0) {
                this.f12303b[I4.a(i6)] = bVar;
            }
        }
    }

    public abstract void f(o0.b bVar);

    public abstract void h(o0.b bVar);

    public U(g0 g0Var) {
        this.f12304c = new Rect[10][];
        this.f12305d = new Rect[10][];
        this.f12302a = g0Var;
        c(g0Var);
    }

    public void e(o0.b bVar) {
    }

    public void g(o0.b bVar) {
    }

    public void i(o0.b bVar) {
    }
}
