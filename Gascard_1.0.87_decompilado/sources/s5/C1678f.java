package s5;

import java.io.Serializable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: s5.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1678f implements Serializable {

    /* renamed from: H, reason: collision with root package name */
    public final Object f12839H;

    /* renamed from: L, reason: collision with root package name */
    public final Object f12840L;

    public C1678f(Object obj, Object obj2) {
        this.f12839H = obj;
        this.f12840L = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1678f)) {
            return false;
        }
        C1678f c1678f = (C1678f) obj;
        if (G5.i.a(this.f12839H, c1678f.f12839H) && G5.i.a(this.f12840L, c1678f.f12840L)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i6 = 0;
        Object obj = this.f12839H;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        int i7 = hashCode * 31;
        Object obj2 = this.f12840L;
        if (obj2 != null) {
            i6 = obj2.hashCode();
        }
        return i7 + i6;
    }

    public final String toString() {
        return "(" + this.f12839H + ", " + this.f12840L + ')';
    }
}
