package j$.util.concurrent;

/* loaded from: classes2.dex */
public abstract class a extends p {

    /* renamed from: i, reason: collision with root package name */
    public final ConcurrentHashMap f12391i;

    /* renamed from: j, reason: collision with root package name */
    public l f12392j;

    public a(l[] lVarArr, int i6, int i7, ConcurrentHashMap concurrentHashMap) {
        super(lVarArr, i6, 0, i7);
        this.f12391i = concurrentHashMap;
        a();
    }

    public final boolean hasNext() {
        return this.f12412b != null;
    }

    public final boolean hasMoreElements() {
        return this.f12412b != null;
    }

    public final void remove() {
        l lVar = this.f12392j;
        if (lVar == null) {
            throw new IllegalStateException();
        }
        this.f12392j = null;
        this.f12391i.g(lVar.f12404b, null, null);
    }
}
