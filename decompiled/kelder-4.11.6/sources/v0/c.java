package v0;

import com.facebook.appevents.internal.ViewHierarchyConstants;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final float f12238a;

    /* renamed from: b, reason: collision with root package name */
    public final float f12239b;

    public c(float f6, float f7) {
        e.c(ViewHierarchyConstants.DIMENSION_WIDTH_KEY, f6);
        this.f12238a = f6;
        e.c(ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, f7);
        this.f12239b = f7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return cVar.f12238a == this.f12238a && cVar.f12239b == this.f12239b;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f12238a) ^ Float.floatToIntBits(this.f12239b);
    }

    public final String toString() {
        return this.f12238a + "x" + this.f12239b;
    }
}
