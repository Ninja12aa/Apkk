package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: UnknownFieldSetLiteSchema.java */
/* JADX INFO: loaded from: classes.dex */
public class n0 extends l0<m0, m0> {
    @Override // com.google.crypto.tink.shaded.protobuf.l0
    public final void a(m0 m0Var, int i10, int i11) {
        m0Var.e((i10 << 3) | 5, Integer.valueOf(i11));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l0
    public final void b(int i10, long j10, Object obj) {
        ((m0) obj).e((i10 << 3) | 1, Long.valueOf(j10));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l0
    public final void c(int i10, Object obj, Object obj2) {
        ((m0) obj).e((i10 << 3) | 3, (m0) obj2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l0
    public final void d(m0 m0Var, int i10, AbstractC2416i abstractC2416i) {
        m0Var.e((i10 << 3) | 2, abstractC2416i);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l0
    public final void e(int i10, long j10, Object obj) {
        ((m0) obj).e(i10 << 3, Long.valueOf(j10));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l0
    public final m0 f(Object obj) {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        m0 m0Var = generatedMessageLite.unknownFields;
        if (m0Var != m0.f21352f) {
            return m0Var;
        }
        m0 m0VarD = m0.d();
        generatedMessageLite.unknownFields = m0VarD;
        return m0VarD;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l0
    public final m0 g(Object obj) {
        return ((GeneratedMessageLite) obj).unknownFields;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l0
    public final int h(m0 m0Var) {
        return m0Var.b();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l0
    public final int i(m0 m0Var) {
        m0 m0Var2 = m0Var;
        int i10 = m0Var2.f21356d;
        if (i10 != -1) {
            return i10;
        }
        int iB = 0;
        for (int i11 = 0; i11 < m0Var2.f21353a; i11++) {
            int i12 = m0Var2.f21354b[i11] >>> 3;
            iB += AbstractC2419l.b(3, (AbstractC2416i) m0Var2.f21355c[i11]) + AbstractC2419l.v(2, i12) + (AbstractC2419l.u(1) * 2);
        }
        m0Var2.f21356d = iB;
        return iB;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l0
    public final void j(Object obj) {
        m0 m0Var = ((GeneratedMessageLite) obj).unknownFields;
        if (m0Var.f21357e) {
            m0Var.f21357e = false;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.crypto.tink.shaded.protobuf.l0
    public final m0 k(Object obj, Object obj2) {
        m0 m0Var = (m0) obj;
        m0 m0Var2 = (m0) obj2;
        m0 m0Var3 = m0.f21352f;
        if (m0Var3.equals(m0Var2)) {
            return m0Var;
        }
        if (m0Var3.equals(m0Var)) {
            return m0.c(m0Var, m0Var2);
        }
        m0Var.getClass();
        if (m0Var2.equals(m0Var3)) {
            return m0Var;
        }
        if (!m0Var.f21357e) {
            throw new UnsupportedOperationException();
        }
        int i10 = m0Var.f21353a + m0Var2.f21353a;
        m0Var.a(i10);
        System.arraycopy(m0Var2.f21354b, 0, m0Var.f21354b, m0Var.f21353a, m0Var2.f21353a);
        System.arraycopy(m0Var2.f21355c, 0, m0Var.f21355c, m0Var.f21353a, m0Var2.f21353a);
        m0Var.f21353a = i10;
        return m0Var;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l0
    public final m0 m() {
        return m0.d();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l0
    public final void n(Object obj, m0 m0Var) {
        ((GeneratedMessageLite) obj).unknownFields = m0Var;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l0
    public final void o(Object obj, m0 m0Var) {
        ((GeneratedMessageLite) obj).unknownFields = m0Var;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l0
    public final m0 p(Object obj) {
        m0 m0Var = (m0) obj;
        if (m0Var.f21357e) {
            m0Var.f21357e = false;
        }
        return m0Var;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l0
    public final void q(m0 m0Var, Writer writer) {
        m0 m0Var2 = m0Var;
        m0Var2.getClass();
        C2420m c2420m = (C2420m) writer;
        c2420m.getClass();
        if (Writer.FieldOrder.ASCENDING == Writer.FieldOrder.DESCENDING) {
            for (int i10 = m0Var2.f21353a - 1; i10 >= 0; i10--) {
                c2420m.m(m0Var2.f21354b[i10] >>> 3, m0Var2.f21355c[i10]);
            }
            return;
        }
        for (int i11 = 0; i11 < m0Var2.f21353a; i11++) {
            c2420m.m(m0Var2.f21354b[i11] >>> 3, m0Var2.f21355c[i11]);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l0
    public final void r(m0 m0Var, Writer writer) {
        m0Var.f(writer);
    }
}
