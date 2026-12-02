package O2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class J8 {

    /* renamed from: a, reason: collision with root package name */
    public final float f2449a;

    /* renamed from: b, reason: collision with root package name */
    public final float f2450b;

    /* renamed from: c, reason: collision with root package name */
    public final float f2451c;

    /* renamed from: d, reason: collision with root package name */
    public final float f2452d;

    public J8(float f2, float f6, float f7, float f8) {
        this.f2449a = f2;
        this.f2450b = f6;
        this.f2451c = f7;
        this.f2452d = f8;
    }

    public final float a() {
        if (b()) {
            return (this.f2452d - this.f2450b) * (this.f2451c - this.f2449a);
        }
        return 0.0f;
    }

    public final boolean b() {
        float f2 = this.f2449a;
        if (f2 >= 0.0f) {
            float f6 = this.f2451c;
            if (f2 < f6 && f6 <= 1.0f) {
                float f7 = this.f2450b;
                if (f7 >= 0.0f) {
                    float f8 = this.f2452d;
                    if (f7 < f8 && f8 <= 1.0f) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof J8) {
            J8 j8 = (J8) obj;
            if (Float.floatToIntBits(this.f2449a) == Float.floatToIntBits(j8.f2449a) && Float.floatToIntBits(this.f2450b) == Float.floatToIntBits(j8.f2450b) && Float.floatToIntBits(this.f2451c) == Float.floatToIntBits(j8.f2451c) && Float.floatToIntBits(this.f2452d) == Float.floatToIntBits(j8.f2452d) && Float.floatToIntBits(0.0f) == Float.floatToIntBits(0.0f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((Float.floatToIntBits(this.f2449a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.f2450b)) * 1000003) ^ Float.floatToIntBits(this.f2451c)) * 1000003) ^ Float.floatToIntBits(this.f2452d)) * 1000003) ^ Float.floatToIntBits(0.0f);
    }

    public final String toString() {
        return "PredictedArea{xMin=" + this.f2449a + ", yMin=" + this.f2450b + ", xMax=" + this.f2451c + ", yMax=" + this.f2452d + ", confidenceScore=0.0}";
    }
}
