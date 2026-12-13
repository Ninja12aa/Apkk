package androidx.datastore.preferences.protobuf;

/* loaded from: classes.dex */
public final class P implements X {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0387x f8904a;

    /* renamed from: b, reason: collision with root package name */
    public final f0 f8905b;

    /* renamed from: c, reason: collision with root package name */
    public final C0381q f8906c;

    public P(f0 f0Var, C0381q c0381q, AbstractC0387x abstractC0387x) {
        this.f8905b = f0Var;
        c0381q.getClass();
        this.f8906c = c0381q;
        this.f8904a = abstractC0387x;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final void a(Object obj, Object obj2) {
        Y.k(this.f8905b, obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final void b(Object obj) {
        this.f8905b.getClass();
        e0 e0Var = ((AbstractC0387x) obj).unknownFields;
        if (e0Var.f8951e) {
            e0Var.f8951e = false;
        }
        this.f8906c.getClass();
        U4.e.n(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final boolean c(Object obj) {
        this.f8906c.getClass();
        U4.e.n(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final void d(Object obj, G g2) {
        this.f8906c.getClass();
        U4.e.n(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final int e(AbstractC0387x abstractC0387x) {
        this.f8905b.getClass();
        return abstractC0387x.unknownFields.hashCode();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final boolean f(AbstractC0387x abstractC0387x, AbstractC0387x abstractC0387x2) {
        this.f8905b.getClass();
        return abstractC0387x.unknownFields.equals(abstractC0387x2.unknownFields);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final void g(Object obj, C0376l c0376l, C0380p c0380p) {
        this.f8905b.getClass();
        f0.a(obj);
        this.f8906c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final int h(AbstractC0387x abstractC0387x) {
        this.f8905b.getClass();
        e0 e0Var = abstractC0387x.unknownFields;
        int i9 = e0Var.f8950d;
        if (i9 != -1) {
            return i9;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < e0Var.f8947a; i11++) {
            int i12 = e0Var.f8948b[i11] >>> 3;
            i10 += C0378n.J(3, (AbstractC0373i) e0Var.f8949c[i11]) + C0378n.M(i12) + C0378n.L(2) + (C0378n.L(1) * 2);
        }
        e0Var.f8950d = i10;
        return i10;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final AbstractC0387x newInstance() {
        AbstractC0387x abstractC0387x = this.f8904a;
        return abstractC0387x != null ? abstractC0387x.i() : ((AbstractC0385v) abstractC0387x.c(5)).b();
    }
}
