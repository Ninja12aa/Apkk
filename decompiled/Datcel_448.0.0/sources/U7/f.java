package U7;

import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class f extends B7.i implements I7.p {

    /* renamed from: a, reason: collision with root package name */
    public int f6861a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f6862b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f6863c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.f6863c = gVar;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        f fVar = new f(this.f6863c, interfaceC1572f);
        fVar.f6862b = obj;
        return fVar;
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        return ((f) create((T7.e) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        A7.a aVar = A7.a.f168a;
        int i9 = this.f6861a;
        C1502k c1502k = C1502k.f17666a;
        if (i9 == 0) {
            p8.a.B(obj);
            T7.e eVar = (T7.e) this.f6862b;
            this.f6861a = 1;
            Object E8 = this.f6863c.f6864d.E(eVar, this);
            if (E8 != aVar) {
                E8 = c1502k;
            }
            if (E8 == aVar) {
                return aVar;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p8.a.B(obj);
        }
        return c1502k;
    }
}
