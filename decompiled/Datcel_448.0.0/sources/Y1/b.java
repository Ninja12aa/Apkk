package Y1;

import B2.v;
import android.graphics.Rect;
import kotlin.jvm.internal.k;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f7816a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7817b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7818c;

    /* renamed from: d, reason: collision with root package name */
    public final int f7819d;

    public b(Rect rect) {
        int i9 = rect.left;
        int i10 = rect.top;
        int i11 = rect.right;
        int i12 = rect.bottom;
        this.f7816a = i9;
        this.f7817b = i10;
        this.f7818c = i11;
        this.f7819d = i12;
        if (i9 > i11) {
            throw new IllegalArgumentException(U4.e.f("Left must be less than or equal to right, left: ", i9, i11, ", right: ").toString());
        }
        if (i10 > i12) {
            throw new IllegalArgumentException(U4.e.f("top must be less than or equal to bottom, top: ", i10, i12, ", bottom: ").toString());
        }
    }

    public final Rect a() {
        return new Rect(this.f7816a, this.f7817b, this.f7818c, this.f7819d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!b.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        k.d(obj, "null cannot be cast to non-null type androidx.window.core.Bounds");
        b bVar = (b) obj;
        return this.f7816a == bVar.f7816a && this.f7817b == bVar.f7817b && this.f7818c == bVar.f7818c && this.f7819d == bVar.f7819d;
    }

    public final int hashCode() {
        return (((((this.f7816a * 31) + this.f7817b) * 31) + this.f7818c) * 31) + this.f7819d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(b.class.getSimpleName());
        sb.append(" { [");
        sb.append(this.f7816a);
        sb.append(',');
        sb.append(this.f7817b);
        sb.append(',');
        sb.append(this.f7818c);
        sb.append(',');
        return v.m(sb, this.f7819d, "] }");
    }
}
