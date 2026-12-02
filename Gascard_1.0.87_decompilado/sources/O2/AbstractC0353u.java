package O2;

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0353u {

    /* renamed from: H, reason: collision with root package name */
    public transient C0343t f3074H;

    /* renamed from: L, reason: collision with root package name */
    public transient C0294o f3075L;

    /* renamed from: M, reason: collision with root package name */
    public transient C0284n f3076M;

    public final Map a() {
        C0284n c0284n = this.f3076M;
        if (c0284n == null) {
            C0363v c0363v = (C0363v) this;
            C0284n c0284n2 = new C0284n(c0363v, c0363v.f3082Q);
            this.f3076M = c0284n2;
            return c0284n2;
        }
        return c0284n;
    }

    public final Set b() {
        C0294o c0294o = this.f3075L;
        if (c0294o == null) {
            C0363v c0363v = (C0363v) this;
            C0294o c0294o2 = new C0294o(c0363v, c0363v.f3082Q);
            this.f3075L = c0294o2;
            return c0294o2;
        }
        return c0294o;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC0353u)) {
            return false;
        }
        return a().equals(((AbstractC0353u) obj).a());
    }

    public final int hashCode() {
        return ((C0284n) a()).f3009M.hashCode();
    }

    public final String toString() {
        return ((C0284n) a()).f3009M.toString();
    }
}
