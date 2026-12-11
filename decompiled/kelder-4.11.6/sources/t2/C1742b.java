package t2;

/* renamed from: t2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1742b {

    /* renamed from: a, reason: collision with root package name */
    public final long f11819a;

    /* renamed from: b, reason: collision with root package name */
    public final m2.j f11820b;

    /* renamed from: c, reason: collision with root package name */
    public final m2.i f11821c;

    public C1742b(long j, m2.j jVar, m2.i iVar) {
        this.f11819a = j;
        this.f11820b = jVar;
        this.f11821c = iVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1742b) {
            C1742b c1742b = (C1742b) obj;
            if (this.f11819a == c1742b.f11819a && this.f11820b.equals(c1742b.f11820b) && this.f11821c.equals(c1742b.f11821c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f11819a;
        return ((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.f11820b.hashCode()) * 1000003) ^ this.f11821c.hashCode();
    }

    public final String toString() {
        return "PersistedEvent{id=" + this.f11819a + ", transportContext=" + this.f11820b + ", event=" + this.f11821c + "}";
    }
}
