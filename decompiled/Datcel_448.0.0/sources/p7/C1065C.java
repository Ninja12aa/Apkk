package p7;

import f0.C0712b;
import f0.C0714d;
import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: p7.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1065C extends B7.i implements I7.p {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f14984a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0714d f14985b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ double f14986c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1065C(C0714d c0714d, double d4, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.f14985b = c0714d;
        this.f14986c = d4;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        C1065C c1065c = new C1065C(this.f14985b, this.f14986c, interfaceC1572f);
        c1065c.f14984a = obj;
        return c1065c;
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        C1065C c1065c = (C1065C) create((C0712b) obj, (InterfaceC1572f) obj2);
        C1502k c1502k = C1502k.f17666a;
        c1065c.invokeSuspend(c1502k);
        return c1502k;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        C0712b c0712b = (C0712b) this.f14984a;
        A7.a aVar = A7.a.f168a;
        p8.a.B(obj);
        c0712b.d(this.f14985b, new Double(this.f14986c));
        return C1502k.f17666a;
    }
}
