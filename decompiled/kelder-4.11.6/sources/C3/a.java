package C3;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f863a;

    /* renamed from: b, reason: collision with root package name */
    public final int f864b;

    /* renamed from: c, reason: collision with root package name */
    public final float f865c;

    public a(int i5, int i6, float f6) {
        this.f863a = i5;
        this.f864b = i6;
        this.f865c = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f863a == aVar.f863a && this.f864b == aVar.f864b && Float.compare(this.f865c, aVar.f865c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f865c) + ((Integer.hashCode(this.f864b) + (Integer.hashCode(this.f863a) * 31)) * 31);
    }

    public final String toString() {
        return "ColorInterval(color1=" + this.f863a + ", color2=" + this.f864b + ", duration=" + this.f865c + ")";
    }
}
