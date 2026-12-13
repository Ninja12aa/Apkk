package x4;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class q0 extends h0 implements Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: a, reason: collision with root package name */
    public final h0 f17593a;

    public q0(h0 h0Var) {
        this.f17593a = h0Var;
    }

    @Override // x4.h0
    public final h0 a() {
        return this.f17593a;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f17593a.compare(obj2, obj);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q0) {
            return this.f17593a.equals(((q0) obj).f17593a);
        }
        return false;
    }

    public final int hashCode() {
        return -this.f17593a.hashCode();
    }

    public final String toString() {
        return this.f17593a + ".reverse()";
    }
}
