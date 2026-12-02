package com.google.android.gms.maps.model;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class CustomCap extends Cap {

    /* renamed from: h, reason: collision with root package name */
    public final p2.a f7903h;

    /* renamed from: i, reason: collision with root package name */
    public final float f7904i;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public CustomCap(p2.a aVar, float f6) {
        super(r0, f6);
        p2.a aVar2 = (p2.a) t1.e.n(aVar, "bitmapDescriptor must not be null");
        if (f6 > 0.0f) {
            this.f7903h = aVar;
            this.f7904i = f6;
            return;
        }
        throw new IllegalArgumentException("refWidth must be positive");
    }

    @Override // com.google.android.gms.maps.model.Cap
    public String toString() {
        return "[CustomCap: bitmapDescriptor=" + String.valueOf(this.f7903h) + " refWidth=" + this.f7904i + "]";
    }
}
