package B;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0010f {

    /* renamed from: a, reason: collision with root package name */
    public final EnumC0033v f240a;

    /* renamed from: b, reason: collision with root package name */
    public final C0012g f241b;

    public C0010f(EnumC0033v enumC0033v, C0012g c0012g) {
        if (enumC0033v != null) {
            this.f240a = enumC0033v;
            this.f241b = c0012g;
            return;
        }
        throw new NullPointerException("Null type");
    }

    public final boolean equals(Object obj) {
        C0012g c0012g;
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0010f) {
            C0010f c0010f = (C0010f) obj;
            C0012g c0012g2 = c0010f.f241b;
            if (this.f240a.equals(c0010f.f240a) && ((c0012g = this.f241b) != null ? c0012g.equals(c0012g2) : c0012g2 == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = (this.f240a.hashCode() ^ 1000003) * 1000003;
        C0012g c0012g = this.f241b;
        if (c0012g == null) {
            hashCode = 0;
        } else {
            hashCode = c0012g.hashCode();
        }
        return hashCode2 ^ hashCode;
    }

    public final String toString() {
        return "CameraState{type=" + this.f240a + ", error=" + this.f241b + "}";
    }
}
