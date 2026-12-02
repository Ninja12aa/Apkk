package g4;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final int f7622a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7623b;

    public c(int i6, int i7) {
        this.f7622a = i6;
        this.f7623b = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f7622a == cVar.f7622a && this.f7623b == cVar.f7623b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f7623b) + (Integer.hashCode(this.f7622a) * 31);
    }

    public final String toString() {
        return "Vector(x=" + this.f7622a + ", y=" + this.f7623b + ")";
    }
}
