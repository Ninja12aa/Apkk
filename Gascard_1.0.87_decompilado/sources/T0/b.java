package T0;

import B.AbstractC0025m0;
import android.graphics.Rect;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f4204a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4205b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4206c;

    /* renamed from: d, reason: collision with root package name */
    public final int f4207d;

    public b(Rect rect) {
        int i6 = rect.left;
        int i7 = rect.top;
        int i8 = rect.right;
        int i9 = rect.bottom;
        this.f4204a = i6;
        this.f4205b = i7;
        this.f4206c = i8;
        this.f4207d = i9;
        if (i6 <= i8) {
            if (i7 <= i9) {
                return;
            } else {
                throw new IllegalArgumentException(AbstractC0025m0.h(i7, i9, "top must be less than or equal to bottom, top: ", ", bottom: ").toString());
            }
        }
        throw new IllegalArgumentException(AbstractC0025m0.h(i6, i8, "Left must be less than or equal to right, left: ", ", right: ").toString());
    }

    public final Rect a() {
        return new Rect(this.f4204a, this.f4205b, this.f4206c, this.f4207d);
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
        if (!b.class.equals(cls)) {
            return false;
        }
        G5.i.d("null cannot be cast to non-null type androidx.window.core.Bounds", obj);
        b bVar = (b) obj;
        if (this.f4204a == bVar.f4204a && this.f4205b == bVar.f4205b && this.f4206c == bVar.f4206c && this.f4207d == bVar.f4207d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.f4204a * 31) + this.f4205b) * 31) + this.f4206c) * 31) + this.f4207d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(b.class.getSimpleName());
        sb.append(" { [");
        sb.append(this.f4204a);
        sb.append(',');
        sb.append(this.f4205b);
        sb.append(',');
        sb.append(this.f4206c);
        sb.append(',');
        return AbstractC0025m0.n(sb, this.f4207d, "] }");
    }
}
