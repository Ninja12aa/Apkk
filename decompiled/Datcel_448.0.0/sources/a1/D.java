package a1;

/* loaded from: classes.dex */
public final class D {

    /* renamed from: c, reason: collision with root package name */
    public static final D f8257c = new D(0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final long f8258a;

    /* renamed from: b, reason: collision with root package name */
    public final long f8259b;

    public D(long j9, long j10) {
        this.f8258a = j9;
        this.f8259b = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && D.class == obj.getClass()) {
            D d4 = (D) obj;
            if (this.f8258a == d4.f8258a && this.f8259b == d4.f8259b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.f8258a) * 31) + ((int) this.f8259b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[timeUs=");
        sb.append(this.f8258a);
        sb.append(", position=");
        return U4.e.j(sb, this.f8259b, "]");
    }
}
