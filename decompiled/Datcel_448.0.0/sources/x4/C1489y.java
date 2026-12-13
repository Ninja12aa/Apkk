package x4;

import java.io.Serializable;

/* renamed from: x4.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1489y extends h0 implements Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: a, reason: collision with root package name */
    public final F0.a f17623a;

    public C1489y(F0.a aVar) {
        this.f17623a = aVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f17623a.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1489y) {
            return this.f17623a.equals(((C1489y) obj).f17623a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f17623a.hashCode();
    }

    public final String toString() {
        return this.f17623a.toString();
    }
}
