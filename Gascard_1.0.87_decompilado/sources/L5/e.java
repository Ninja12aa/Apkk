package L5;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e extends d {

    /* renamed from: Q, reason: collision with root package name */
    public static final e f1946Q = new d(1, 0, 1);

    @Override // L5.d
    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            if (!isEmpty() || !((e) obj).isEmpty()) {
                e eVar = (e) obj;
                if (this.f1943H == eVar.f1943H && this.f1944L == eVar.f1944L) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // L5.d
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f1943H * 31) + this.f1944L;
    }

    @Override // L5.d
    public final boolean isEmpty() {
        if (this.f1943H > this.f1944L) {
            return true;
        }
        return false;
    }

    @Override // L5.d
    public final String toString() {
        return this.f1943H + ".." + this.f1944L;
    }
}
