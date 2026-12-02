package n0;

import android.os.Build;
import android.view.View;
import f0.C0929b;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class P {

    /* renamed from: b, reason: collision with root package name */
    public static final T f12059b;

    /* renamed from: a, reason: collision with root package name */
    public final T f12060a;

    static {
        AbstractC1452H c1447c;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 34) {
            c1447c = new C1451G();
        } else if (i6 >= 31) {
            c1447c = new C1450F();
        } else if (i6 >= 30) {
            c1447c = new C1449E();
        } else if (i6 >= 29) {
            c1447c = new C1448D();
        } else {
            c1447c = new C1447C();
        }
        f12059b = c1447c.b().f12062a.a().f12062a.b().f12062a.c();
    }

    public P(T t6) {
        this.f12060a = t6;
    }

    public T a() {
        return this.f12060a;
    }

    public T b() {
        return this.f12060a;
    }

    public T c() {
        return this.f12060a;
    }

    public C1457d e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P)) {
            return false;
        }
        P p6 = (P) obj;
        if (m() == p6.m() && l() == p6.l() && Objects.equals(i(), p6.i()) && Objects.equals(g(), p6.g()) && Objects.equals(e(), p6.e())) {
            return true;
        }
        return false;
    }

    public C0929b f() {
        return i();
    }

    public C0929b g() {
        return C0929b.f7366e;
    }

    public C0929b h() {
        return i();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(m()), Boolean.valueOf(l()), i(), g(), e());
    }

    public C0929b i() {
        return C0929b.f7366e;
    }

    public C0929b j() {
        return i();
    }

    public T k(int i6, int i7, int i8, int i9) {
        return f12059b;
    }

    public boolean l() {
        return false;
    }

    public boolean m() {
        return false;
    }

    public boolean n(int i6) {
        return true;
    }

    public void d(View view) {
    }

    public void o(C0929b[] c0929bArr) {
    }

    public void p(T t6) {
    }

    public void q(C0929b c0929b) {
    }

    public void r(int i6) {
    }
}
