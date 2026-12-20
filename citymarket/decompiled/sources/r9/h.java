package r9;

import aa.k;
import java.io.Serializable;
import r9.g;
import z9.p;

/* loaded from: classes3.dex */
public final class h implements g, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public static final h f33484a = new h();

    private h() {
    }

    @Override // r9.g
    public Object a(Object obj, p pVar) {
        k.f(pVar, "operation");
        return obj;
    }

    @Override // r9.g
    public g b(g.c cVar) {
        k.f(cVar, "key");
        return this;
    }

    @Override // r9.g
    public g.b c(g.c cVar) {
        k.f(cVar, "key");
        return null;
    }

    @Override // r9.g
    public g h(g gVar) {
        k.f(gVar, "context");
        return gVar;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        return "EmptyCoroutineContext";
    }
}
