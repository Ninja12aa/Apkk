package com.google.crypto.tink.shaded.protobuf;

import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class M {

    /* renamed from: b, reason: collision with root package name */
    public static final C0604u f10812b = new C0604u(1);

    /* renamed from: a, reason: collision with root package name */
    public final Object f10813a;

    public M(C0596l c0596l) {
        B.a(c0596l, "output");
        this.f10813a = c0596l;
        c0596l.f10891c = this;
    }

    public void a(int i9, AbstractC0593i abstractC0593i) {
        C0596l c0596l = (C0596l) this.f10813a;
        c0596l.h0(i9, 2);
        c0596l.i0(abstractC0593i.size());
        C0592h c0592h = (C0592h) abstractC0593i;
        c0596l.b0(c0592h.f10867d, c0592h.z(), c0592h.size());
    }

    public void b(int i9, Object obj, d0 d0Var) {
        C0596l c0596l = (C0596l) this.f10813a;
        c0596l.h0(i9, 3);
        d0Var.g((AbstractC0585a) obj, c0596l.f10891c);
        c0596l.h0(i9, 4);
    }

    public void c(int i9, Object obj, d0 d0Var) {
        AbstractC0585a abstractC0585a = (AbstractC0585a) obj;
        C0596l c0596l = (C0596l) this.f10813a;
        c0596l.h0(i9, 2);
        c0596l.i0(abstractC0585a.b(d0Var));
        d0Var.g(abstractC0585a, c0596l.f10891c);
    }

    public M() {
        Q q4;
        try {
            q4 = (Q) Class.forName("com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            q4 = f10812b;
        }
        Q[] qArr = {C0604u.f10916b, q4};
        L l = new L();
        l.f10811a = qArr;
        Charset charset = B.f10792a;
        this.f10813a = l;
    }
}
