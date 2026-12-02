package B;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0012g {

    /* renamed from: a, reason: collision with root package name */
    public final int f245a;

    /* renamed from: b, reason: collision with root package name */
    public final Throwable f246b;

    public C0012g(int i6, Throwable th) {
        this.f245a = i6;
        this.f246b = th;
    }

    public final boolean equals(Object obj) {
        Throwable th;
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0012g) {
            C0012g c0012g = (C0012g) obj;
            Throwable th2 = c0012g.f246b;
            if (this.f245a == c0012g.f245a && ((th = this.f246b) != null ? th.equals(th2) : th2 == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i6 = (this.f245a ^ 1000003) * 1000003;
        Throwable th = this.f246b;
        if (th == null) {
            hashCode = 0;
        } else {
            hashCode = th.hashCode();
        }
        return i6 ^ hashCode;
    }

    public final String toString() {
        return "StateError{code=" + this.f245a + ", cause=" + this.f246b + "}";
    }
}
