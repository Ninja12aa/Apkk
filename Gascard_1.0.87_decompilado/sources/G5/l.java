package G5;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l implements d {

    /* renamed from: a, reason: collision with root package name */
    public final Class f1128a;

    public l(Class cls) {
        this.f1128a = cls;
    }

    @Override // G5.d
    public final Class a() {
        return this.f1128a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            if (i.a(this.f1128a, ((l) obj).f1128a)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.f1128a.hashCode();
    }

    public final String toString() {
        return this.f1128a + " (Kotlin reflection is not available)";
    }
}
