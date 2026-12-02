package W0;

import n0.T;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final T0.b f4810a;

    /* renamed from: b, reason: collision with root package name */
    public final T f4811b;

    public k(T0.b bVar, T t6) {
        G5.i.f("_windowInsetsCompat", t6);
        this.f4810a = bVar;
        this.f4811b = t6;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!k.class.equals(cls)) {
            return false;
        }
        G5.i.d("null cannot be cast to non-null type androidx.window.layout.WindowMetrics", obj);
        k kVar = (k) obj;
        if (G5.i.a(this.f4810a, kVar.f4810a) && G5.i.a(this.f4811b, kVar.f4811b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f4811b.hashCode() + (this.f4810a.hashCode() * 31);
    }

    public final String toString() {
        return "WindowMetrics( bounds=" + this.f4810a + ", windowInsetsCompat=" + this.f4811b + ')';
    }
}
