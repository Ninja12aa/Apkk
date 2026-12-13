package y0;

/* renamed from: y0.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1516k {

    /* renamed from: a, reason: collision with root package name */
    public final Object f17691a;

    /* renamed from: b, reason: collision with root package name */
    public D2.p f17692b = new D2.p();

    /* renamed from: c, reason: collision with root package name */
    public boolean f17693c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f17694d;

    public C1516k(Object obj) {
        this.f17691a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1516k.class != obj.getClass()) {
            return false;
        }
        return this.f17691a.equals(((C1516k) obj).f17691a);
    }

    public final int hashCode() {
        return this.f17691a.hashCode();
    }
}
