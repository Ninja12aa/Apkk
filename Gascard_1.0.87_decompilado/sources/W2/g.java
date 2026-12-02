package W2;

import B.AbstractC0025m0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g extends C0645d {

    /* renamed from: Q, reason: collision with root package name */
    public final C0643b f4844Q;

    /* renamed from: X, reason: collision with root package name */
    public final float f4845X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(C0643b c0643b, float f2) {
        super(3, c0643b, Float.valueOf(f2));
        v2.v.h("bitmapDescriptor must not be null", c0643b);
        if (f2 > 0.0f) {
            this.f4844Q = c0643b;
            this.f4845X = f2;
            return;
        }
        throw new IllegalArgumentException("refWidth must be positive");
    }

    @Override // W2.C0645d
    public final String toString() {
        StringBuilder q6 = AbstractC0025m0.q("[CustomCap: bitmapDescriptor=", String.valueOf(this.f4844Q), " refWidth=");
        q6.append(this.f4845X);
        q6.append("]");
        return q6.toString();
    }
}
