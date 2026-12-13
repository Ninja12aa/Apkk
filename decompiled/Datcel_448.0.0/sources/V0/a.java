package V0;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final long f6904a;

    /* renamed from: b, reason: collision with root package name */
    public final long f6905b;

    public a(long j9, long j10) {
        this.f6904a = j9;
        this.f6905b = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f6904a == aVar.f6904a && this.f6905b == aVar.f6905b;
    }

    public final int hashCode() {
        return (((int) this.f6904a) * 31) + ((int) this.f6905b);
    }
}
