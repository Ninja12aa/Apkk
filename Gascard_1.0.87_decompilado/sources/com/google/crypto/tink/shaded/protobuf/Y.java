package com.google.crypto.tink.shaded.protobuf;

import B.AbstractC0025m0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Y implements h0 {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0873a f6995a;

    /* renamed from: b, reason: collision with root package name */
    public final k0 f6996b;

    /* renamed from: c, reason: collision with root package name */
    public final C0889q f6997c;

    public Y(k0 k0Var, C0889q c0889q, AbstractC0873a abstractC0873a) {
        this.f6996b = k0Var;
        c0889q.getClass();
        this.f6997c = c0889q;
        this.f6995a = abstractC0873a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h0
    public final void a(Object obj, Object obj2) {
        i0.w(this.f6996b, obj, obj2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h0
    public final void b(Object obj) {
        ((m0) this.f6996b).getClass();
        ((A) obj).unknownFields.f7053e = false;
        this.f6997c.getClass();
        AbstractC0025m0.x(obj);
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h0
    public final boolean c(Object obj) {
        this.f6997c.getClass();
        AbstractC0025m0.x(obj);
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h0
    public final Object d() {
        AbstractC0873a abstractC0873a = this.f6995a;
        if (abstractC0873a instanceof A) {
            return ((A) abstractC0873a).q();
        }
        return abstractC0873a.d().c();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h0
    public final int e(A a6) {
        ((m0) this.f6996b).getClass();
        l0 l0Var = a6.unknownFields;
        int i6 = l0Var.f7052d;
        if (i6 != -1) {
            return i6;
        }
        int i7 = 0;
        for (int i8 = 0; i8 < l0Var.f7049a; i8++) {
            int i9 = l0Var.f7050b[i8] >>> 3;
            i7 += C0884l.a(3, (AbstractC0880h) l0Var.f7051c[i8]) + C0884l.i(i9) + C0884l.h(2) + (C0884l.h(1) * 2);
        }
        l0Var.f7052d = i7;
        return i7;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h0
    public final void f(Object obj, C0883k c0883k, C0888p c0888p) {
        this.f6996b.a(obj);
        this.f6997c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h0
    public final boolean g(A a6, A a7) {
        m0 m0Var = (m0) this.f6996b;
        m0Var.getClass();
        l0 l0Var = a6.unknownFields;
        m0Var.getClass();
        if (!l0Var.equals(a7.unknownFields)) {
            return false;
        }
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h0
    public final void h(Object obj, P p6) {
        this.f6997c.getClass();
        AbstractC0025m0.x(obj);
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h0
    public final void i(Object obj, byte[] bArr, int i6, int i7, com.google.android.gms.internal.auth.D d6) {
        A a6 = (A) obj;
        if (a6.unknownFields == l0.f7048f) {
            a6.unknownFields = l0.c();
        }
        throw AbstractC0025m0.f(obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h0
    public final int j(A a6) {
        ((m0) this.f6996b).getClass();
        return a6.unknownFields.hashCode();
    }
}
