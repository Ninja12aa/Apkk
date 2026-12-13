package S7;

/* loaded from: classes.dex */
public final class h extends i {

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f6340a;

    public h(Throwable th) {
        this.f6340a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            return kotlin.jvm.internal.k.a(this.f6340a, ((h) obj).f6340a);
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.f6340a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // S7.i
    public final String toString() {
        return "Closed(" + this.f6340a + ')';
    }
}
