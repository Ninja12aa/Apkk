package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;

/* JADX INFO: renamed from: androidx.camera.core.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SurfaceRequest_TransformationInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1425l extends y0.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f13872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13874c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f13875d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Matrix f13876e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f13877f;

    public C1425l(Rect rect, int i10, int i11, boolean z10, Matrix matrix, boolean z11) {
        if (rect == null) {
            throw new NullPointerException("Null getCropRect");
        }
        this.f13872a = rect;
        this.f13873b = i10;
        this.f13874c = i11;
        this.f13875d = z10;
        if (matrix == null) {
            throw new NullPointerException("Null getSensorToBufferTransform");
        }
        this.f13876e = matrix;
        this.f13877f = z11;
    }

    @Override // androidx.camera.core.y0.g
    public final Rect a() {
        return this.f13872a;
    }

    @Override // androidx.camera.core.y0.g
    public final int b() {
        return this.f13873b;
    }

    @Override // androidx.camera.core.y0.g
    public final Matrix c() {
        return this.f13876e;
    }

    @Override // androidx.camera.core.y0.g
    public final int d() {
        return this.f13874c;
    }

    @Override // androidx.camera.core.y0.g
    public final boolean e() {
        return this.f13875d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y0.g)) {
            return false;
        }
        y0.g gVar = (y0.g) obj;
        return this.f13872a.equals(gVar.a()) && this.f13873b == gVar.b() && this.f13874c == gVar.d() && this.f13875d == gVar.e() && this.f13876e.equals(gVar.c()) && this.f13877f == gVar.f();
    }

    @Override // androidx.camera.core.y0.g
    public final boolean f() {
        return this.f13877f;
    }

    public final int hashCode() {
        return ((((((((((this.f13872a.hashCode() ^ 1000003) * 1000003) ^ this.f13873b) * 1000003) ^ this.f13874c) * 1000003) ^ (this.f13875d ? 1231 : 1237)) * 1000003) ^ this.f13876e.hashCode()) * 1000003) ^ (this.f13877f ? 1231 : 1237);
    }

    public final String toString() {
        return "TransformationInfo{getCropRect=" + this.f13872a + ", getRotationDegrees=" + this.f13873b + ", getTargetRotation=" + this.f13874c + ", hasCameraTransform=" + this.f13875d + ", getSensorToBufferTransform=" + this.f13876e + ", isMirroring=" + this.f13877f + "}";
    }
}
