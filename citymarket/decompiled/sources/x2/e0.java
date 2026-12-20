package x2;

import android.content.Intent;
import g3.q;
import java.util.Set;

/* loaded from: classes.dex */
public class e0 extends l {

    /* renamed from: k, reason: collision with root package name */
    private static final Set f35917k = x3.v.g("FromWKT");

    /* renamed from: i, reason: collision with root package name */
    private final e3.b f35918i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f35919j;

    e0(h1 h1Var, e3.a aVar, g gVar) {
        super(h1Var, aVar, gVar);
        this.f35918i = f.c("commandExpression", aVar);
    }

    private i M(boolean z10) {
        if (z10) {
            this.f35919j = false;
        }
        q.b u10 = u(this.f35918i);
        if (u10.o() == q.a.WAIT) {
            if (z10) {
                this.f35919j = true;
            }
            return i.SUCCESS_WAIT;
        }
        if (u10.o() == q.a.FAIL) {
            L(u10.k());
            return i.FAILURE;
        }
        if (u10.o() != q.a.UNKNOWN && (this.f35918i.a() instanceof g3.d0)) {
            g3.d0 d0Var = (g3.d0) this.f35918i.a();
            if (f35917k.contains(d0Var.getMethod())) {
                E(new e3.b(null, d0Var.u().toString(), d0Var.u()), u10);
            }
        }
        return i.SUCCESS_CONTINUE;
    }

    public static boolean N(e3.a aVar) {
        return f.d(aVar, "commandExpression");
    }

    @Override // x2.b
    public boolean d() {
        return M(true).b();
    }

    @Override // x2.b
    public i f(int i10, int i11, Intent intent) {
        D(i10, i11, intent);
        return M(false);
    }

    @Override // x2.b
    public i g(int i10, String[] strArr, int[] iArr) {
        H(i10, strArr, iArr);
        return M(false);
    }

    @Override // x2.b
    public boolean h() {
        return this.f35919j;
    }
}
