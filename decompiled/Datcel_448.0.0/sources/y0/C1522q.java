package y0;

/* renamed from: y0.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1522q {

    /* renamed from: c, reason: collision with root package name */
    public static final C1522q f17720c = new C1522q(-1, -1);

    /* renamed from: a, reason: collision with root package name */
    public final int f17721a;

    /* renamed from: b, reason: collision with root package name */
    public final int f17722b;

    static {
        new C1522q(0, 0);
    }

    public C1522q(int i9, int i10) {
        AbstractC1506a.c((i9 == -1 || i9 >= 0) && (i10 == -1 || i10 >= 0));
        this.f17721a = i9;
        this.f17722b = i10;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1522q) {
            C1522q c1522q = (C1522q) obj;
            if (this.f17721a == c1522q.f17721a && this.f17722b == c1522q.f17722b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i9 = this.f17721a;
        return ((i9 >>> 16) | (i9 << 16)) ^ this.f17722b;
    }

    public final String toString() {
        return this.f17721a + "x" + this.f17722b;
    }
}
