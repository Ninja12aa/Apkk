package c0;

import x7.C1496e;
import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: c0.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0456B extends B7.i implements I7.l {

    /* renamed from: a, reason: collision with root package name */
    public Throwable f9489a;

    /* renamed from: b, reason: collision with root package name */
    public int f9490b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0468N f9491c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0456B(C0468N c0468n, InterfaceC1572f interfaceC1572f) {
        super(1, interfaceC1572f);
        this.f9491c = c0468n;
    }

    @Override // B7.a
    public final InterfaceC1572f create(InterfaceC1572f interfaceC1572f) {
        return new C0456B(this.f9491c, interfaceC1572f);
    }

    @Override // I7.l
    public final Object invoke(Object obj) {
        return ((C0456B) create((InterfaceC1572f) obj)).invokeSuspend(C1502k.f17666a);
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        AbstractC0495h0 abstractC0495h0;
        A7.a aVar = A7.a.f168a;
        int i9 = this.f9490b;
        C0468N c0468n = this.f9491c;
        try {
        } catch (Throwable th2) {
            C0493g0 g2 = c0468n.g();
            this.f9489a = th2;
            this.f9490b = 2;
            Integer a2 = g2.a();
            if (a2 != aVar) {
                th = th2;
                obj = a2;
            }
        }
        if (i9 == 0) {
            p8.a.B(obj);
            this.f9490b = 1;
            obj = C0468N.f(c0468n, true, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i9 != 1) {
                if (i9 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = this.f9489a;
                p8.a.B(obj);
                abstractC0495h0 = new C0481a0(th, ((Number) obj).intValue());
                return new C1496e(abstractC0495h0, Boolean.TRUE);
            }
            p8.a.B(obj);
        }
        abstractC0495h0 = (AbstractC0495h0) obj;
        return new C1496e(abstractC0495h0, Boolean.TRUE);
    }
}
