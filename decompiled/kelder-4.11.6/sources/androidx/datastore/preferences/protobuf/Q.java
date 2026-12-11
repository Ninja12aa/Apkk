package androidx.datastore.preferences.protobuf;

/* loaded from: classes.dex */
public final class Q implements Y {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0641y f5686a;

    /* renamed from: b, reason: collision with root package name */
    public final g0 f5687b;

    /* renamed from: c, reason: collision with root package name */
    public final r f5688c;

    public Q(g0 g0Var, r rVar, AbstractC0641y abstractC0641y) {
        this.f5687b = g0Var;
        rVar.getClass();
        this.f5688c = rVar;
        this.f5686a = abstractC0641y;
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public final void a(Object obj, Object obj2) {
        Z.k(this.f5687b, obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public final void b(Object obj) {
        this.f5687b.getClass();
        f0 f0Var = ((AbstractC0641y) obj).unknownFields;
        if (f0Var.f5735e) {
            f0Var.f5735e = false;
        }
        this.f5688c.getClass();
        android.support.v4.media.session.a.s(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public final boolean c(Object obj) {
        this.f5688c.getClass();
        android.support.v4.media.session.a.s(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public final AbstractC0641y d() {
        AbstractC0641y abstractC0641y = this.f5686a;
        return abstractC0641y != null ? abstractC0641y.i() : ((AbstractC0639w) abstractC0641y.c(5)).e();
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public final void e(Object obj, H h6) {
        this.f5688c.getClass();
        android.support.v4.media.session.a.s(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public final int f(AbstractC0641y abstractC0641y) {
        this.f5687b.getClass();
        return abstractC0641y.unknownFields.hashCode();
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public final boolean g(AbstractC0641y abstractC0641y, AbstractC0641y abstractC0641y2) {
        this.f5687b.getClass();
        return abstractC0641y.unknownFields.equals(abstractC0641y2.unknownFields);
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public final void h(Object obj, C0630m c0630m, C0634q c0634q) {
        this.f5687b.getClass();
        g0.a(obj);
        this.f5688c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public final int i(AbstractC0641y abstractC0641y) {
        this.f5687b.getClass();
        f0 f0Var = abstractC0641y.unknownFields;
        int i5 = f0Var.f5734d;
        if (i5 != -1) {
            return i5;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < f0Var.f5731a; i7++) {
            int i8 = f0Var.f5732b[i7] >>> 3;
            i6 += C0632o.g(3, (AbstractC0626i) f0Var.f5733c[i7]) + C0632o.j(i8) + C0632o.i(2) + (C0632o.i(1) * 2);
        }
        f0Var.f5734d = i6;
        return i6;
    }
}
