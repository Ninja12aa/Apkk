package e3;

/* renamed from: e3.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1313h extends C1310e {

    /* renamed from: V, reason: collision with root package name */
    public final C1308c f8655V;

    /* renamed from: W, reason: collision with root package name */
    public final float f8656W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1313h(C1308c c1308c, float f6) {
        super(3, c1308c, Float.valueOf(f6));
        F2.C.i(c1308c, "bitmapDescriptor must not be null");
        if (f6 <= 0.0f) {
            throw new IllegalArgumentException("refWidth must be positive");
        }
        this.f8655V = c1308c;
        this.f8656W = f6;
    }

    @Override // e3.C1310e
    public final String toString() {
        return "[CustomCap: bitmapDescriptor=" + String.valueOf(this.f8655V) + " refWidth=" + this.f8656W + "]";
    }
}
