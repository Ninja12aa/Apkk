package v5;

import G5.p;
import P5.C0596p;
import java.io.Serializable;
import kotlin.jvm.functions.Function2;
import s5.C1686n;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d implements j, Serializable {

    /* renamed from: H, reason: collision with root package name */
    public final j f13847H;

    /* renamed from: L, reason: collision with root package name */
    public final h f13848L;

    public d(j jVar, h hVar) {
        G5.i.f("left", jVar);
        G5.i.f("element", hVar);
        this.f13847H = jVar;
        this.f13848L = hVar;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [G5.p, java.lang.Object] */
    private final Object writeReplace() {
        int d6 = d();
        final j[] jVarArr = new j[d6];
        final ?? obj = new Object();
        E(C1686n.f12852a, new Function2() { // from class: v5.b
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                h hVar = (h) obj3;
                G5.i.f("<unused var>", (C1686n) obj2);
                G5.i.f("element", hVar);
                p pVar = obj;
                int i6 = pVar.f1131H;
                pVar.f1131H = i6 + 1;
                jVarArr[i6] = hVar;
                return C1686n.f12852a;
            }
        });
        if (obj.f1131H == d6) {
            return new c(jVarArr);
        }
        throw new IllegalStateException("Check failed.");
    }

    @Override // v5.j
    public final Object E(Object obj, Function2 function2) {
        return function2.invoke(this.f13847H.E(obj, function2), this.f13848L);
    }

    @Override // v5.j
    public final j H(j jVar) {
        G5.i.f("context", jVar);
        if (jVar == k.f13850H) {
            return this;
        }
        return (j) jVar.E(this, new C0596p(9));
    }

    @Override // v5.j
    public final h c(i iVar) {
        G5.i.f("key", iVar);
        d dVar = this;
        while (true) {
            h c6 = dVar.f13848L.c(iVar);
            if (c6 != null) {
                return c6;
            }
            j jVar = dVar.f13847H;
            if (jVar instanceof d) {
                dVar = (d) jVar;
            } else {
                return jVar.c(iVar);
            }
        }
    }

    public final int d() {
        int i6 = 2;
        d dVar = this;
        while (true) {
            j jVar = dVar.f13847H;
            if (jVar instanceof d) {
                dVar = (d) jVar;
            } else {
                dVar = null;
            }
            if (dVar == null) {
                return i6;
            }
            i6++;
        }
    }

    public final boolean equals(Object obj) {
        boolean z3;
        if (this != obj) {
            if (obj instanceof d) {
                d dVar = (d) obj;
                if (dVar.d() == d()) {
                    d dVar2 = this;
                    while (true) {
                        h hVar = dVar2.f13848L;
                        if (!G5.i.a(dVar.c(hVar.getKey()), hVar)) {
                            z3 = false;
                            break;
                        }
                        j jVar = dVar2.f13847H;
                        if (jVar instanceof d) {
                            dVar2 = (d) jVar;
                        } else {
                            G5.i.d("null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element", jVar);
                            h hVar2 = (h) jVar;
                            z3 = G5.i.a(dVar.c(hVar2.getKey()), hVar2);
                            break;
                        }
                    }
                    if (z3) {
                        return true;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f13848L.hashCode() + this.f13847H.hashCode();
    }

    @Override // v5.j
    public final j t(i iVar) {
        G5.i.f("key", iVar);
        h hVar = this.f13848L;
        h c6 = hVar.c(iVar);
        j jVar = this.f13847H;
        if (c6 != null) {
            return jVar;
        }
        j t6 = jVar.t(iVar);
        if (t6 == jVar) {
            return this;
        }
        if (t6 == k.f13850H) {
            return hVar;
        }
        return new d(t6, hVar);
    }

    public final String toString() {
        return "[" + ((String) E("", new C0596p(8))) + ']';
    }
}
