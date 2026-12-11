package B;

import android.graphics.Rect;
import android.util.Size;

/* renamed from: B.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0022j {

    /* renamed from: a, reason: collision with root package name */
    public final Size f220a;

    /* renamed from: b, reason: collision with root package name */
    public final Rect f221b;

    /* renamed from: c, reason: collision with root package name */
    public final int f222c;

    public C0022j(Size size, Rect rect, int i5) {
        this.f220a = size;
        this.f221b = rect;
        this.f222c = i5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0022j) {
            C0022j c0022j = (C0022j) obj;
            if (this.f220a.equals(c0022j.f220a) && this.f221b.equals(c0022j.f221b) && this.f222c == c0022j.f222c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f220a.hashCode() ^ 1000003) * 1000003) ^ this.f221b.hashCode()) * 1000003) ^ this.f222c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ResolutionInfoInternal{resolution=");
        sb.append(this.f220a);
        sb.append(", cropRect=");
        sb.append(this.f221b);
        sb.append(", rotationDegrees=");
        return AbstractC0020i.k(sb, this.f222c, "}");
    }
}
