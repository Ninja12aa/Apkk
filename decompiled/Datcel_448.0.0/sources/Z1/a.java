package Z1;

import B7.i;
import I7.p;
import O6.r;
import Q7.C;
import T7.d;
import T7.o;
import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class a extends i implements p {

    /* renamed from: a, reason: collision with root package name */
    public int f8105a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f8106b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f8107c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(d dVar, r rVar, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.f8106b = dVar;
        this.f8107c = rVar;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        return new a(this.f8106b, this.f8107c, interfaceC1572f);
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        return ((a) create((C) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        A7.a aVar = A7.a.f168a;
        int i9 = this.f8105a;
        if (i9 == 0) {
            p8.a.B(obj);
            o oVar = new o(this.f8107c, 1);
            this.f8105a = 1;
            if (this.f8106b.E(oVar, this) == aVar) {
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
