package L;

import B.M0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a implements M0 {

    /* renamed from: a, reason: collision with root package name */
    public final float f1694a;

    /* renamed from: b, reason: collision with root package name */
    public final float f1695b;

    /* renamed from: c, reason: collision with root package name */
    public final float f1696c;

    /* renamed from: d, reason: collision with root package name */
    public final float f1697d;

    public a(float f2, float f6, float f7, float f8) {
        this.f1694a = f2;
        this.f1695b = f6;
        this.f1696c = f7;
        this.f1697d = f8;
    }

    public static a e(M0 m02) {
        return new a(m02.b(), m02.a(), m02.d(), m02.c());
    }

    @Override // B.M0
    public final float a() {
        return this.f1695b;
    }

    @Override // B.M0
    public final float b() {
        return this.f1694a;
    }

    @Override // B.M0
    public final float c() {
        return this.f1697d;
    }

    @Override // B.M0
    public final float d() {
        return this.f1696c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (Float.floatToIntBits(this.f1694a) == Float.floatToIntBits(aVar.f1694a) && Float.floatToIntBits(this.f1695b) == Float.floatToIntBits(aVar.f1695b) && Float.floatToIntBits(this.f1696c) == Float.floatToIntBits(aVar.f1696c) && Float.floatToIntBits(this.f1697d) == Float.floatToIntBits(aVar.f1697d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((Float.floatToIntBits(this.f1694a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.f1695b)) * 1000003) ^ Float.floatToIntBits(this.f1696c)) * 1000003) ^ Float.floatToIntBits(this.f1697d);
    }

    public final String toString() {
        return "ImmutableZoomState{zoomRatio=" + this.f1694a + ", maxZoomRatio=" + this.f1695b + ", minZoomRatio=" + this.f1696c + ", linearZoom=" + this.f1697d + "}";
    }
}
