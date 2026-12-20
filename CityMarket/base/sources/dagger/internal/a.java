package dagger.internal;

/* JADX INFO: compiled from: DelegateFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a<T> implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d<T> f26579a;

    public static void a(a aVar, d dVar) {
        if (aVar.f26579a != null) {
            throw new IllegalStateException();
        }
        aVar.f26579a = dVar;
    }

    @Override // Yc.a
    public final T get() {
        d<T> dVar = this.f26579a;
        if (dVar != null) {
            return dVar.get();
        }
        throw new IllegalStateException();
    }
}
