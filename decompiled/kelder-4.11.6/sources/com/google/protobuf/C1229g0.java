package com.google.protobuf;

import java.nio.charset.Charset;

/* renamed from: com.google.protobuf.g0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1229g0 {

    /* renamed from: b, reason: collision with root package name */
    public static final C f8347b = new C(1);

    /* renamed from: a, reason: collision with root package name */
    public final Object f8348a;

    public C1229g0(AbstractC1251s abstractC1251s) {
        V.a(abstractC1251s, "output");
        this.f8348a = abstractC1251s;
        abstractC1251s.f8411c = this;
    }

    public void a(int i5, Object obj, A0 a02) {
        AbstractC1251s abstractC1251s = (AbstractC1251s) this.f8348a;
        abstractC1251s.W(i5, 3);
        a02.f((InterfaceC1245o0) obj, abstractC1251s.f8411c);
        abstractC1251s.W(i5, 4);
    }

    public C1229g0() {
        InterfaceC1241m0 interfaceC1241m0;
        try {
            interfaceC1241m0 = (InterfaceC1241m0) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            interfaceC1241m0 = f8347b;
        }
        InterfaceC1241m0[] interfaceC1241m0Arr = {C.f8250b, interfaceC1241m0};
        C1227f0 c1227f0 = new C1227f0();
        c1227f0.f8345a = interfaceC1241m0Arr;
        Charset charset = V.f8300a;
        this.f8348a = c1227f0;
    }
}
