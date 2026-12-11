package n1;

import w0.g0;

/* renamed from: n1.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1639k {

    /* renamed from: a, reason: collision with root package name */
    public final k1.b f11305a;

    /* renamed from: b, reason: collision with root package name */
    public final g0 f11306b;

    public C1639k(k1.b bVar, g0 _windowInsetsCompat) {
        kotlin.jvm.internal.l.f(_windowInsetsCompat, "_windowInsetsCompat");
        this.f11305a = bVar;
        this.f11306b = _windowInsetsCompat;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C1639k.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type androidx.window.layout.WindowMetrics");
        C1639k c1639k = (C1639k) obj;
        return kotlin.jvm.internal.l.a(this.f11305a, c1639k.f11305a) && kotlin.jvm.internal.l.a(this.f11306b, c1639k.f11306b);
    }

    public final int hashCode() {
        return this.f11306b.hashCode() + (this.f11305a.hashCode() * 31);
    }

    public final String toString() {
        return "WindowMetrics( bounds=" + this.f11305a + ", windowInsetsCompat=" + this.f11306b + ')';
    }
}
