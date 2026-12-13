package c0;

import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: c0.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0505n extends B7.i implements I7.p {

    /* renamed from: a, reason: collision with root package name */
    public int f9667a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0468N f9668b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0505n(C0468N c0468n, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.f9668b = c0468n;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        return new C0505n(this.f9668b, interfaceC1572f);
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0505n) create((T7.e) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        A7.a aVar = A7.a.f168a;
        int i9 = this.f9667a;
        if (i9 == 0) {
            p8.a.B(obj);
            this.f9667a = 1;
            if (C0468N.d(this.f9668b, this) == aVar) {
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
