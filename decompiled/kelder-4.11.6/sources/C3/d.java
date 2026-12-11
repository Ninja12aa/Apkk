package C3;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f874a;

    /* renamed from: b, reason: collision with root package name */
    public final int f875b;

    public d(int i5, int i6) {
        this.f874a = i5;
        this.f875b = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f874a == dVar.f874a && this.f875b == dVar.f875b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f875b) + (Integer.hashCode(this.f874a) * 31);
    }

    public final String toString() {
        return "Vector(x=" + this.f874a + ", y=" + this.f875b + ")";
    }
}
