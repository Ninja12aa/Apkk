package U7;

import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class s extends B7.i implements I7.p {

    /* renamed from: a, reason: collision with root package name */
    public int f6882a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f6883b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ T7.e f6884c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(T7.e eVar, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.f6884c = eVar;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        s sVar = new s(this.f6884c, interfaceC1572f);
        sVar.f6883b = obj;
        return sVar;
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        return ((s) create(obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        A7.a aVar = A7.a.f168a;
        int i9 = this.f6882a;
        if (i9 == 0) {
            p8.a.B(obj);
            Object obj2 = this.f6883b;
            this.f6882a = 1;
            if (this.f6884c.a(obj2, this) == aVar) {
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
