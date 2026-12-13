package q8;

import java.io.Serializable;

/* loaded from: classes.dex */
public interface b {
    void A(String str, Object obj, Serializable serializable);

    void a(String str, Object obj);

    void b(String str, Object... objArr);

    boolean c();

    boolean d();

    void e(Object... objArr);

    void f(Integer num, String str);

    void g(String str, Throwable th);

    String getName();

    void h(Object obj, String str);

    void i(String str, Throwable th);

    void j(String str, Throwable th);

    void l(String str);

    void m(String str);

    void n(String str);

    boolean o();

    default boolean p(int i9) {
        char c3;
        if (i9 == 1) {
            c3 = '(';
        } else if (i9 == 2) {
            c3 = 30;
        } else if (i9 == 3) {
            c3 = 20;
        } else if (i9 == 4) {
            c3 = '\n';
        } else {
            if (i9 != 5) {
                throw null;
            }
            c3 = 0;
        }
        if (c3 == 0) {
            return v();
        }
        if (c3 == '\n') {
            return d();
        }
        if (c3 == 20) {
            return t();
        }
        if (c3 == 30) {
            return c();
        }
        if (c3 == '(') {
            return o();
        }
        StringBuilder sb = new StringBuilder("Level [");
        sb.append(i9 != 1 ? i9 != 2 ? i9 != 3 ? i9 != 4 ? i9 != 5 ? "null" : "TRACE" : "DEBUG" : "INFO" : "WARN" : "ERROR");
        sb.append("] not recognized.");
        throw new IllegalArgumentException(sb.toString());
    }

    void q(String str, Object... objArr);

    void r(Object obj, Object obj2, String str);

    void s(Object obj, String str);

    boolean t();

    void u(String str);

    boolean v();

    void w(String str, Object obj, Serializable serializable);

    void x(String str, Object obj, Serializable serializable);

    void y(Integer num, String str);

    void z(String str, Serializable serializable);
}
