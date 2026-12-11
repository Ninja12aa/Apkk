package m3;

/* renamed from: m3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1581a extends f {

    /* renamed from: S, reason: collision with root package name */
    public static final C1581a f10922S = new C1581a();
    private static final long serialVersionUID = 0;

    private Object readResolve() {
        return f10922S;
    }

    @Override // m3.f
    public final Object a() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // m3.f
    public final boolean b() {
        return false;
    }

    @Override // m3.f
    public final Object c() {
        return null;
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return 2040732332;
    }

    public final String toString() {
        return "Optional.absent()";
    }
}
