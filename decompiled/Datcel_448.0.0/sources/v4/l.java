package v4;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final int f17132a;

    /* renamed from: b, reason: collision with root package name */
    public final long f17133b;

    public l(int i9, long j9) {
        this.f17132a = i9;
        this.f17133b = j9;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f17132a == lVar.f17132a && this.f17133b == lVar.f17133b;
    }

    public final int hashCode() {
        long j9 = this.f17133b;
        return ((int) (j9 ^ (j9 >>> 32))) ^ ((this.f17132a ^ 1000003) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EventRecord{eventType=");
        sb.append(this.f17132a);
        sb.append(", eventTimestamp=");
        return U4.e.j(sb, this.f17133b, "}");
    }
}
