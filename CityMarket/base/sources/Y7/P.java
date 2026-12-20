package Y7;

/* JADX INFO: compiled from: SessionsActivityLifecycleCallbacks_Factory.java */
/* JADX INFO: loaded from: classes.dex */
public final class P implements p008a8.b<O> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p008a8.e<Q> f9963a;

    private P(p008a8.e<Q> eVar) {
        this.f9963a = eVar;
    }

    public static P a(p008a8.e<Q> eVar) {
        return new P(eVar);
    }

    @Override // Yc.a
    public final Object get() {
        return new O(this.f9963a.get());
    }
}
