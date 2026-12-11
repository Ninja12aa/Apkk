package I4;

import R4.p;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class l implements k, Serializable {

    /* renamed from: S, reason: collision with root package name */
    public static final l f2130S = new l();
    private static final long serialVersionUID = 0;

    private final Object readResolve() {
        return f2130S;
    }

    @Override // I4.k
    public final i f(j key) {
        kotlin.jvm.internal.l.f(key, "key");
        return null;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // I4.k
    public final k m(k context) {
        kotlin.jvm.internal.l.f(context, "context");
        return context;
    }

    @Override // I4.k
    public final k p(j key) {
        kotlin.jvm.internal.l.f(key, "key");
        return this;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }

    @Override // I4.k
    public final Object q(Object obj, p pVar) {
        return obj;
    }
}
