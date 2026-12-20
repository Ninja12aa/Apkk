package S;

/* JADX INFO: compiled from: AutoValue_ImmutableZoomState.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f6656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f6657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f6658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f6659d;

    public a(float f10, float f11, float f12, float f13) {
        this.f6656a = f10;
        this.f6657b = f11;
        this.f6658c = f12;
        this.f6659d = f13;
    }

    @Override // androidx.camera.core.C0
    public final float a() {
        return this.f6657b;
    }

    @Override // androidx.camera.core.C0
    public final float b() {
        return this.f6658c;
    }

    @Override // androidx.camera.core.C0
    public final float c() {
        return this.f6656a;
    }

    @Override // androidx.camera.core.C0
    public final float d() {
        return this.f6659d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (Float.floatToIntBits(this.f6656a) == Float.floatToIntBits(((a) fVar).f6656a)) {
            a aVar = (a) fVar;
            if (Float.floatToIntBits(this.f6657b) == Float.floatToIntBits(aVar.f6657b) && Float.floatToIntBits(this.f6658c) == Float.floatToIntBits(aVar.f6658c) && Float.floatToIntBits(this.f6659d) == Float.floatToIntBits(aVar.f6659d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((Float.floatToIntBits(this.f6656a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.f6657b)) * 1000003) ^ Float.floatToIntBits(this.f6658c)) * 1000003) ^ Float.floatToIntBits(this.f6659d);
    }

    public final String toString() {
        return "ImmutableZoomState{zoomRatio=" + this.f6656a + ", maxZoomRatio=" + this.f6657b + ", minZoomRatio=" + this.f6658c + ", linearZoom=" + this.f6659d + "}";
    }
}
