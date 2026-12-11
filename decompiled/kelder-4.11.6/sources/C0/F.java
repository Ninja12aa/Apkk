package C0;

import X2.AbstractC0323t;

/* loaded from: classes.dex */
public final class F extends K4.h implements R4.l {

    /* renamed from: S, reason: collision with root package name */
    public Throwable f512S;

    /* renamed from: T, reason: collision with root package name */
    public int f513T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ T f514U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(T t3, I4.f fVar) {
        super(1, fVar);
        this.f514U = t3;
    }

    @Override // K4.a
    public final I4.f create(I4.f fVar) {
        return new F(this.f514U, fVar);
    }

    @Override // R4.l
    public final Object invoke(Object obj) {
        return ((F) create((I4.f) obj)).invokeSuspend(F4.p.f1660a);
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        B0 b02;
        J4.a aVar = J4.a.f2168S;
        int i5 = this.f513T;
        T t3 = this.f514U;
        try {
        } catch (Throwable th2) {
            InterfaceC0049f0 g2 = t3.g();
            this.f512S = th2;
            this.f513T = 2;
            Object a3 = g2.a(this);
            if (a3 != aVar) {
                th = th2;
                obj = a3;
            }
        }
        if (i5 == 0) {
            AbstractC0323t.b(obj);
            this.f513T = 1;
            obj = T.f(t3, true, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = this.f512S;
                AbstractC0323t.b(obj);
                b02 = new s0(((Number) obj).intValue(), th);
                return new F4.h(b02, Boolean.TRUE);
            }
            AbstractC0323t.b(obj);
        }
        b02 = (B0) obj;
        return new F4.h(b02, Boolean.TRUE);
    }
}
