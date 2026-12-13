package p1;

import v0.InterfaceC1339B;

/* renamed from: p1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1058d implements InterfaceC1339B {

    /* renamed from: a, reason: collision with root package name */
    public final float f14906a;

    /* renamed from: b, reason: collision with root package name */
    public final int f14907b;

    public C1058d(float f9, int i9) {
        this.f14906a = f9;
        this.f14907b = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1058d.class == obj.getClass()) {
            C1058d c1058d = (C1058d) obj;
            if (this.f14906a == c1058d.f14906a && this.f14907b == c1058d.f14907b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.f14906a).hashCode() + 527) * 31) + this.f14907b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.f14906a + ", svcTemporalLayerCount=" + this.f14907b;
    }
}
