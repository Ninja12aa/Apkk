package io.sentry;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class P0 implements Comparable {
    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(P0 p02) {
        return Long.compare(e(), p02.e());
    }

    public long b(P0 p02) {
        return e() - p02.e();
    }

    public final boolean c(P0 p02) {
        if (b(p02) > 0) {
            return true;
        }
        return false;
    }

    public long d(P0 p02) {
        if (p02 != null && compareTo(p02) < 0) {
            return p02.e();
        }
        return e();
    }

    public abstract long e();
}
