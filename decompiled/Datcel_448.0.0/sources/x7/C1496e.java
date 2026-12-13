package x7;

import java.io.Serializable;

/* renamed from: x7.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1496e implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final Object f17658a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f17659b;

    public C1496e(Object obj, Object obj2) {
        this.f17658a = obj;
        this.f17659b = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1496e)) {
            return false;
        }
        C1496e c1496e = (C1496e) obj;
        return kotlin.jvm.internal.k.a(this.f17658a, c1496e.f17658a) && kotlin.jvm.internal.k.a(this.f17659b, c1496e.f17659b);
    }

    public final int hashCode() {
        Object obj = this.f17658a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f17659b;
        return hashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f17658a + ", " + this.f17659b + ')';
    }
}
