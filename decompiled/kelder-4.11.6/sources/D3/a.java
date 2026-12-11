package D3;

import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final double f1210a;

    /* renamed from: b, reason: collision with root package name */
    public final double f1211b;

    public a(double d4, double d6) {
        this.f1210a = d4;
        this.f1211b = d6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!a.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        l.d(obj, "null cannot be cast to non-null type com.google.maps.android.geometry.Point");
        a aVar = (a) obj;
        return this.f1210a == aVar.f1210a && this.f1211b == aVar.f1211b;
    }

    public final int hashCode() {
        return Double.hashCode(this.f1211b) + (Double.hashCode(this.f1210a) * 31);
    }

    public final String toString() {
        return "Point(x=" + this.f1210a + ", y=" + this.f1211b + ")";
    }
}
