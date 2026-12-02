package com.google.crypto.tink.shaded.protobuf;

import java.nio.charset.Charset;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class P {

    /* renamed from: b, reason: collision with root package name */
    public static final C0894w f6973b = new C0894w(1);

    /* renamed from: a, reason: collision with root package name */
    public final Object f6974a;

    public P(C0884l c0884l) {
        F.a("output", c0884l);
        this.f6974a = c0884l;
        c0884l.f7044a = this;
    }

    public void a(int i6, boolean z3) {
        C0884l c0884l = (C0884l) this.f6974a;
        c0884l.r(i6, 0);
        c0884l.k(z3 ? (byte) 1 : (byte) 0);
    }

    public void b(int i6, AbstractC0880h abstractC0880h) {
        C0884l c0884l = (C0884l) this.f6974a;
        c0884l.r(i6, 2);
        c0884l.s(abstractC0880h.size());
        C0879g c0879g = (C0879g) abstractC0880h;
        c0884l.l(c0879g.f7012Q, c0879g.i(), c0879g.size());
    }

    public void c(int i6, double d6) {
        C0884l c0884l = (C0884l) this.f6974a;
        c0884l.getClass();
        c0884l.o(Double.doubleToRawLongBits(d6), i6);
    }

    public void d(int i6, int i7) {
        C0884l c0884l = (C0884l) this.f6974a;
        c0884l.r(i6, 0);
        c0884l.q(i7);
    }

    public void e(int i6, int i7) {
        ((C0884l) this.f6974a).m(i6, i7);
    }

    public void f(long j, int i6) {
        ((C0884l) this.f6974a).o(j, i6);
    }

    public void g(float f2, int i6) {
        C0884l c0884l = (C0884l) this.f6974a;
        c0884l.getClass();
        c0884l.m(i6, Float.floatToRawIntBits(f2));
    }

    public void h(int i6, Object obj, h0 h0Var) {
        C0884l c0884l = (C0884l) this.f6974a;
        c0884l.r(i6, 3);
        h0Var.h((AbstractC0873a) obj, c0884l.f7044a);
        c0884l.r(i6, 4);
    }

    public void i(int i6, int i7) {
        C0884l c0884l = (C0884l) this.f6974a;
        c0884l.r(i6, 0);
        c0884l.q(i7);
    }

    public void j(long j, int i6) {
        ((C0884l) this.f6974a).t(j, i6);
    }

    public void k(int i6, Object obj, h0 h0Var) {
        C0884l c0884l = (C0884l) this.f6974a;
        AbstractC0873a abstractC0873a = (AbstractC0873a) obj;
        c0884l.r(i6, 2);
        c0884l.s(abstractC0873a.b(h0Var));
        h0Var.h(abstractC0873a, c0884l.f7044a);
    }

    public void l(int i6, int i7) {
        ((C0884l) this.f6974a).m(i6, i7);
    }

    public void m(long j, int i6) {
        ((C0884l) this.f6974a).o(j, i6);
    }

    public void n(int i6, int i7) {
        C0884l c0884l = (C0884l) this.f6974a;
        c0884l.r(i6, 0);
        c0884l.s((i7 >> 31) ^ (i7 << 1));
    }

    public void o(long j, int i6) {
        ((C0884l) this.f6974a).t((j >> 63) ^ (j << 1), i6);
    }

    public void p(int i6, int i7) {
        C0884l c0884l = (C0884l) this.f6974a;
        c0884l.r(i6, 0);
        c0884l.s(i7);
    }

    public void q(long j, int i6) {
        ((C0884l) this.f6974a).t(j, i6);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.crypto.tink.shaded.protobuf.O, java.lang.Object] */
    public P() {
        U u6;
        try {
            u6 = (U) Class.forName("com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            u6 = f6973b;
        }
        U[] uArr = {C0894w.f7074b, u6};
        ?? obj = new Object();
        obj.f6972a = uArr;
        Charset charset = F.f6965a;
        this.f6974a = obj;
    }
}
