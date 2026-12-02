package B;

import android.graphics.Rect;
import android.util.Size;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0018j {

    /* renamed from: a, reason: collision with root package name */
    public final Size f258a;

    /* renamed from: b, reason: collision with root package name */
    public final Rect f259b;

    /* renamed from: c, reason: collision with root package name */
    public final H.E f260c;

    /* renamed from: d, reason: collision with root package name */
    public final int f261d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f262e;

    public C0018j(Size size, Rect rect, H.E e5, int i6, boolean z3) {
        if (size != null) {
            this.f258a = size;
            if (rect != null) {
                this.f259b = rect;
                this.f260c = e5;
                this.f261d = i6;
                this.f262e = z3;
                return;
            }
            throw new NullPointerException("Null inputCropRect");
        }
        throw new NullPointerException("Null inputSize");
    }

    public final boolean equals(Object obj) {
        H.E e5;
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0018j) {
            C0018j c0018j = (C0018j) obj;
            H.E e6 = c0018j.f260c;
            if (this.f258a.equals(c0018j.f258a) && this.f259b.equals(c0018j.f259b) && ((e5 = this.f260c) != null ? e5.equals(e6) : e6 == null) && this.f261d == c0018j.f261d && this.f262e == c0018j.f262e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i6;
        int hashCode2 = (((this.f258a.hashCode() ^ 1000003) * 1000003) ^ this.f259b.hashCode()) * 1000003;
        H.E e5 = this.f260c;
        if (e5 == null) {
            hashCode = 0;
        } else {
            hashCode = e5.hashCode();
        }
        int i7 = (((hashCode2 ^ hashCode) * 1000003) ^ this.f261d) * 1000003;
        if (this.f262e) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        return i7 ^ i6;
    }

    public final String toString() {
        return "CameraInputInfo{inputSize=" + this.f258a + ", inputCropRect=" + this.f259b + ", cameraInternal=" + this.f260c + ", rotationDegrees=" + this.f261d + ", mirroring=" + this.f262e + "}";
    }
}
