package d1;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class h extends n {

    /* renamed from: a, reason: collision with root package name */
    private final long f11524a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(long j6) {
        this.f11524a = j6;
    }

    @Override // d1.n
    public long c() {
        return this.f11524a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof n) && this.f11524a == ((n) obj).c()) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        long j6 = this.f11524a;
        return ((int) (j6 ^ (j6 >>> 32))) ^ 1000003;
    }

    public String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.f11524a + "}";
    }
}
