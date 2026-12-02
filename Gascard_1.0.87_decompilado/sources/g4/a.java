package g4;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f7614a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7615b;

    /* renamed from: c, reason: collision with root package name */
    public final float f7616c;

    public a(int i6, int i7, float f2) {
        this.f7614a = i6;
        this.f7615b = i7;
        this.f7616c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f7614a == aVar.f7614a && this.f7615b == aVar.f7615b && Float.compare(this.f7616c, aVar.f7616c) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f7616c) + ((Integer.hashCode(this.f7615b) + (Integer.hashCode(this.f7614a) * 31)) * 31);
    }

    public final String toString() {
        return "ColorInterval(color1=" + this.f7614a + ", color2=" + this.f7615b + ", duration=" + this.f7616c + ")";
    }
}
