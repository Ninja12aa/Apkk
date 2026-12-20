package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: UnknownFieldSchema.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class l0<T, B> {
    public abstract void a(B b10, int i10, int i11);

    public abstract void b(int i10, long j10, Object obj);

    public abstract void c(int i10, Object obj, Object obj2);

    public abstract void d(B b10, int i10, AbstractC2416i abstractC2416i);

    public abstract void e(int i10, long j10, Object obj);

    public abstract m0 f(Object obj);

    public abstract m0 g(Object obj);

    public abstract int h(T t10);

    public abstract int i(T t10);

    public abstract void j(Object obj);

    public abstract m0 k(Object obj, Object obj2);

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean l(int i10, C2418k c2418k, Object obj) throws A {
        int i11 = c2418k.f21340b;
        int i12 = i11 >>> 3;
        int i13 = i11 & 7;
        if (i13 == 0) {
            c2418k.y(0);
            e(i12, c2418k.f21339a.q(), obj);
            return true;
        }
        if (i13 == 1) {
            c2418k.y(1);
            b(i12, c2418k.f21339a.n(), obj);
            return true;
        }
        if (i13 == 2) {
            d(obj, i12, c2418k.f());
            return true;
        }
        if (i13 != 3) {
            if (i13 == 4) {
                if (i10 != 0) {
                    return false;
                }
                throw new A("Protocol message end-group tag did not match expected tag.");
            }
            if (i13 != 5) {
                throw A.c();
            }
            c2418k.y(5);
            a(obj, i12, c2418k.f21339a.m());
            return true;
        }
        m0 m0VarM = m();
        int i14 = (i12 << 3) | 4;
        int i15 = i10 + 1;
        if (i15 >= 100) {
            throw new A("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (c2418k.b() != Integer.MAX_VALUE && l(i15, c2418k, m0VarM)) {
        }
        if (i14 != c2418k.f21340b) {
            throw new A("Protocol message end-group tag did not match expected tag.");
        }
        c(i12, obj, p(m0VarM));
        return true;
    }

    public abstract m0 m();

    public abstract void n(Object obj, B b10);

    public abstract void o(Object obj, T t10);

    public abstract m0 p(Object obj);

    public abstract void q(T t10, Writer writer);

    public abstract void r(T t10, Writer writer);
}
