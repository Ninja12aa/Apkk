package V;

import B.C0031t;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f4536a;

    /* renamed from: b, reason: collision with root package name */
    public final C0031t f4537b;

    public a(int i6, C0031t c0031t) {
        this.f4536a = i6;
        if (c0031t != null) {
            this.f4537b = c0031t;
            return;
        }
        throw new NullPointerException("Null cameraIdentifier");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f4536a == aVar.f4536a && this.f4537b.equals(aVar.f4537b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f4536a ^ 1000003) * 1000003) ^ this.f4537b.hashCode();
    }

    public final String toString() {
        return "Key{lifecycleOwnerHash=" + this.f4536a + ", cameraIdentifier=" + this.f4537b + "}";
    }
}
