package s5;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: s5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1674b implements Comparable {

    /* renamed from: L, reason: collision with root package name */
    public static final C1674b f12836L = new C1674b();

    /* renamed from: H, reason: collision with root package name */
    public final int f12837H = 131328;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C1674b c1674b = (C1674b) obj;
        G5.i.f("other", c1674b);
        return this.f12837H - c1674b.f12837H;
    }

    public final boolean equals(Object obj) {
        C1674b c1674b;
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1674b) {
            c1674b = (C1674b) obj;
        } else {
            c1674b = null;
        }
        if (c1674b != null && this.f12837H == c1674b.f12837H) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f12837H;
    }

    public final String toString() {
        return "2.1.0";
    }
}
