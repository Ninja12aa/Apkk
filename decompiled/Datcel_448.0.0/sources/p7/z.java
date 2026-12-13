package p7;

import f0.C0712b;
import f0.C0714d;
import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class z extends B7.i implements I7.p {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f15099a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0714d f15100b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f15101c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(C0714d c0714d, boolean z8, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.f15100b = c0714d;
        this.f15101c = z8;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        z zVar = new z(this.f15100b, this.f15101c, interfaceC1572f);
        zVar.f15099a = obj;
        return zVar;
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        z zVar = (z) create((C0712b) obj, (InterfaceC1572f) obj2);
        C1502k c1502k = C1502k.f17666a;
        zVar.invokeSuspend(c1502k);
        return c1502k;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        C0712b c0712b = (C0712b) this.f15099a;
        A7.a aVar = A7.a.f168a;
        p8.a.B(obj);
        c0712b.d(this.f15100b, Boolean.valueOf(this.f15101c));
        return C1502k.f17666a;
    }
}
