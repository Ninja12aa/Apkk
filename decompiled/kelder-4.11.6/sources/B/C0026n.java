package B;

import android.graphics.Matrix;
import android.graphics.Rect;

/* renamed from: B.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0026n {

    /* renamed from: a, reason: collision with root package name */
    public final Rect f234a;

    /* renamed from: b, reason: collision with root package name */
    public final int f235b;

    /* renamed from: c, reason: collision with root package name */
    public final int f236c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f237d;

    /* renamed from: e, reason: collision with root package name */
    public final Matrix f238e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f239f;

    public C0026n(Rect rect, int i5, int i6, boolean z2, Matrix matrix, boolean z6) {
        if (rect == null) {
            throw new NullPointerException("Null getCropRect");
        }
        this.f234a = rect;
        this.f235b = i5;
        this.f236c = i6;
        this.f237d = z2;
        if (matrix == null) {
            throw new NullPointerException("Null getSensorToBufferTransform");
        }
        this.f238e = matrix;
        this.f239f = z6;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0026n) {
            C0026n c0026n = (C0026n) obj;
            if (this.f234a.equals(c0026n.f234a) && this.f235b == c0026n.f235b && this.f236c == c0026n.f236c && this.f237d == c0026n.f237d && this.f238e.equals(c0026n.f238e) && this.f239f == c0026n.f239f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((this.f234a.hashCode() ^ 1000003) * 1000003) ^ this.f235b) * 1000003) ^ this.f236c) * 1000003) ^ (this.f237d ? 1231 : 1237)) * 1000003) ^ this.f238e.hashCode()) * 1000003) ^ (this.f239f ? 1231 : 1237);
    }

    public final String toString() {
        return "TransformationInfo{getCropRect=" + this.f234a + ", getRotationDegrees=" + this.f235b + ", getTargetRotation=" + this.f236c + ", hasCameraTransform=" + this.f237d + ", getSensorToBufferTransform=" + this.f238e + ", isMirroring=" + this.f239f + "}";
    }
}
