package U;

import android.os.Build;
import android.view.View;
import java.util.Objects;

/* loaded from: classes.dex */
public class m0 {

    /* renamed from: b, reason: collision with root package name */
    public static final q0 f6705b;

    /* renamed from: a, reason: collision with root package name */
    public final q0 f6706a;

    static {
        int i9 = Build.VERSION.SDK_INT;
        f6705b = (i9 >= 34 ? new d0() : i9 >= 31 ? new c0() : i9 >= 30 ? new b0() : i9 >= 29 ? new a0() : new Z()).b().f6712a.a().f6712a.b().f6712a.c();
    }

    public m0(q0 q0Var) {
        this.f6706a = q0Var;
    }

    public q0 a() {
        return this.f6706a;
    }

    public q0 b() {
        return this.f6706a;
    }

    public q0 c() {
        return this.f6706a;
    }

    public C0283h e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return n() == m0Var.n() && m() == m0Var.m() && Objects.equals(j(), m0Var.j()) && Objects.equals(h(), m0Var.h()) && Objects.equals(e(), m0Var.e());
    }

    public L.c f(int i9) {
        return L.c.f4119e;
    }

    public L.c g() {
        return j();
    }

    public L.c h() {
        return L.c.f4119e;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(n()), Boolean.valueOf(m()), j(), h(), e());
    }

    public L.c i() {
        return j();
    }

    public L.c j() {
        return L.c.f4119e;
    }

    public L.c k() {
        return j();
    }

    public q0 l(int i9, int i10, int i11, int i12) {
        return f6705b;
    }

    public boolean m() {
        return false;
    }

    public boolean n() {
        return false;
    }

    public boolean o(int i9) {
        return true;
    }

    public void d(View view) {
    }

    public void p(L.c[] cVarArr) {
    }

    public void q(q0 q0Var) {
    }

    public void r(L.c cVar) {
    }

    public void s(int i9) {
    }
}
