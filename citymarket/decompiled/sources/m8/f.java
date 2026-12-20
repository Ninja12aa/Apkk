package m8;

/* loaded from: classes3.dex */
public final class f implements e {

    /* renamed from: a, reason: collision with root package name */
    public final int f31249a;

    /* renamed from: b, reason: collision with root package name */
    public final int f31250b;

    public f(int i10, int i11) {
        this.f31249a = i10;
        this.f31250b = i11;
    }

    public final f a() {
        return new f(this.f31250b, this.f31249a);
    }

    public final int b() {
        return this.f31249a * this.f31250b;
    }

    public final float c() {
        int i10;
        int i11 = this.f31249a;
        return (i11 == 0 || (i10 = this.f31250b) == 0) ? aa.h.f539a.a() : i11 / i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f31249a == fVar.f31249a && this.f31250b == fVar.f31250b;
    }

    public int hashCode() {
        return (this.f31249a * 31) + this.f31250b;
    }

    public String toString() {
        return "Resolution(width=" + this.f31249a + ", height=" + this.f31250b + ")";
    }
}
