package j$.util.concurrent;

/* loaded from: classes2.dex */
public abstract class a extends p {

    /* renamed from: i, reason: collision with root package name */
    public final ConcurrentHashMap f12394i;

    /* renamed from: j, reason: collision with root package name */
    public l f12395j;

    public a(l[] lVarArr, int i6, int i7, ConcurrentHashMap concurrentHashMap) {
        super(lVarArr, i6, 0, i7);
        this.f12394i = concurrentHashMap;
        a();
    }

    public final boolean hasNext() {
        return this.f12415b != null;
    }

    public final boolean hasMoreElements() {
        return this.f12415b != null;
    }

    public final void remove() {
        l lVar = this.f12395j;
        if (lVar == null) {
            throw new IllegalStateException();
        }
        this.f12395j = null;
        this.f12394i.g(lVar.f12407b, null, null);
    }
}
