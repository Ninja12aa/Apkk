package m3;

/* loaded from: classes.dex */
public final class g extends f {
    private static final long serialVersionUID = 0;

    /* renamed from: S, reason: collision with root package name */
    public final Object f10925S;

    public g(Object obj) {
        this.f10925S = obj;
    }

    @Override // m3.f
    public final Object a() {
        return this.f10925S;
    }

    @Override // m3.f
    public final boolean b() {
        return true;
    }

    @Override // m3.f
    public final Object c() {
        return this.f10925S;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.f10925S.equals(((g) obj).f10925S);
        }
        return false;
    }

    public final int hashCode() {
        return this.f10925S.hashCode() + 1502476572;
    }

    public final String toString() {
        return "Optional.of(" + this.f10925S + ")";
    }
}
