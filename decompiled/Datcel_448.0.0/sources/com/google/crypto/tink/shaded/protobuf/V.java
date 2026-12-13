package com.google.crypto.tink.shaded.protobuf;

import androidx.datastore.preferences.protobuf.C0376l;

/* loaded from: classes.dex */
public final class V implements d0 {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0585a f10833a;

    /* renamed from: b, reason: collision with root package name */
    public final h0 f10834b;

    /* renamed from: c, reason: collision with root package name */
    public final C0601q f10835c;

    public V(h0 h0Var, C0601q c0601q, AbstractC0585a abstractC0585a) {
        this.f10834b = h0Var;
        c0601q.getClass();
        this.f10835c = c0601q;
        this.f10833a = abstractC0585a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final void a(Object obj, Object obj2) {
        e0.x(this.f10834b, obj, obj2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final void b(Object obj) {
        this.f10834b.getClass();
        ((AbstractC0607x) obj).unknownFields.f10866e = false;
        this.f10835c.getClass();
        U4.e.n(obj);
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final boolean c(Object obj) {
        this.f10835c.getClass();
        U4.e.n(obj);
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final int d(AbstractC0607x abstractC0607x) {
        this.f10834b.getClass();
        g0 g0Var = abstractC0607x.unknownFields;
        int i9 = g0Var.f10865d;
        if (i9 != -1) {
            return i9;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < g0Var.f10862a; i11++) {
            int i12 = g0Var.f10863b[i11] >>> 3;
            i10 += C0596l.Q(3, (AbstractC0593i) g0Var.f10864c[i11]) + C0596l.Y(i12) + C0596l.X(2) + (C0596l.X(1) * 2);
        }
        g0Var.f10865d = i10;
        return i10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final void e(Object obj, byte[] bArr, int i9, int i10, C0588d c0588d) {
        AbstractC0607x abstractC0607x = (AbstractC0607x) obj;
        if (abstractC0607x.unknownFields == g0.f10861f) {
            abstractC0607x.unknownFields = g0.c();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final boolean f(AbstractC0607x abstractC0607x, AbstractC0607x abstractC0607x2) {
        this.f10834b.getClass();
        return abstractC0607x.unknownFields.equals(abstractC0607x2.unknownFields);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final void g(Object obj, M m) {
        this.f10835c.getClass();
        U4.e.n(obj);
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final int h(AbstractC0607x abstractC0607x) {
        this.f10834b.getClass();
        return abstractC0607x.unknownFields.hashCode();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final void i(Object obj, C0376l c0376l, C0600p c0600p) {
        this.f10834b.getClass();
        h0.a(obj);
        this.f10835c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final Object newInstance() {
        AbstractC0585a abstractC0585a = this.f10833a;
        return abstractC0585a instanceof AbstractC0607x ? ((AbstractC0607x) abstractC0585a).q() : abstractC0585a.d().c();
    }
}
