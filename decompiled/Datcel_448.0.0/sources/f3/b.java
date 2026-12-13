package f3;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final long f11949a;

    /* renamed from: b, reason: collision with root package name */
    public final Y2.i f11950b;

    /* renamed from: c, reason: collision with root package name */
    public final Y2.h f11951c;

    public b(long j9, Y2.i iVar, Y2.h hVar) {
        this.f11949a = j9;
        this.f11950b = iVar;
        this.f11951c = hVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f11949a == bVar.f11949a && this.f11950b.equals(bVar.f11950b) && this.f11951c.equals(bVar.f11951c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j9 = this.f11949a;
        return ((((((int) ((j9 >>> 32) ^ j9)) ^ 1000003) * 1000003) ^ this.f11950b.hashCode()) * 1000003) ^ this.f11951c.hashCode();
    }

    public final String toString() {
        return "PersistedEvent{id=" + this.f11949a + ", transportContext=" + this.f11950b + ", event=" + this.f11951c + "}";
    }
}
