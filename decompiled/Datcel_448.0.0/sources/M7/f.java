package M7;

/* loaded from: classes.dex */
public final class f extends d {

    /* renamed from: d, reason: collision with root package name */
    public static final f f4418d = new f(1, 0, 1);

    @Override // M7.d
    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        if (isEmpty() && ((f) obj).isEmpty()) {
            return true;
        }
        f fVar = (f) obj;
        if (this.f4411a == fVar.f4411a) {
            return this.f4412b == fVar.f4412b;
        }
        return false;
    }

    @Override // M7.d
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f4411a * 31) + this.f4412b;
    }

    @Override // M7.d
    public final boolean isEmpty() {
        return this.f4411a > this.f4412b;
    }

    @Override // M7.d
    public final String toString() {
        return this.f4411a + ".." + this.f4412b;
    }
}
