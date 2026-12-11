package w0;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public class d0 {

    /* renamed from: b, reason: collision with root package name */
    public static final g0 f12339b;

    /* renamed from: a, reason: collision with root package name */
    public final g0 f12340a;

    static {
        int i5 = Build.VERSION.SDK_INT;
        f12339b = (i5 >= 36 ? new T() : i5 >= 35 ? new S() : i5 >= 34 ? new Q() : i5 >= 31 ? new P() : i5 >= 30 ? new O() : i5 >= 29 ? new N() : new L()).b().f12346a.a().f12346a.b().f12346a.c();
    }

    public d0(g0 g0Var) {
        this.f12340a = g0Var;
    }

    public g0 a() {
        return this.f12340a;
    }

    public g0 b() {
        return this.f12340a;
    }

    public g0 c() {
        return this.f12340a;
    }

    public List<Rect> e(int i5) {
        return Collections.EMPTY_LIST;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return r() == d0Var.r() && q() == d0Var.q() && Objects.equals(l(), d0Var.l()) && Objects.equals(j(), d0Var.j()) && Objects.equals(g(), d0Var.g());
    }

    public List<Rect> f(int i5) {
        return Collections.EMPTY_LIST;
    }

    public C1819d g() {
        return null;
    }

    public o0.b h(int i5) {
        return o0.b.f11395e;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(r()), Boolean.valueOf(q()), l(), j(), g());
    }

    public o0.b i() {
        return l();
    }

    public o0.b j() {
        return o0.b.f11395e;
    }

    public o0.b k() {
        return l();
    }

    public o0.b l() {
        return o0.b.f11395e;
    }

    public o0.b m() {
        return l();
    }

    public g0 p(int i5, int i6, int i7, int i8) {
        return f12339b;
    }

    public boolean q() {
        return false;
    }

    public boolean r() {
        return false;
    }

    public boolean s(int i5) {
        return true;
    }

    public void o() {
    }

    public void d(View view) {
    }

    public void n(View view) {
    }

    public void t(C1821f c1821f) {
    }

    public void u(o0.b[] bVarArr) {
    }

    public void v(g0 g0Var) {
    }

    public void w(o0.b bVar) {
    }

    public void x(int i5) {
    }

    public void y(Rect[][] rectArr) {
    }

    public void z(Rect[][] rectArr) {
    }
}
