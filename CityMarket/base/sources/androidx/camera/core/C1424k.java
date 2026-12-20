package androidx.camera.core;

import android.view.Surface;

/* JADX INFO: renamed from: androidx.camera.core.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SurfaceRequest_Result.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1424k extends y0.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Surface f13870b;

    public C1424k(int i10, Surface surface) {
        this.f13869a = i10;
        if (surface == null) {
            throw new NullPointerException("Null surface");
        }
        this.f13870b = surface;
    }

    @Override // androidx.camera.core.y0.f
    public final int a() {
        return this.f13869a;
    }

    @Override // androidx.camera.core.y0.f
    public final Surface b() {
        return this.f13870b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y0.f)) {
            return false;
        }
        y0.f fVar = (y0.f) obj;
        return this.f13869a == fVar.a() && this.f13870b.equals(fVar.b());
    }

    public final int hashCode() {
        return ((this.f13869a ^ 1000003) * 1000003) ^ this.f13870b.hashCode();
    }

    public final String toString() {
        return "Result{resultCode=" + this.f13869a + ", surface=" + this.f13870b + "}";
    }
}
