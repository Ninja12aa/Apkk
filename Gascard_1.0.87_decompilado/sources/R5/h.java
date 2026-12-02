package R5;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h extends i {

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f4032a;

    public h(Throwable th) {
        this.f4032a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            if (G5.i.a(this.f4032a, ((h) obj).f4032a)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.f4032a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // R5.i
    public final String toString() {
        return "Closed(" + this.f4032a + ')';
    }
}
