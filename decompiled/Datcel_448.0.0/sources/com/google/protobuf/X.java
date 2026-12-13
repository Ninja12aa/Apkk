package com.google.protobuf;

import com.google.crypto.tink.shaded.protobuf.C0588d;

/* loaded from: classes.dex */
public final class X implements InterfaceC0622e0 {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0639w f11330a;

    /* renamed from: b, reason: collision with root package name */
    public final n0 f11331b;

    /* renamed from: c, reason: collision with root package name */
    public final C0632o f11332c;

    public X(n0 n0Var, C0632o c0632o, AbstractC0639w abstractC0639w) {
        this.f11331b = n0Var;
        c0632o.getClass();
        this.f11332c = c0632o;
        this.f11330a = abstractC0639w;
    }

    @Override // com.google.protobuf.InterfaceC0622e0
    public final void a(Object obj, Object obj2) {
        f0.j(this.f11331b, obj, obj2);
    }

    @Override // com.google.protobuf.InterfaceC0622e0
    public final void b(Object obj) {
        this.f11331b.getClass();
        m0 m0Var = ((AbstractC0639w) obj).unknownFields;
        if (m0Var.f11379e) {
            m0Var.f11379e = false;
        }
        this.f11332c.getClass();
        U4.e.n(obj);
        throw null;
    }

    @Override // com.google.protobuf.InterfaceC0622e0
    public final boolean c(Object obj) {
        this.f11332c.getClass();
        U4.e.n(obj);
        throw null;
    }

    @Override // com.google.protobuf.InterfaceC0622e0
    public final int d(AbstractC0639w abstractC0639w) {
        this.f11331b.getClass();
        m0 m0Var = abstractC0639w.unknownFields;
        int i9 = m0Var.f11378d;
        if (i9 != -1) {
            return i9;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < m0Var.f11375a; i11++) {
            int i12 = m0Var.f11376b[i11] >>> 3;
            i10 += C0627j.v(3, (AbstractC0626i) m0Var.f11377c[i11]) + C0627j.A(i12) + C0627j.z(2) + (C0627j.z(1) * 2);
        }
        m0Var.f11378d = i10;
        return i10;
    }

    @Override // com.google.protobuf.InterfaceC0622e0
    public final void e(Object obj, O o8) {
        this.f11332c.getClass();
        U4.e.n(obj);
        throw null;
    }

    @Override // com.google.protobuf.InterfaceC0622e0
    public final boolean f(AbstractC0639w abstractC0639w, AbstractC0639w abstractC0639w2) {
        this.f11331b.getClass();
        return abstractC0639w.unknownFields.equals(abstractC0639w2.unknownFields);
    }

    @Override // com.google.protobuf.InterfaceC0622e0
    public final void g(Object obj, byte[] bArr, int i9, int i10, C0588d c0588d) {
        AbstractC0639w abstractC0639w = (AbstractC0639w) obj;
        if (abstractC0639w.unknownFields == m0.f11374f) {
            abstractC0639w.unknownFields = m0.c();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.protobuf.InterfaceC0622e0
    public final int h(AbstractC0639w abstractC0639w) {
        this.f11331b.getClass();
        return abstractC0639w.unknownFields.hashCode();
    }

    @Override // com.google.protobuf.InterfaceC0622e0
    public final AbstractC0639w newInstance() {
        AbstractC0639w abstractC0639w = this.f11330a;
        return abstractC0639w != null ? abstractC0639w.j() : ((AbstractC0637u) abstractC0639w.d(5)).b();
    }
}
