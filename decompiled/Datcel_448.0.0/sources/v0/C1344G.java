package v0;

import java.util.Locale;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* renamed from: v0.G, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1344G {

    /* renamed from: d, reason: collision with root package name */
    public static final C1344G f16763d = new C1344G(1.0f);

    /* renamed from: a, reason: collision with root package name */
    public final float f16764a;

    /* renamed from: b, reason: collision with root package name */
    public final float f16765b;

    /* renamed from: c, reason: collision with root package name */
    public final int f16766c;

    static {
        AbstractC1527v.F(0);
        AbstractC1527v.F(1);
    }

    public C1344G(float f9) {
        this(f9, 1.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1344G.class == obj.getClass()) {
            C1344G c1344g = (C1344G) obj;
            if (this.f16764a == c1344g.f16764a && this.f16765b == c1344g.f16765b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f16765b) + ((Float.floatToRawIntBits(this.f16764a) + 527) * 31);
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.f16764a), Float.valueOf(this.f16765b)};
        String str = AbstractC1527v.f17731a;
        return String.format(Locale.US, "PlaybackParameters(speed=%.2f, pitch=%.2f)", objArr);
    }

    public C1344G(float f9, float f10) {
        AbstractC1506a.c(f9 > 0.0f);
        AbstractC1506a.c(f10 > 0.0f);
        this.f16764a = f9;
        this.f16765b = f10;
        this.f16766c = Math.round(f9 * 1000.0f);
    }
}
