package c0;

import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: c0.f0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0491f0 extends B7.i implements I7.p {
    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        return new C0491f0(2, interfaceC1572f);
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        C0491f0 c0491f0 = (C0491f0) create((T7.e) obj, (InterfaceC1572f) obj2);
        C1502k c1502k = C1502k.f17666a;
        c0491f0.invokeSuspend(c1502k);
        return c1502k;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        A7.a aVar = A7.a.f168a;
        p8.a.B(obj);
        return C1502k.f17666a;
    }
}
