package L5;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h extends f {

    /* renamed from: Q, reason: collision with root package name */
    public static final h f1954Q = new h(1, 0);

    public h(long j, long j6) {
        super(j, j6, 1L);
    }

    @Override // L5.f
    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            if (!isEmpty() || !((h) obj).isEmpty()) {
                h hVar = (h) obj;
                if (this.f1947H == hVar.f1947H && this.f1948L == hVar.f1948L) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // L5.f
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j = this.f1947H;
        long j6 = 31 * (j ^ (j >>> 32));
        long j7 = this.f1948L;
        return (int) (j6 + (j7 ^ (j7 >>> 32)));
    }

    @Override // L5.f
    public final boolean isEmpty() {
        if (this.f1947H > this.f1948L) {
            return true;
        }
        return false;
    }

    @Override // L5.f
    public final String toString() {
        return this.f1947H + ".." + this.f1948L;
    }
}
