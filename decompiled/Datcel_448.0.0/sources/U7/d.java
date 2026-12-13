package U7;

import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class d extends B7.i implements I7.p {

    /* renamed from: a, reason: collision with root package name */
    public int f6855a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f6856b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f6857c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.f6857c = eVar;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        d dVar = new d(this.f6857c, interfaceC1572f);
        dVar.f6856b = obj;
        return dVar;
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        return ((d) create((S7.r) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        A7.a aVar = A7.a.f168a;
        int i9 = this.f6855a;
        if (i9 == 0) {
            p8.a.B(obj);
            S7.r rVar = (S7.r) this.f6856b;
            this.f6855a = 1;
            if (this.f6857c.a(rVar, this) == aVar) {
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
