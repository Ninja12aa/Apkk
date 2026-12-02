package j$.util.concurrent;

/* loaded from: classes2.dex */
public abstract class a extends p {

    /* renamed from: i, reason: collision with root package name */
    public final ConcurrentHashMap f10832i;
    public l j;

    public a(l[] lVarArr, int i6, int i7, ConcurrentHashMap concurrentHashMap) {
        super(lVarArr, i6, 0, i7);
        this.f10832i = concurrentHashMap;
        a();
    }

    public final boolean hasNext() {
        return this.f10850b != null;
    }

    public final boolean hasMoreElements() {
        return this.f10850b != null;
    }

    public final void remove() {
        l lVar = this.j;
        if (lVar == null) {
            throw new IllegalStateException();
        }
        this.j = null;
        this.f10832i.g(lVar.f10842b, null, null);
    }
}
