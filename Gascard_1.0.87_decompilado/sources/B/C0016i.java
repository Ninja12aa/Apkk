package B;

import android.graphics.Rect;
import android.util.Size;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0016i {

    /* renamed from: a, reason: collision with root package name */
    public final Size f255a;

    /* renamed from: b, reason: collision with root package name */
    public final Rect f256b;

    /* renamed from: c, reason: collision with root package name */
    public final int f257c;

    public C0016i(Size size, Rect rect, int i6) {
        this.f255a = size;
        this.f256b = rect;
        this.f257c = i6;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0016i) {
            C0016i c0016i = (C0016i) obj;
            if (this.f255a.equals(c0016i.f255a) && this.f256b.equals(c0016i.f256b) && this.f257c == c0016i.f257c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f255a.hashCode() ^ 1000003) * 1000003) ^ this.f256b.hashCode()) * 1000003) ^ this.f257c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ResolutionInfoInternal{resolution=");
        sb.append(this.f255a);
        sb.append(", cropRect=");
        sb.append(this.f256b);
        sb.append(", rotationDegrees=");
        return AbstractC0025m0.n(sb, this.f257c, "}");
    }
}
