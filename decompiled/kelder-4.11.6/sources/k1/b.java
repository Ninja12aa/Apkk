package k1;

import B.AbstractC0020i;
import android.graphics.Rect;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f10457a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10458b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10459c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10460d;

    public b(Rect rect) {
        int i5 = rect.left;
        int i6 = rect.top;
        int i7 = rect.right;
        int i8 = rect.bottom;
        this.f10457a = i5;
        this.f10458b = i6;
        this.f10459c = i7;
        this.f10460d = i8;
        if (i5 > i7) {
            throw new IllegalArgumentException(android.support.v4.media.session.a.k(i5, i7, "Left must be less than or equal to right, left: ", ", right: ").toString());
        }
        if (i6 > i8) {
            throw new IllegalArgumentException(android.support.v4.media.session.a.k(i6, i8, "top must be less than or equal to bottom, top: ", ", bottom: ").toString());
        }
    }

    public final Rect a() {
        return new Rect(this.f10457a, this.f10458b, this.f10459c, this.f10460d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!b.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        l.d(obj, "null cannot be cast to non-null type androidx.window.core.Bounds");
        b bVar = (b) obj;
        return this.f10457a == bVar.f10457a && this.f10458b == bVar.f10458b && this.f10459c == bVar.f10459c && this.f10460d == bVar.f10460d;
    }

    public final int hashCode() {
        return (((((this.f10457a * 31) + this.f10458b) * 31) + this.f10459c) * 31) + this.f10460d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(b.class.getSimpleName());
        sb.append(" { [");
        sb.append(this.f10457a);
        sb.append(',');
        sb.append(this.f10458b);
        sb.append(',');
        sb.append(this.f10459c);
        sb.append(',');
        return AbstractC0020i.k(sb, this.f10460d, "] }");
    }
}
