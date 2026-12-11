package B;

/* renamed from: B.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0016g {

    /* renamed from: a, reason: collision with root package name */
    public final int f212a;

    /* renamed from: b, reason: collision with root package name */
    public final Throwable f213b;

    public C0016g(int i5, Throwable th) {
        this.f212a = i5;
        this.f213b = th;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0016g) {
            C0016g c0016g = (C0016g) obj;
            if (this.f212a == c0016g.f212a) {
                Throwable th = c0016g.f213b;
                Throwable th2 = this.f213b;
                if (th2 != null ? th2.equals(th) : th == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i5 = (this.f212a ^ 1000003) * 1000003;
        Throwable th = this.f213b;
        return i5 ^ (th == null ? 0 : th.hashCode());
    }

    public final String toString() {
        return "StateError{code=" + this.f212a + ", cause=" + this.f213b + "}";
    }
}
