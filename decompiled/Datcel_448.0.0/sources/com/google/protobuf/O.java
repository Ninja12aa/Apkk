package com.google.protobuf;

import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class O {

    /* renamed from: b, reason: collision with root package name */
    public static final C0636t f11310b = new C0636t(1);

    /* renamed from: a, reason: collision with root package name */
    public final Object f11311a;

    public O(C0627j c0627j) {
        Charset charset = D.f11274a;
        if (c0627j == null) {
            throw new NullPointerException("output");
        }
        this.f11311a = c0627j;
        c0627j.f11364c = this;
    }

    public void a(int i9, Object obj, InterfaceC0622e0 interfaceC0622e0) {
        C0627j c0627j = (C0627j) this.f11311a;
        c0627j.L(i9, 3);
        interfaceC0622e0.e((AbstractC0613a) obj, c0627j.f11364c);
        c0627j.L(i9, 4);
    }

    public void b(int i9, Object obj, InterfaceC0622e0 interfaceC0622e0) {
        AbstractC0613a abstractC0613a = (AbstractC0613a) obj;
        C0627j c0627j = (C0627j) this.f11311a;
        c0627j.L(i9, 2);
        c0627j.M(abstractC0613a.a(interfaceC0622e0));
        interfaceC0622e0.e(abstractC0613a, c0627j.f11364c);
    }

    public O() {
        U u6;
        try {
            u6 = (U) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            u6 = f11310b;
        }
        U[] uArr = {C0636t.f11396b, u6};
        N n2 = new N();
        n2.f11309a = uArr;
        Charset charset = D.f11274a;
        this.f11311a = n2;
    }
}
