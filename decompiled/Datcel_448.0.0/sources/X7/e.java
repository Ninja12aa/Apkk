package X7;

/* loaded from: classes.dex */
public final class e extends h {

    /* renamed from: d, reason: collision with root package name */
    public static final e f7623d;

    static {
        int i9 = k.f7631c;
        int i10 = k.f7632d;
        long j9 = k.f7633e;
        String str = k.f7629a;
        e eVar = new e();
        eVar.f7625c = new c(i9, i10, j9, str);
        f7623d = eVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // Q7.A
    public final String toString() {
        return "Dispatchers.Default";
    }
}
