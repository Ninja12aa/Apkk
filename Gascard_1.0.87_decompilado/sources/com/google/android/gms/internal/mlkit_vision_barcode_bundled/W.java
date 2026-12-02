package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class W {

    /* renamed from: a, reason: collision with root package name */
    public final Object f6784a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6785b;

    public W(J j, int i6) {
        this.f6784a = j;
        this.f6785b = i6;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof W)) {
            return false;
        }
        W w6 = (W) obj;
        if (this.f6784a != w6.f6784a || this.f6785b != w6.f6785b) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f6784a) * 65535) + this.f6785b;
    }
}
