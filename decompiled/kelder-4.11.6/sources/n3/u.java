package n3;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class u extends v implements Serializable {

    /* renamed from: S, reason: collision with root package name */
    public static final u f11379S = new u();
    private static final long serialVersionUID = 0;

    private Object readResolve() {
        return f11379S;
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
