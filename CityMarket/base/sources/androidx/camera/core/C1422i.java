package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.impl.CameraInternal;

/* JADX INFO: renamed from: androidx.camera.core.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SurfaceOutput_CameraInputInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1422i extends w0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Size f13626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f13627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CameraInternal f13628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f13629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f13630e;

    public C1422i(Size size, Rect rect, CameraInternal cameraInternal, int i10, boolean z10) {
        if (size == null) {
            throw new NullPointerException("Null inputSize");
        }
        this.f13626a = size;
        if (rect == null) {
            throw new NullPointerException("Null inputCropRect");
        }
        this.f13627b = rect;
        this.f13628c = cameraInternal;
        this.f13629d = i10;
        this.f13630e = z10;
    }

    @Override // androidx.camera.core.w0.a
    public final CameraInternal a() {
        return this.f13628c;
    }

    @Override // androidx.camera.core.w0.a
    public final Rect b() {
        return this.f13627b;
    }

    @Override // androidx.camera.core.w0.a
    public final Size c() {
        return this.f13626a;
    }

    @Override // androidx.camera.core.w0.a
    public final boolean d() {
        return this.f13630e;
    }

    @Override // androidx.camera.core.w0.a
    public final int e() {
        return this.f13629d;
    }

    public final boolean equals(Object obj) {
        CameraInternal cameraInternal;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof w0.a)) {
            return false;
        }
        w0.a aVar = (w0.a) obj;
        return this.f13626a.equals(aVar.c()) && this.f13627b.equals(aVar.b()) && ((cameraInternal = this.f13628c) != null ? cameraInternal.equals(aVar.a()) : aVar.a() == null) && this.f13629d == aVar.e() && this.f13630e == aVar.d();
    }

    public final int hashCode() {
        int iHashCode = (((this.f13626a.hashCode() ^ 1000003) * 1000003) ^ this.f13627b.hashCode()) * 1000003;
        CameraInternal cameraInternal = this.f13628c;
        return ((((iHashCode ^ (cameraInternal == null ? 0 : cameraInternal.hashCode())) * 1000003) ^ this.f13629d) * 1000003) ^ (this.f13630e ? 1231 : 1237);
    }

    public final String toString() {
        return "CameraInputInfo{inputSize=" + this.f13626a + ", inputCropRect=" + this.f13627b + ", cameraInternal=" + this.f13628c + ", rotationDegrees=" + this.f13629d + ", mirroring=" + this.f13630e + "}";
    }
}
