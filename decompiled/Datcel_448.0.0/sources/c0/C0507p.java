package c0;

import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: c0.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0507p extends B7.i implements I7.p {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f9670a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC0495h0 f9671b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0507p(AbstractC0495h0 abstractC0495h0, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.f9671b = abstractC0495h0;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        C0507p c0507p = new C0507p(this.f9671b, interfaceC1572f);
        c0507p.f9670a = obj;
        return c0507p;
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0507p) create((AbstractC0495h0) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        A7.a aVar = A7.a.f168a;
        p8.a.B(obj);
        AbstractC0495h0 abstractC0495h0 = (AbstractC0495h0) this.f9670a;
        return Boolean.valueOf((abstractC0495h0 instanceof C0484c) && abstractC0495h0.f9634a <= this.f9671b.f9634a);
    }
}
