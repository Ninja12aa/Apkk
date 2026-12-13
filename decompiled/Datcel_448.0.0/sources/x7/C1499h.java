package x7;

import java.io.Serializable;

/* renamed from: x7.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1499h implements InterfaceC1495d, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public I7.a f17662a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Object f17663b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f17664c;

    public C1499h(I7.a initializer) {
        kotlin.jvm.internal.k.f(initializer, "initializer");
        this.f17662a = initializer;
        this.f17663b = C1500i.f17665a;
        this.f17664c = this;
    }

    private final Object writeReplace() {
        return new C1493b(getValue());
    }

    @Override // x7.InterfaceC1495d
    public final Object getValue() {
        Object obj;
        Object obj2 = this.f17663b;
        C1500i c1500i = C1500i.f17665a;
        if (obj2 != c1500i) {
            return obj2;
        }
        synchronized (this.f17664c) {
            obj = this.f17663b;
            if (obj == c1500i) {
                I7.a aVar = this.f17662a;
                kotlin.jvm.internal.k.c(aVar);
                obj = aVar.invoke();
                this.f17663b = obj;
                this.f17662a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        return this.f17663b != C1500i.f17665a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
