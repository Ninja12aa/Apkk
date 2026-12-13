package c0;

import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: c0.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0506o extends B7.i implements I7.p {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f9669a;

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        C0506o c0506o = new C0506o(2, interfaceC1572f);
        c0506o.f9669a = obj;
        return c0506o;
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0506o) create((AbstractC0495h0) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        A7.a aVar = A7.a.f168a;
        p8.a.B(obj);
        return Boolean.valueOf(!(((AbstractC0495h0) this.f9669a) instanceof C0478Y));
    }
}
