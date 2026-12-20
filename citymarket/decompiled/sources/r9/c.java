package r9;

import aa.k;
import aa.l;
import java.io.Serializable;
import r9.g;
import z9.p;

/* loaded from: classes3.dex */
public final class c implements g, Serializable {

    /* renamed from: a, reason: collision with root package name */
    private final g f33479a;

    /* renamed from: b, reason: collision with root package name */
    private final g.b f33480b;

    static final class a extends l implements p {

        /* renamed from: b, reason: collision with root package name */
        public static final a f33481b = new a();

        a() {
            super(2);
        }

        @Override // z9.p
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String n(String str, g.b bVar) {
            k.f(str, "acc");
            k.f(bVar, "element");
            if (str.length() == 0) {
                return bVar.toString();
            }
            return str + ", " + bVar;
        }
    }

    public c(g gVar, g.b bVar) {
        k.f(gVar, "left");
        k.f(bVar, "element");
        this.f33479a = gVar;
        this.f33480b = bVar;
    }

    private final boolean g(g.b bVar) {
        return k.a(c(bVar.getKey()), bVar);
    }

    private final boolean i(c cVar) {
        while (g(cVar.f33480b)) {
            g gVar = cVar.f33479a;
            if (!(gVar instanceof c)) {
                k.d(gVar, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                return g((g.b) gVar);
            }
            cVar = (c) gVar;
        }
        return false;
    }

    private final int l() {
        int i10 = 2;
        c cVar = this;
        while (true) {
            g gVar = cVar.f33479a;
            cVar = gVar instanceof c ? (c) gVar : null;
            if (cVar == null) {
                return i10;
            }
            i10++;
        }
    }

    @Override // r9.g
    public Object a(Object obj, p pVar) {
        k.f(pVar, "operation");
        return pVar.n(this.f33479a.a(obj, pVar), this.f33480b);
    }

    @Override // r9.g
    public g b(g.c cVar) {
        k.f(cVar, "key");
        if (this.f33480b.c(cVar) != null) {
            return this.f33479a;
        }
        g b10 = this.f33479a.b(cVar);
        return b10 == this.f33479a ? this : b10 == h.f33484a ? this.f33480b : new c(b10, this.f33480b);
    }

    @Override // r9.g
    public g.b c(g.c cVar) {
        k.f(cVar, "key");
        c cVar2 = this;
        while (true) {
            g.b c10 = cVar2.f33480b.c(cVar);
            if (c10 != null) {
                return c10;
            }
            g gVar = cVar2.f33479a;
            if (!(gVar instanceof c)) {
                return gVar.c(cVar);
            }
            cVar2 = (c) gVar;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (cVar.l() != l() || !cVar.i(this)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // r9.g
    public g h(g gVar) {
        return g.a.a(this, gVar);
    }

    public int hashCode() {
        return this.f33479a.hashCode() + this.f33480b.hashCode();
    }

    public String toString() {
        return '[' + ((String) a("", a.f33481b)) + ']';
    }
}
