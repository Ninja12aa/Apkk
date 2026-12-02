package T;

import android.graphics.Rect;
import android.util.Size;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Rect f4150a;

    /* renamed from: b, reason: collision with root package name */
    public final Size f4151b;

    /* renamed from: c, reason: collision with root package name */
    public final Size f4152c;

    public a(Rect rect, Size size, Size size2) {
        G5.i.f("childSizeToScale", size);
        G5.i.f("originalSelectedChildSize", size2);
        this.f4150a = rect;
        this.f4151b = size;
        this.f4152c = size2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (G5.i.a(this.f4150a, aVar.f4150a) && G5.i.a(this.f4151b, aVar.f4151b) && G5.i.a(this.f4152c, aVar.f4152c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f4152c.hashCode() + ((this.f4151b.hashCode() + (this.f4150a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PreferredChildSize(cropRectBeforeScaling=" + this.f4150a + ", childSizeToScale=" + this.f4151b + ", originalSelectedChildSize=" + this.f4152c + ')';
    }
}
