package B;

import android.view.Surface;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0022l {

    /* renamed from: a, reason: collision with root package name */
    public final int f264a;

    /* renamed from: b, reason: collision with root package name */
    public final Surface f265b;

    public C0022l(int i6, Surface surface) {
        this.f264a = i6;
        if (surface != null) {
            this.f265b = surface;
            return;
        }
        throw new NullPointerException("Null surface");
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C0022l) {
                C0022l c0022l = (C0022l) obj;
                if (this.f264a == c0022l.f264a && this.f265b.equals(c0022l.f265b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((this.f264a ^ 1000003) * 1000003) ^ this.f265b.hashCode();
    }

    public final String toString() {
        return "Result{resultCode=" + this.f264a + ", surface=" + this.f265b + "}";
    }
}
