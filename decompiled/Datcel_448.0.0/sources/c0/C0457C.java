package c0;

import x7.C1496e;
import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: c0.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0457C extends B7.i implements I7.p {

    /* renamed from: a, reason: collision with root package name */
    public Throwable f9492a;

    /* renamed from: b, reason: collision with root package name */
    public int f9493b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ boolean f9494c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0468N f9495d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9496e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0457C(C0468N c0468n, int i9, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.f9495d = c0468n;
        this.f9496e = i9;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        C0457C c0457c = new C0457C(this.f9495d, this.f9496e, interfaceC1572f);
        c0457c.f9494c = ((Boolean) obj).booleanValue();
        return c0457c;
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((C0457C) create(bool, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        int i9;
        boolean z8;
        AbstractC0495h0 abstractC0495h0;
        boolean z9;
        A7.a aVar = A7.a.f168a;
        boolean z10 = this.f9493b;
        C0468N c0468n = this.f9495d;
        try {
        } catch (Throwable th2) {
            if (z10 != 0) {
                C0493g0 g2 = c0468n.g();
                this.f9492a = th2;
                this.f9494c = z10;
                this.f9493b = 2;
                Integer a2 = g2.a();
                if (a2 != aVar) {
                    z8 = z10;
                    th = th2;
                    obj = a2;
                }
            } else {
                boolean z11 = z10;
                th = th2;
                i9 = this.f9496e;
                z8 = z11;
            }
        }
        if (z10 == 0) {
            p8.a.B(obj);
            boolean z12 = this.f9494c;
            this.f9494c = z12;
            this.f9493b = 1;
            obj = C0468N.f(c0468n, z12, this);
            z10 = z12;
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (z10 != 1) {
                if (z10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z8 = this.f9494c;
                th = this.f9492a;
                p8.a.B(obj);
                i9 = ((Number) obj).intValue();
                C0481a0 c0481a0 = new C0481a0(th, i9);
                z9 = z8;
                abstractC0495h0 = c0481a0;
                return new C1496e(abstractC0495h0, Boolean.valueOf(z9));
            }
            boolean z13 = this.f9494c;
            p8.a.B(obj);
            z10 = z13;
        }
        abstractC0495h0 = (AbstractC0495h0) obj;
        z9 = z10;
        return new C1496e(abstractC0495h0, Boolean.valueOf(z9));
    }
}
