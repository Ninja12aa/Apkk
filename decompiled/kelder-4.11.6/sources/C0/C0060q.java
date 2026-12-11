package C0;

import X2.AbstractC0323t;

/* renamed from: C0.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0060q extends K4.h implements R4.p {

    /* renamed from: S, reason: collision with root package name */
    public int f711S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ T f712T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0060q(T t3, I4.f fVar) {
        super(2, fVar);
        this.f712T = t3;
    }

    @Override // K4.a
    public final I4.f create(Object obj, I4.f fVar) {
        return new C0060q(this.f712T, fVar);
    }

    @Override // R4.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0060q) create((f5.f) obj, (I4.f) obj2)).invokeSuspend(F4.p.f1660a);
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        J4.a aVar = J4.a.f2168S;
        int i5 = this.f711S;
        if (i5 == 0) {
            AbstractC0323t.b(obj);
            this.f711S = 1;
            if (T.d(this.f712T, this) == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0323t.b(obj);
        }
        return F4.p.f1660a;
    }
}
