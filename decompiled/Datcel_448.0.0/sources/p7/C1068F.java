package p7;

import f0.C0712b;
import f0.C0714d;
import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: p7.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1068F extends B7.i implements I7.p {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f14995a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0714d f14996b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f14997c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1068F(C0714d c0714d, long j9, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.f14996b = c0714d;
        this.f14997c = j9;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        C1068F c1068f = new C1068F(this.f14996b, this.f14997c, interfaceC1572f);
        c1068f.f14995a = obj;
        return c1068f;
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        C1068F c1068f = (C1068F) create((C0712b) obj, (InterfaceC1572f) obj2);
        C1502k c1502k = C1502k.f17666a;
        c1068f.invokeSuspend(c1502k);
        return c1502k;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        C0712b c0712b = (C0712b) this.f14995a;
        A7.a aVar = A7.a.f168a;
        p8.a.B(obj);
        c0712b.d(this.f14996b, new Long(this.f14997c));
        return C1502k.f17666a;
    }
}
