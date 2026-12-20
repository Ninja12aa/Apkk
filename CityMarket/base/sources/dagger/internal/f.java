package dagger.internal;

import F.t;

/* JADX INFO: compiled from: SingleCheck.java */
/* JADX INFO: loaded from: classes3.dex */
public final class f<T> implements d<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f26584c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile d<T> f26585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f26586b = f26584c;

    private f(d<T> dVar) {
        this.f26585a = dVar;
    }

    public static d a(t.a aVar) {
        return new f(aVar);
    }

    @Override // Yc.a
    public final T get() {
        T t10 = (T) this.f26586b;
        if (t10 != f26584c) {
            return t10;
        }
        d<T> dVar = this.f26585a;
        if (dVar == null) {
            return (T) this.f26586b;
        }
        T t11 = dVar.get();
        this.f26586b = t11;
        this.f26585a = null;
        return t11;
    }
}
