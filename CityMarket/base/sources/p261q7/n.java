package p261q7;

import N7.b;

/* JADX INFO: compiled from: Lazy.java */
/* JADX INFO: loaded from: classes.dex */
public class n<T> implements b<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f35248c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Object f35249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile b<T> f35250b;

    public n(b<T> bVar) {
        this.f35249a = f35248c;
        this.f35250b = bVar;
    }

    public n(T t10) {
        this.f35249a = f35248c;
        this.f35249a = t10;
    }

    @Override // N7.b
    public final T get() {
        T t10 = (T) this.f35249a;
        Object obj = f35248c;
        if (t10 == obj) {
            synchronized (this) {
                try {
                    t10 = (T) this.f35249a;
                    if (t10 == obj) {
                        t10 = this.f35250b.get();
                        this.f35249a = t10;
                        this.f35250b = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return t10;
    }
}
