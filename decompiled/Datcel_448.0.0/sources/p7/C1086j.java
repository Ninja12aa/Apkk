package p7;

import f0.C0712b;
import f0.C0714d;
import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: p7.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1086j extends B7.i implements I7.p {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f15038a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0714d f15039b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f15040c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1086j(C0714d c0714d, String str, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.f15039b = c0714d;
        this.f15040c = str;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        C1086j c1086j = new C1086j(this.f15039b, this.f15040c, interfaceC1572f);
        c1086j.f15038a = obj;
        return c1086j;
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        C1086j c1086j = (C1086j) create((C0712b) obj, (InterfaceC1572f) obj2);
        C1502k c1502k = C1502k.f17666a;
        c1086j.invokeSuspend(c1502k);
        return c1502k;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        C0712b c0712b = (C0712b) this.f15038a;
        A7.a aVar = A7.a.f168a;
        p8.a.B(obj);
        c0712b.d(this.f15039b, this.f15040c);
        return C1502k.f17666a;
    }
}
