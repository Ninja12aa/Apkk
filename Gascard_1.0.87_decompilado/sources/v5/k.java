package v5;

import java.io.Serializable;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k implements j, Serializable {

    /* renamed from: H, reason: collision with root package name */
    public static final k f13850H = new Object();

    private final Object readResolve() {
        return f13850H;
    }

    @Override // v5.j
    public final j H(j jVar) {
        G5.i.f("context", jVar);
        return jVar;
    }

    @Override // v5.j
    public final h c(i iVar) {
        G5.i.f("key", iVar);
        return null;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // v5.j
    public final j t(i iVar) {
        G5.i.f("key", iVar);
        return this;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }

    @Override // v5.j
    public final Object E(Object obj, Function2 function2) {
        return obj;
    }
}
