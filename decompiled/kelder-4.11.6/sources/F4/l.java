package F4;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class l implements d, Serializable {

    /* renamed from: S, reason: collision with root package name */
    public R4.a f1653S;

    /* renamed from: T, reason: collision with root package name */
    public volatile Object f1654T;

    /* renamed from: U, reason: collision with root package name */
    public final Object f1655U;

    public l(R4.a initializer) {
        kotlin.jvm.internal.l.f(initializer, "initializer");
        this.f1653S = initializer;
        this.f1654T = n.f1659a;
        this.f1655U = this;
    }

    private final Object writeReplace() {
        return new b(getValue());
    }

    @Override // F4.d
    public final Object getValue() {
        Object obj;
        Object obj2 = this.f1654T;
        n nVar = n.f1659a;
        if (obj2 != nVar) {
            return obj2;
        }
        synchronized (this.f1655U) {
            obj = this.f1654T;
            if (obj == nVar) {
                R4.a aVar = this.f1653S;
                kotlin.jvm.internal.l.c(aVar);
                obj = aVar.invoke();
                this.f1654T = obj;
                this.f1653S = null;
            }
        }
        return obj;
    }

    public final String toString() {
        return this.f1654T != n.f1659a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
