package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: UnknownFieldSetLiteSchema.java */
/* JADX INFO: loaded from: classes.dex */
public class o0 extends m0<n0, n0> {
    @Override // androidx.datastore.preferences.protobuf.m0
    public final void a(n0 n0Var, int i10, int i11) {
        n0Var.e((i10 << 3) | 5, Integer.valueOf(i11));
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public final void b(int i10, long j10, Object obj) {
        ((n0) obj).e((i10 << 3) | 1, Long.valueOf(j10));
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public final void c(int i10, Object obj, Object obj2) {
        ((n0) obj).e((i10 << 3) | 3, (n0) obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public final void d(n0 n0Var, int i10, AbstractC1447i abstractC1447i) {
        n0Var.e((i10 << 3) | 2, abstractC1447i);
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public final void e(int i10, long j10, Object obj) {
        ((n0) obj).e(i10 << 3, Long.valueOf(j10));
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public final n0 f(Object obj) {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        n0 n0Var = generatedMessageLite.unknownFields;
        if (n0Var != n0.f14788f) {
            return n0Var;
        }
        n0 n0VarD = n0.d();
        generatedMessageLite.unknownFields = n0VarD;
        return n0VarD;
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public final n0 g(Object obj) {
        return ((GeneratedMessageLite) obj).unknownFields;
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public final int h(n0 n0Var) {
        return n0Var.b();
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public final int i(n0 n0Var) {
        n0 n0Var2 = n0Var;
        int i10 = n0Var2.f14792d;
        if (i10 != -1) {
            return i10;
        }
        int iC = 0;
        for (int i11 = 0; i11 < n0Var2.f14789a; i11++) {
            int i12 = n0Var2.f14790b[i11] >>> 3;
            iC += AbstractC1450l.c(3, (AbstractC1447i) n0Var2.f14791c[i11]) + AbstractC1450l.w(2, i12) + (AbstractC1450l.v(1) * 2);
        }
        n0Var2.f14792d = iC;
        return iC;
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public final void j(Object obj) {
        n0 n0Var = ((GeneratedMessageLite) obj).unknownFields;
        if (n0Var.f14793e) {
            n0Var.f14793e = false;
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
    @Override // androidx.datastore.preferences.protobuf.m0
    public final n0 k(Object obj, Object obj2) {
        n0 n0Var = (n0) obj;
        n0 n0Var2 = (n0) obj2;
        n0 n0Var3 = n0.f14788f;
        if (n0Var3.equals(n0Var2)) {
            return n0Var;
        }
        if (n0Var3.equals(n0Var)) {
            return n0.c(n0Var, n0Var2);
        }
        n0Var.getClass();
        if (n0Var2.equals(n0Var3)) {
            return n0Var;
        }
        if (!n0Var.f14793e) {
            throw new UnsupportedOperationException();
        }
        int i10 = n0Var.f14789a + n0Var2.f14789a;
        n0Var.a(i10);
        System.arraycopy(n0Var2.f14790b, 0, n0Var.f14790b, n0Var.f14789a, n0Var2.f14789a);
        System.arraycopy(n0Var2.f14791c, 0, n0Var.f14791c, n0Var.f14789a, n0Var2.f14789a);
        n0Var.f14789a = i10;
        return n0Var;
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public final n0 m() {
        return n0.d();
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public final void n(Object obj, n0 n0Var) {
        ((GeneratedMessageLite) obj).unknownFields = n0Var;
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public final void o(Object obj, n0 n0Var) {
        ((GeneratedMessageLite) obj).unknownFields = n0Var;
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public final n0 p(Object obj) {
        n0 n0Var = (n0) obj;
        if (n0Var.f14793e) {
            n0Var.f14793e = false;
        }
        return n0Var;
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public final void q(n0 n0Var, Writer writer) {
        n0 n0Var2 = n0Var;
        n0Var2.getClass();
        C1451m c1451m = (C1451m) writer;
        c1451m.getClass();
        if (Writer.FieldOrder.ASCENDING == Writer.FieldOrder.DESCENDING) {
            for (int i10 = n0Var2.f14789a - 1; i10 >= 0; i10--) {
                c1451m.m(n0Var2.f14790b[i10] >>> 3, n0Var2.f14791c[i10]);
            }
            return;
        }
        for (int i11 = 0; i11 < n0Var2.f14789a; i11++) {
            c1451m.m(n0Var2.f14790b[i11] >>> 3, n0Var2.f14791c[i11]);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public final void r(n0 n0Var, Writer writer) {
        n0Var.f(writer);
    }
}
