package B;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0020k {

    /* renamed from: a, reason: collision with root package name */
    public final P.m f263a;

    public C0020k(P.m mVar) {
        this.f263a = mVar;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof C0020k) && this.f263a.equals(((C0020k) obj).f263a)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f263a.hashCode() ^ (-721379959);
    }

    public final String toString() {
        return "Event{eventCode=0, surfaceOutput=" + this.f263a + "}";
    }
}
