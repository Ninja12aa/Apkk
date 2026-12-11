package B;

import android.graphics.Rect;
import android.util.Size;

/* renamed from: B.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0023k {

    /* renamed from: a, reason: collision with root package name */
    public final Size f223a;

    /* renamed from: b, reason: collision with root package name */
    public final Rect f224b;

    /* renamed from: c, reason: collision with root package name */
    public final D.F f225c;

    /* renamed from: d, reason: collision with root package name */
    public final int f226d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f227e;

    public C0023k(Size size, Rect rect, D.F f6, int i5, boolean z2) {
        if (size == null) {
            throw new NullPointerException("Null inputSize");
        }
        this.f223a = size;
        if (rect == null) {
            throw new NullPointerException("Null inputCropRect");
        }
        this.f224b = rect;
        this.f225c = f6;
        this.f226d = i5;
        this.f227e = z2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0023k) {
            C0023k c0023k = (C0023k) obj;
            if (this.f223a.equals(c0023k.f223a) && this.f224b.equals(c0023k.f224b)) {
                D.F f6 = c0023k.f225c;
                D.F f7 = this.f225c;
                if (f7 != null ? f7.equals(f6) : f6 == null) {
                    if (this.f226d == c0023k.f226d && this.f227e == c0023k.f227e) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (((this.f223a.hashCode() ^ 1000003) * 1000003) ^ this.f224b.hashCode()) * 1000003;
        D.F f6 = this.f225c;
        return ((((hashCode ^ (f6 == null ? 0 : f6.hashCode())) * 1000003) ^ this.f226d) * 1000003) ^ (this.f227e ? 1231 : 1237);
    }

    public final String toString() {
        return "CameraInputInfo{inputSize=" + this.f223a + ", inputCropRect=" + this.f224b + ", cameraInternal=" + this.f225c + ", rotationDegrees=" + this.f226d + ", mirroring=" + this.f227e + "}";
    }
}
