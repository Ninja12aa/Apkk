package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MessageSetSchema.java */
/* JADX INFO: loaded from: classes.dex */
public final class V<T> implements e0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q f21249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l0<?, ?> f21250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f21251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r<?> f21252d;

    private V(l0<?, ?> l0Var, r<?> rVar, Q q10) {
        this.f21250b = l0Var;
        this.f21251c = rVar.e(q10);
        this.f21252d = rVar;
        this.f21249a = q10;
    }

    public static <T> V<T> k(l0<?, ?> l0Var, r<?> rVar, Q q10) {
        return new V<>(l0Var, rVar, q10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void a(T t10, T t11) {
        Class<?> cls = f0.f21280a;
        l0<?, ?> l0Var = this.f21250b;
        l0Var.o(t10, l0Var.k(l0Var.g(t10), l0Var.g(t11)));
        if (this.f21251c) {
            f0.B(this.f21252d, t10, t11);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final T b() {
        Q q10 = this.f21249a;
        return q10 instanceof GeneratedMessageLite ? (T) ((GeneratedMessageLite) q10).B() : (T) q10.f().B0();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void c(T t10) {
        this.f21250b.j(t10);
        this.f21252d.f(t10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final boolean d(T t10) {
        return this.f21252d.c(t10).j();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final int e(GeneratedMessageLite generatedMessageLite) {
        int iHashCode = this.f21250b.g(generatedMessageLite).hashCode();
        return this.f21251c ? (iHashCode * 53) + this.f21252d.c(generatedMessageLite).f21394a.hashCode() : iHashCode;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00cc A[EDGE_INSN: B:55:0x00cc->B:39:0x00cc BREAK  A[LOOP:1: B:21:0x0079->B:29:0x00a4], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void f(T t10, byte[] bArr, int i10, int i11, C2412e.b bVar) throws A {
        V<T> v10 = this;
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) t10;
        m0 m0VarD = generatedMessageLite.unknownFields;
        if (m0VarD == m0.f21352f) {
            m0VarD = m0.d();
            generatedMessageLite.unknownFields = m0VarD;
        }
        m0 m0Var = m0VarD;
        GeneratedMessageLite.c cVar = (GeneratedMessageLite.c) t10;
        C2428v<GeneratedMessageLite.d> c2428v = cVar.extensions;
        if (c2428v.f21395b) {
            cVar.extensions = c2428v.clone();
        }
        C2428v<GeneratedMessageLite.d> c2428v2 = cVar.extensions;
        int iE = i10;
        GeneratedMessageLite.e eVarB = null;
        while (iE < i11) {
            int iG = C2412e.G(bArr, iE, bVar);
            int i12 = bVar.f21272a;
            Q q10 = v10.f21249a;
            r<?> rVar = v10.f21252d;
            int i13 = 2;
            C2424q c2424q = bVar.f21275d;
            if (i12 == 11) {
                int i14 = 0;
                AbstractC2416i abstractC2416i = null;
                while (iG < i11) {
                    iG = C2412e.G(bArr, iG, bVar);
                    int i15 = bVar.f21272a;
                    int i16 = i15 >>> 3;
                    int i17 = i15 & 7;
                    if (i16 != i13) {
                        if (i16 == 3) {
                            if (eVarB != null) {
                                iG = C2412e.n(b0.f21257c.a(eVarB.f21205c.getClass()), bArr, iG, i11, bVar);
                                c2428v2.o(eVarB.f21206d, bVar.f21274c);
                            } else if (i17 == 2) {
                                iG = C2412e.b(bArr, iG, bVar);
                                abstractC2416i = (AbstractC2416i) bVar.f21274c;
                            } else if (i15 == 12) {
                                break;
                            } else {
                                iG = C2412e.M(i15, bArr, iG, i11, bVar);
                            }
                        } else {
                            if (i15 == 12) {
                                break;
                                break;
                            }
                            iG = C2412e.M(i15, bArr, iG, i11, bVar);
                        }
                    } else if (i17 == 0) {
                        iG = C2412e.G(bArr, iG, bVar);
                        i14 = bVar.f21272a;
                        eVarB = rVar.b(c2424q, q10, i14);
                    } else {
                        if (i15 == 12) {
                            break;
                            break;
                        }
                        iG = C2412e.M(i15, bArr, iG, i11, bVar);
                    }
                    i13 = 2;
                }
                if (abstractC2416i != null) {
                    m0Var.e((i14 << 3) | 2, abstractC2416i);
                }
                v10 = this;
                iE = iG;
            } else if ((i12 & 7) == 2) {
                GeneratedMessageLite.e eVarB2 = rVar.b(c2424q, q10, i12 >>> 3);
                if (eVarB2 != null) {
                    iE = C2412e.n(b0.f21257c.a(eVarB2.f21205c.getClass()), bArr, iG, i11, bVar);
                    c2428v2.o(eVarB2.f21206d, bVar.f21274c);
                } else {
                    iE = C2412e.E(i12, bArr, iG, i11, m0Var, bVar);
                }
                eVarB = eVarB2;
            } else {
                iE = C2412e.M(i12, bArr, iG, i11, bVar);
            }
        }
        if (iE != i11) {
            throw A.f();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void g(T t10, Writer writer) {
        Iterator itL = this.f21252d.c(t10).l();
        while (itL.hasNext()) {
            Map.Entry entry = (Map.Entry) itL.next();
            C2428v.b bVar = (C2428v.b) entry.getKey();
            if (bVar.i() != WireFormat$JavaType.MESSAGE || bVar.g() || bVar.isPacked()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof B.a) {
                ((C2420m) writer).m(bVar.getNumber(), ((B.a) entry).f21163a.getValue().b());
            } else {
                ((C2420m) writer).m(bVar.getNumber(), entry.getValue());
            }
        }
        l0<?, ?> l0Var = this.f21250b;
        l0Var.q(l0Var.g(t10), writer);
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
    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final int h(AbstractC2408a abstractC2408a) {
        l0<?, ?> l0Var = this.f21250b;
        int i10 = l0Var.i(l0Var.g(abstractC2408a));
        if (!this.f21251c) {
            return i10;
        }
        h0<T, Object> h0Var = this.f21252d.c(abstractC2408a).f21394a;
        int i11 = h0Var.f21288b;
        int iG = 0;
        for (int i12 = 0; i12 < i11; i12++) {
            iG += C2428v.g(h0Var.c(i12));
        }
        Iterator<T> it = h0Var.d().iterator();
        while (it.hasNext()) {
            iG += C2428v.g((Map.Entry) it.next());
        }
        return i10 + iG;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void i(Object obj, C2418k c2418k, C2424q c2424q) {
        l0<?, ?> l0Var = this.f21250b;
        m0 m0VarF = l0Var.f(obj);
        r<?> rVar = this.f21252d;
        C2428v<T> c2428vD = rVar.d(obj);
        while (c2418k.b() != Integer.MAX_VALUE && l(c2418k, c2424q, rVar, c2428vD, l0Var, m0VarF)) {
            try {
            } finally {
                l0Var.n(obj, m0VarF);
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final boolean j(GeneratedMessageLite generatedMessageLite, Object obj) {
        l0<?, ?> l0Var = this.f21250b;
        if (!l0Var.g(generatedMessageLite).equals(l0Var.g(obj))) {
            return false;
        }
        if (!this.f21251c) {
            return true;
        }
        r<?> rVar = this.f21252d;
        return rVar.c(generatedMessageLite).equals(rVar.c(obj));
    }

    public final boolean l(C2418k c2418k, C2424q c2424q, r rVar, C2428v c2428v, l0 l0Var, Object obj) throws A {
        int i10 = c2418k.f21340b;
        Q q10 = this.f21249a;
        if (i10 != 11) {
            if ((i10 & 7) != 2) {
                return c2418k.z();
            }
            GeneratedMessageLite.e eVarB = rVar.b(c2424q, q10, i10 >>> 3);
            if (eVarB == null) {
                return l0Var.l(0, c2418k, obj);
            }
            rVar.h(c2418k, eVarB, c2424q, c2428v);
            return true;
        }
        GeneratedMessageLite.e eVarB2 = null;
        AbstractC2416i abstractC2416iF = null;
        int iY = 0;
        while (c2418k.b() != Integer.MAX_VALUE) {
            int i11 = c2418k.f21340b;
            if (i11 != 16) {
                if (i11 != 26) {
                    if (i11 == 12 || !c2418k.z()) {
                        break;
                    }
                } else if (eVarB2 != null) {
                    rVar.h(c2418k, eVarB2, c2424q, c2428v);
                } else {
                    abstractC2416iF = c2418k.f();
                }
            } else {
                c2418k.y(0);
                iY = c2418k.f21339a.y();
                eVarB2 = rVar.b(c2424q, q10, iY);
            }
        }
        if (c2418k.f21340b != 12) {
            throw new A("Protocol message end-group tag did not match expected tag.");
        }
        if (abstractC2416iF != null) {
            if (eVarB2 != null) {
                rVar.i(abstractC2416iF, eVarB2, c2424q, c2428v);
            } else {
                l0Var.d(obj, iY, abstractC2416iF);
            }
        }
        return true;
    }
}
