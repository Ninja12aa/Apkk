package h4;

import G5.i;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: h4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1037a {

    /* renamed from: a, reason: collision with root package name */
    public final double f7677a;

    /* renamed from: b, reason: collision with root package name */
    public final double f7678b;

    public C1037a(double d6, double d7) {
        this.f7677a = d6;
        this.f7678b = d7;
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
        if (!C1037a.class.equals(cls)) {
            return false;
        }
        i.d("null cannot be cast to non-null type com.google.maps.android.geometry.Point", obj);
        C1037a c1037a = (C1037a) obj;
        if (this.f7677a == c1037a.f7677a && this.f7678b == c1037a.f7678b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Double.hashCode(this.f7678b) + (Double.hashCode(this.f7677a) * 31);
    }

    public final String toString() {
        return "Point(x=" + this.f7677a + ", y=" + this.f7678b + ")";
    }
}
