package com.emarsys.core.storage;

/* JADX INFO: compiled from: AbstractStorage.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<T, S> implements i<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S f16981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public T f16982b;

    public a(S s10) {
        p051d3.b.b(s10, "Store must not be null!");
        this.f16981a = s10;
    }

    public abstract void a(Object obj, Object obj2);

    public abstract Object b(Object obj);

    public abstract void c(Object obj);

    @Override // com.emarsys.core.storage.i
    public final T get() {
        T t10 = this.f16982b;
        if (t10 == null) {
            t10 = (T) b(this.f16981a);
        }
        this.f16982b = t10;
        return t10;
    }

    @Override // com.emarsys.core.storage.i
    public final void remove() {
        this.f16982b = null;
        c(this.f16981a);
    }

    @Override // com.emarsys.core.storage.i
    public final void set(T t10) {
        this.f16982b = t10;
        a(this.f16981a, t10);
    }
}
