package c0;

import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: c0.K, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0465K extends B7.i implements I7.p {

    /* renamed from: a, reason: collision with root package name */
    public int f9530a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f9531b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0468N f9532c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0465K(C0468N c0468n, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.f9532c = c0468n;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        C0465K c0465k = new C0465K(this.f9532c, interfaceC1572f);
        c0465k.f9531b = obj;
        return c0465k;
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0465K) create((C0479Z) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        A7.a aVar = A7.a.f168a;
        int i9 = this.f9530a;
        if (i9 == 0) {
            p8.a.B(obj);
            C0479Z c0479z = (C0479Z) this.f9531b;
            this.f9530a = 1;
            if (C0468N.b(this.f9532c, c0479z, this) == aVar) {
                return aVar;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p8.a.B(obj);
        }
        return C1502k.f17666a;
    }
}
