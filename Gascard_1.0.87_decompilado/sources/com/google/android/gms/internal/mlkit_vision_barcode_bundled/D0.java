package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class D0 {

    /* renamed from: c, reason: collision with root package name */
    public static final D0 f6711c = new D0();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f6713b = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final C0862u0 f6712a = new C0862u0(0);

    public final J0 a(Class cls) {
        C0826c0 c0826c0;
        J0 v6;
        Charset charset = AbstractC0851o0.f6879a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.f6713b;
            J0 j02 = (J0) concurrentHashMap.get(cls);
            if (j02 == null) {
                C0862u0 c0862u0 = this.f6712a;
                c0862u0.getClass();
                C0826c0 c0826c02 = K0.f6738a;
                AbstractC0837h0.class.isAssignableFrom(cls);
                F0 a6 = ((C0862u0) c0862u0.f6906a).a(cls);
                if ((a6.f6725d & 2) == 2) {
                    C0826c0 c0826c03 = K0.f6738a;
                    C0826c0 c0826c04 = Y.f6788a;
                    v6 = new B0(c0826c03, a6.f6722a);
                } else {
                    int i6 = C0.f6709a;
                    int i7 = AbstractC0860t0.f6902a;
                    C0826c0 c0826c05 = K0.f6738a;
                    if (a6.a() - 1 != 1) {
                        c0826c0 = Y.f6788a;
                    } else {
                        c0826c0 = null;
                    }
                    int i8 = AbstractC0866w0.f6913a;
                    v6 = A0.v(a6, c0826c05, c0826c0);
                }
                J0 j03 = (J0) concurrentHashMap.putIfAbsent(cls, v6);
                if (j03 == null) {
                    return v6;
                }
                return j03;
            }
            return j02;
        }
        throw new NullPointerException("messageType");
    }
}
