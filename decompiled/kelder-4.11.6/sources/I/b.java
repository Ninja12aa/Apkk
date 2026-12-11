package I;

import B.I0;

/* loaded from: classes.dex */
public final class b implements I0 {

    /* renamed from: a, reason: collision with root package name */
    public final float f2060a;

    /* renamed from: b, reason: collision with root package name */
    public final float f2061b;

    /* renamed from: c, reason: collision with root package name */
    public final float f2062c;

    /* renamed from: d, reason: collision with root package name */
    public final float f2063d;

    public b(float f6, float f7, float f8, float f9) {
        this.f2060a = f6;
        this.f2061b = f7;
        this.f2062c = f8;
        this.f2063d = f9;
    }

    public static b e(I0 i02) {
        return new b(i02.b(), i02.a(), i02.d(), i02.c());
    }

    @Override // B.I0
    public final float a() {
        return this.f2061b;
    }

    @Override // B.I0
    public final float b() {
        return this.f2060a;
    }

    @Override // B.I0
    public final float c() {
        return this.f2063d;
    }

    @Override // B.I0
    public final float d() {
        return this.f2062c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (Float.floatToIntBits(this.f2060a) == Float.floatToIntBits(bVar.f2060a) && Float.floatToIntBits(this.f2061b) == Float.floatToIntBits(bVar.f2061b) && Float.floatToIntBits(this.f2062c) == Float.floatToIntBits(bVar.f2062c) && Float.floatToIntBits(this.f2063d) == Float.floatToIntBits(bVar.f2063d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((Float.floatToIntBits(this.f2060a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.f2061b)) * 1000003) ^ Float.floatToIntBits(this.f2062c)) * 1000003) ^ Float.floatToIntBits(this.f2063d);
    }

    public final String toString() {
        return "ImmutableZoomState{zoomRatio=" + this.f2060a + ", maxZoomRatio=" + this.f2061b + ", minZoomRatio=" + this.f2062c + ", linearZoom=" + this.f2063d + "}";
    }
}
