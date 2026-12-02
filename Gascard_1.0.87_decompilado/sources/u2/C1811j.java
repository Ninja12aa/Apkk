package u2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u2.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1811j {

    /* renamed from: a, reason: collision with root package name */
    public final Object f13534a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13535b;

    public C1811j(String str, Object obj) {
        this.f13534a = obj;
        this.f13535b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1811j)) {
            return false;
        }
        C1811j c1811j = (C1811j) obj;
        if (this.f13534a == c1811j.f13534a && this.f13535b.equals(c1811j.f13535b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f13535b.hashCode() + (System.identityHashCode(this.f13534a) * 31);
    }
}
