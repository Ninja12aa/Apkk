package D;

/* renamed from: D.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0089k {

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f1128a;

    public C0089k(Throwable th) {
        if (th == null) {
            throw new NullPointerException("Null error");
        }
        this.f1128a = th;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0089k)) {
            return false;
        }
        return this.f1128a.equals(((C0089k) obj).f1128a);
    }

    public final int hashCode() {
        return this.f1128a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "ErrorWrapper{error=" + this.f1128a + "}";
    }
}
