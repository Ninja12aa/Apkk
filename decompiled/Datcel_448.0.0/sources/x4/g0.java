package x4;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class g0 extends h0 implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public static final g0 f17550a = new g0();
    private static final long serialVersionUID = 0;

    private Object readResolve() {
        return f17550a;
    }

    @Override // x4.h0
    public final h0 a() {
        return p0.f17589a;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Comparable comparable = (Comparable) obj;
        Comparable comparable2 = (Comparable) obj2;
        comparable.getClass();
        comparable2.getClass();
        return comparable.compareTo(comparable2);
    }

    public final String toString() {
        return "Ordering.natural()";
    }
}
