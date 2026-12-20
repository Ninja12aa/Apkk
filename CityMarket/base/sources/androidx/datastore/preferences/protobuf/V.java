package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MessageSetSchema.java */
/* JADX INFO: loaded from: classes.dex */
public final class V<T> implements f0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q f14687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m0<?, ?> f14688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f14689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r<?> f14690d;

    private V(m0<?, ?> m0Var, r<?> rVar, Q q10) {
        this.f14688b = m0Var;
        this.f14689c = rVar.e(q10);
        this.f14690d = rVar;
        this.f14687a = q10;
    }

    public static <T> V<T> j(m0<?, ?> m0Var, r<?> rVar, Q q10) {
        return new V<>(m0Var, rVar, q10);
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final void a(T t10, T t11) {
        Class<?> cls = g0.f14711a;
        m0<?, ?> m0Var = this.f14688b;
        m0Var.o(t10, m0Var.k(m0Var.g(t10), m0Var.g(t11)));
        if (this.f14689c) {
            g0.A(this.f14690d, t10, t11);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final T b() {
        Q q10 = this.f14687a;
        return q10 instanceof GeneratedMessageLite ? (T) ((GeneratedMessageLite) q10).t() : (T) q10.f().n();
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final void c(T t10) {
        this.f14688b.j(t10);
        this.f14690d.f(t10);
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final boolean d(T t10) {
        return this.f14690d.c(t10).i();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.datastore.preferences.protobuf.f0
    public final int e(AbstractC1439a abstractC1439a) {
        m0<?, ?> m0Var = this.f14688b;
        int i10 = m0Var.i(m0Var.g(abstractC1439a));
        if (!this.f14689c) {
            return i10;
        }
        i0<T, Object> i0Var = this.f14690d.c(abstractC1439a).f14827a;
        int size = i0Var.f14726a.size();
        int iF = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iF += C1459v.f(i0Var.c(i11));
        }
        Iterator<T> it = i0Var.d().iterator();
        while (it.hasNext()) {
            iF += C1459v.f((Map.Entry) it.next());
        }
        return i10 + iF;
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final int f(GeneratedMessageLite generatedMessageLite) {
        int iHashCode = this.f14688b.g(generatedMessageLite).hashCode();
        return this.f14689c ? (iHashCode * 53) + this.f14690d.c(generatedMessageLite).f14827a.hashCode() : iHashCode;
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final void g(T t10, Writer writer) {
        Iterator itK = this.f14690d.c(t10).k();
        while (itK.hasNext()) {
            Map.Entry entry = (Map.Entry) itK.next();
            C1459v.b bVar = (C1459v.b) entry.getKey();
            if (bVar.i() != WireFormat$JavaType.MESSAGE || bVar.g() || bVar.isPacked()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof B.b) {
                ((C1451m) writer).m(bVar.getNumber(), ((B.b) entry).f14606a.getValue().b());
            } else {
                ((C1451m) writer).m(bVar.getNumber(), entry.getValue());
            }
        }
        m0<?, ?> m0Var = this.f14688b;
        m0Var.q(m0Var.g(t10), writer);
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final boolean h(GeneratedMessageLite generatedMessageLite, Object obj) {
        m0<?, ?> m0Var = this.f14688b;
        if (!m0Var.g(generatedMessageLite).equals(m0Var.g(obj))) {
            return false;
        }
        if (!this.f14689c) {
            return true;
        }
        r<?> rVar = this.f14690d;
        return rVar.c(generatedMessageLite).equals(rVar.c(obj));
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final void i(Object obj, C1449k c1449k, C1455q c1455q) {
        m0<?, ?> m0Var = this.f14688b;
        n0 n0VarF = m0Var.f(obj);
        r<?> rVar = this.f14690d;
        C1459v<T> c1459vD = rVar.d(obj);
        while (c1449k.b() != Integer.MAX_VALUE && k(c1449k, c1455q, rVar, c1459vD, m0Var, n0VarF)) {
            try {
            } finally {
                m0Var.n(obj, n0VarF);
            }
        }
    }

    public final boolean k(C1449k c1449k, C1455q c1455q, r rVar, C1459v c1459v, m0 m0Var, Object obj) throws A {
        int i10 = c1449k.f14769b;
        Q q10 = this.f14687a;
        if (i10 != 11) {
            if ((i10 & 7) != 2) {
                return c1449k.z();
            }
            GeneratedMessageLite.e eVarB = rVar.b(c1455q, q10, i10 >>> 3);
            if (eVarB == null) {
                return m0Var.l(0, c1449k, obj);
            }
            rVar.h(c1449k, eVarB, c1455q, c1459v);
            return true;
        }
        GeneratedMessageLite.e eVarB2 = null;
        AbstractC1447i abstractC1447iF = null;
        int iW = 0;
        while (c1449k.b() != Integer.MAX_VALUE) {
            int i11 = c1449k.f14769b;
            if (i11 == 16) {
                c1449k.y(0);
                iW = c1449k.f14768a.w();
                eVarB2 = rVar.b(c1455q, q10, iW);
            } else if (i11 == 26) {
                if (eVarB2 != null) {
                    rVar.h(c1449k, eVarB2, c1455q, c1459v);
                } else {
                    abstractC1447iF = c1449k.f();
                }
            } else if (!c1449k.z()) {
                break;
            }
        }
        if (c1449k.f14769b != 12) {
            throw new A("Protocol message end-group tag did not match expected tag.");
        }
        if (abstractC1447iF != null) {
            if (eVarB2 != null) {
                rVar.i(abstractC1447iF, eVarB2, c1455q, c1459v);
            } else {
                m0Var.d(obj, iW, abstractC1447iF);
            }
        }
        return true;
    }
}
