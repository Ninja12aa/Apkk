package j5;

/* loaded from: classes.dex */
public final class e extends h {

    /* renamed from: V, reason: collision with root package name */
    public static final e f10383V;

    static {
        int i5 = k.f10391c;
        int i6 = k.f10392d;
        long j = k.f10393e;
        String str = k.f10389a;
        e eVar = new e();
        eVar.f10385U = new c(i5, i6, j, str);
        f10383V = eVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // c5.r
    public final String toString() {
        return "Dispatchers.Default";
    }
}
