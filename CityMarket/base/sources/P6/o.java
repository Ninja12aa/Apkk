package P6;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class o extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5947b;

    public o(int i10, long j10) {
        this.f5946a = i10;
        this.f5947b = j10;
    }

    @Override // P6.p
    public final int a() {
        return this.f5946a;
    }

    @Override // P6.p
    public final long b() {
        return this.f5947b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (this.f5946a == pVar.a() && this.f5947b == pVar.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j10 = this.f5947b;
        return ((int) ((j10 >>> 32) ^ j10)) ^ ((this.f5946a ^ 1000003) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EventRecord{eventType=");
        sb2.append(this.f5946a);
        sb2.append(", eventTimestamp=");
        return android.support.v4.media.session.c.l(sb2, this.f5947b, "}");
    }
}
