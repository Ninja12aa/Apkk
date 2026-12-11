package e5;

/* loaded from: classes.dex */
public final class h extends i {

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f8786a;

    public h(Throwable th) {
        this.f8786a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            return kotlin.jvm.internal.l.a(this.f8786a, ((h) obj).f8786a);
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.f8786a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // e5.i
    public final String toString() {
        return "Closed(" + this.f8786a + ')';
    }
}
