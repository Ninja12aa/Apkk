package w0;

import android.graphics.Point;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final int f12366a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12367b;

    /* renamed from: c, reason: collision with root package name */
    public final Point f12368c;

    public r(int i5, int i6, Point point) {
        int i7 = point.x;
        int i8 = point.y;
        this.f12366a = i5;
        this.f12367b = i6;
        this.f12368c = new Point(i7, i8);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (this.f12366a == rVar.f12366a && this.f12367b == rVar.f12367b && this.f12368c.equals(rVar.f12368c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f12368c.hashCode() + (((this.f12366a * 31) + this.f12367b) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RoundedCornerCompat{position=");
        int i5 = this.f12366a;
        sb.append(i5 != 0 ? i5 != 1 ? i5 != 2 ? i5 != 3 ? "Invalid" : "BottomLeft" : "BottomRight" : "TopRight" : "TopLeft");
        sb.append(", radius=");
        sb.append(this.f12367b);
        sb.append(", center=");
        sb.append(this.f12368c);
        sb.append('}');
        return sb.toString();
    }
}
