package b2;

import U.q0;

/* renamed from: b2.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0433l {

    /* renamed from: a, reason: collision with root package name */
    public final Y1.b f9389a;

    /* renamed from: b, reason: collision with root package name */
    public final q0 f9390b;

    public C0433l(Y1.b bVar, q0 _windowInsetsCompat) {
        kotlin.jvm.internal.k.f(_windowInsetsCompat, "_windowInsetsCompat");
        this.f9389a = bVar;
        this.f9390b = _windowInsetsCompat;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C0433l.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type androidx.window.layout.WindowMetrics");
        C0433l c0433l = (C0433l) obj;
        return kotlin.jvm.internal.k.a(this.f9389a, c0433l.f9389a) && kotlin.jvm.internal.k.a(this.f9390b, c0433l.f9390b);
    }

    public final int hashCode() {
        return this.f9390b.hashCode() + (this.f9389a.hashCode() * 31);
    }

    public final String toString() {
        return "WindowMetrics( bounds=" + this.f9389a + ", windowInsetsCompat=" + this.f9390b + ')';
    }
}
