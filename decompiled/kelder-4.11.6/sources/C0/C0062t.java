package C0;

import X2.AbstractC0323t;

/* renamed from: C0.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0062t extends K4.h implements R4.q {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f724S = 1;

    /* renamed from: T, reason: collision with root package name */
    public int f725T;

    /* renamed from: U, reason: collision with root package name */
    public /* synthetic */ Object f726U;

    public /* synthetic */ C0062t(int i5, I4.f fVar) {
        super(i5, fVar);
    }

    @Override // R4.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f724S) {
            case 0:
                return new C0062t((T) this.f726U, (I4.f) obj3).invokeSuspend(F4.p.f1660a);
            default:
                ((Boolean) obj2).getClass();
                C0062t c0062t = new C0062t(3, (I4.f) obj3);
                c0062t.f726U = (V) obj;
                return c0062t.invokeSuspend(F4.p.f1660a);
        }
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f724S) {
            case 0:
                J4.a aVar = J4.a.f2168S;
                int i5 = this.f725T;
                if (i5 == 0) {
                    AbstractC0323t.b(obj);
                    this.f725T = 1;
                    if (T.b((T) this.f726U, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC0323t.b(obj);
                }
                return F4.p.f1660a;
            default:
                J4.a aVar2 = J4.a.f2168S;
                int i6 = this.f725T;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC0323t.b(obj);
                    return obj;
                }
                AbstractC0323t.b(obj);
                V v3 = (V) this.f726U;
                this.f725T = 1;
                v3.getClass();
                Object a3 = V.a(v3, this);
                return a3 == aVar2 ? aVar2 : a3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0062t(T t3, I4.f fVar) {
        super(3, fVar);
        this.f726U = t3;
    }
}
