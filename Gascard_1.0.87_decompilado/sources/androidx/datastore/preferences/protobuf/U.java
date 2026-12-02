package androidx.datastore.preferences.protobuf;

import B.AbstractC0025m0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class U implements c0 {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0678a f5868a;

    /* renamed from: b, reason: collision with root package name */
    public final i0 f5869b;

    /* renamed from: c, reason: collision with root package name */
    public final C0694q f5870c;

    public U(i0 i0Var, C0694q c0694q, AbstractC0678a abstractC0678a) {
        this.f5869b = i0Var;
        c0694q.getClass();
        this.f5870c = c0694q;
        this.f5868a = abstractC0678a;
    }

    @Override // androidx.datastore.preferences.protobuf.c0
    public final void a(Object obj, Object obj2) {
        d0.k(this.f5869b, obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.c0
    public final void b(Object obj) {
        ((k0) this.f5869b).getClass();
        j0 j0Var = ((B) obj).unknownFields;
        if (j0Var.f5935e) {
            j0Var.f5935e = false;
        }
        this.f5870c.getClass();
        AbstractC0025m0.x(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.c0
    public final boolean c(Object obj) {
        this.f5870c.getClass();
        AbstractC0025m0.x(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.c0
    public final B d() {
        AbstractC0678a abstractC0678a = this.f5868a;
        if (abstractC0678a instanceof B) {
            return ((B) abstractC0678a).i();
        }
        return ((AbstractC0701y) ((B) abstractC0678a).c(A.NEW_BUILDER)).b();
    }

    @Override // androidx.datastore.preferences.protobuf.c0
    public final void e(Object obj, K k6) {
        this.f5870c.getClass();
        AbstractC0025m0.x(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.c0
    public final int f(B b6) {
        ((k0) this.f5869b).getClass();
        return b6.unknownFields.hashCode();
    }

    @Override // androidx.datastore.preferences.protobuf.c0
    public final boolean g(B b6, B b7) {
        k0 k0Var = (k0) this.f5869b;
        k0Var.getClass();
        j0 j0Var = b6.unknownFields;
        k0Var.getClass();
        if (!j0Var.equals(b7.unknownFields)) {
            return false;
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.c0
    public final void h(Object obj, C0689l c0689l, C0693p c0693p) {
        this.f5869b.a(obj);
        this.f5870c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // androidx.datastore.preferences.protobuf.c0
    public final int i(B b6) {
        ((k0) this.f5869b).getClass();
        j0 j0Var = b6.unknownFields;
        int i6 = j0Var.f5934d;
        if (i6 != -1) {
            return i6;
        }
        int i7 = 0;
        for (int i8 = 0; i8 < j0Var.f5931a; i8++) {
            int i9 = j0Var.f5932b[i8] >>> 3;
            i7 += C0691n.g(3, (C0684g) j0Var.f5933c[i8]) + C0691n.j(i9) + C0691n.i(2) + (C0691n.i(1) * 2);
        }
        j0Var.f5934d = i7;
        return i7;
    }
}
