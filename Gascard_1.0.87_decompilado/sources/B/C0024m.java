package B;

import android.graphics.Matrix;
import android.graphics.Rect;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0024m {

    /* renamed from: a, reason: collision with root package name */
    public final Rect f266a;

    /* renamed from: b, reason: collision with root package name */
    public final int f267b;

    /* renamed from: c, reason: collision with root package name */
    public final int f268c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f269d;

    /* renamed from: e, reason: collision with root package name */
    public final Matrix f270e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f271f;

    public C0024m(Rect rect, int i6, int i7, boolean z3, Matrix matrix, boolean z4) {
        if (rect != null) {
            this.f266a = rect;
            this.f267b = i6;
            this.f268c = i7;
            this.f269d = z3;
            if (matrix != null) {
                this.f270e = matrix;
                this.f271f = z4;
                return;
            }
            throw new NullPointerException("Null getSensorToBufferTransform");
        }
        throw new NullPointerException("Null getCropRect");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0024m) {
            C0024m c0024m = (C0024m) obj;
            if (this.f266a.equals(c0024m.f266a) && this.f267b == c0024m.f267b && this.f268c == c0024m.f268c && this.f269d == c0024m.f269d && this.f270e.equals(c0024m.f270e) && this.f271f == c0024m.f271f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int hashCode = (((((this.f266a.hashCode() ^ 1000003) * 1000003) ^ this.f267b) * 1000003) ^ this.f268c) * 1000003;
        int i7 = 1237;
        if (this.f269d) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        int hashCode2 = (((hashCode ^ i6) * 1000003) ^ this.f270e.hashCode()) * 1000003;
        if (this.f271f) {
            i7 = 1231;
        }
        return hashCode2 ^ i7;
    }

    public final String toString() {
        return "TransformationInfo{getCropRect=" + this.f266a + ", getRotationDegrees=" + this.f267b + ", getTargetRotation=" + this.f268c + ", hasCameraTransform=" + this.f269d + ", getSensorToBufferTransform=" + this.f270e + ", isMirroring=" + this.f271f + "}";
    }
}
