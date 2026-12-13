package z7;

import I7.p;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class l implements k, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public static final l f18074a = new l();
    private static final long serialVersionUID = 0;

    private final Object readResolve() {
        return f18074a;
    }

    @Override // z7.k
    public final InterfaceC1575i get(InterfaceC1576j key) {
        kotlin.jvm.internal.k.f(key, "key");
        return null;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // z7.k
    public final k minusKey(InterfaceC1576j key) {
        kotlin.jvm.internal.k.f(key, "key");
        return this;
    }

    @Override // z7.k
    public final k plus(k context) {
        kotlin.jvm.internal.k.f(context, "context");
        return context;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }

    @Override // z7.k
    public final Object fold(Object obj, p pVar) {
        return obj;
    }
}
