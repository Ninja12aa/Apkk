package V3;

import a4.C0673b;
import a4.C0675d;
import a4.EnumC0674c;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class p extends S3.D {

    /* renamed from: c, reason: collision with root package name */
    public static final l f4624c = new l(1, S3.C.DOUBLE);

    /* renamed from: a, reason: collision with root package name */
    public final S3.l f4625a;

    /* renamed from: b, reason: collision with root package name */
    public final S3.C f4626b;

    public p(S3.l lVar, S3.C c6) {
        this.f4625a = lVar;
        this.f4626b = c6;
    }

    public static Serializable d(C0673b c0673b, EnumC0674c enumC0674c) {
        int i6 = o.f4623a[enumC0674c.ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                return null;
            }
            c0673b.d();
            return new U3.o(true);
        }
        c0673b.J();
        return new ArrayList();
    }

    @Override // S3.D
    public final Object a(C0673b c0673b) {
        String str;
        boolean z3;
        EnumC0674c R3 = c0673b.R();
        Object d6 = d(c0673b, R3);
        if (d6 == null) {
            return c(c0673b, R3);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (c0673b.hasNext()) {
                if (d6 instanceof Map) {
                    str = c0673b.M();
                } else {
                    str = null;
                }
                EnumC0674c R6 = c0673b.R();
                Serializable d7 = d(c0673b, R6);
                if (d7 != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (d7 == null) {
                    d7 = c(c0673b, R6);
                }
                if (d6 instanceof List) {
                    ((List) d6).add(d7);
                } else {
                    ((Map) d6).put(str, d7);
                }
                if (z3) {
                    arrayDeque.addLast(d6);
                    d6 = d7;
                }
            } else {
                if (d6 instanceof List) {
                    c0673b.F();
                } else {
                    c0673b.f();
                }
                if (arrayDeque.isEmpty()) {
                    return d6;
                }
                d6 = arrayDeque.removeLast();
            }
        }
    }

    @Override // S3.D
    public final void b(C0675d c0675d, Object obj) {
        if (obj == null) {
            c0675d.q();
            return;
        }
        S3.D c6 = this.f4625a.c(new Z3.a(obj.getClass()));
        if (c6 instanceof p) {
            c0675d.d();
            c0675d.f();
        } else {
            c6.b(c0675d, obj);
        }
    }

    public final Serializable c(C0673b c0673b, EnumC0674c enumC0674c) {
        int i6 = o.f4623a[enumC0674c.ordinal()];
        if (i6 != 3) {
            if (i6 != 4) {
                if (i6 != 5) {
                    if (i6 == 6) {
                        c0673b.N();
                        return null;
                    }
                    throw new IllegalStateException("Unexpected token: " + enumC0674c);
                }
                return Boolean.valueOf(c0673b.H());
            }
            return this.f4626b.a(c0673b);
        }
        return c0673b.j();
    }
}
