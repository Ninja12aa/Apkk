package y1;

import x1.i;

/* renamed from: y1.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1534g extends i implements Comparable {

    /* renamed from: x, reason: collision with root package name */
    public long f17817x;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C1534g c1534g = (C1534g) obj;
        if (p(4) != c1534g.p(4)) {
            return p(4) ? 1 : -1;
        }
        long j9 = this.f255t - c1534g.f255t;
        if (j9 == 0) {
            j9 = this.f17817x - c1534g.f17817x;
            if (j9 == 0) {
                return 0;
            }
        }
        return j9 > 0 ? 1 : -1;
    }
}
