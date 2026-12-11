package B;

import android.view.Surface;

/* renamed from: B.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0025m {

    /* renamed from: a, reason: collision with root package name */
    public final int f230a;

    /* renamed from: b, reason: collision with root package name */
    public final Surface f231b;

    public C0025m(int i5, Surface surface) {
        this.f230a = i5;
        if (surface == null) {
            throw new NullPointerException("Null surface");
        }
        this.f231b = surface;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0025m)) {
            return false;
        }
        C0025m c0025m = (C0025m) obj;
        return this.f230a == c0025m.f230a && this.f231b.equals(c0025m.f231b);
    }

    public final int hashCode() {
        return this.f231b.hashCode() ^ ((this.f230a ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "Result{resultCode=" + this.f230a + ", surface=" + this.f231b + "}";
    }
}
