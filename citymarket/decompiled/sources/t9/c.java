package t9;

/* loaded from: classes3.dex */
public final class c implements r9.d {

    /* renamed from: a, reason: collision with root package name */
    public static final c f34260a = new c();

    private c() {
    }

    @Override // r9.d
    public r9.g getContext() {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    @Override // r9.d
    public void i(Object obj) {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    public String toString() {
        return "This continuation is already complete";
    }
}
