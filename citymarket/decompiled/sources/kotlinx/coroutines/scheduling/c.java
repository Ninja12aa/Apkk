package kotlinx.coroutines.scheduling;

/* loaded from: classes3.dex */
public final class c extends f {

    /* renamed from: i, reason: collision with root package name */
    public static final c f30411i = new c();

    private c() {
        super(l.f30423b, l.f30424c, l.f30425d, "DefaultDispatcher");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // ia.d0
    public String toString() {
        return "Dispatchers.Default";
    }
}
