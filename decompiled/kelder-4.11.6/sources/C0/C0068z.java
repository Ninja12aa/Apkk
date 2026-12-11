package C0;

import X2.AbstractC0323t;

/* renamed from: C0.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0068z extends K4.h implements R4.l {

    /* renamed from: S, reason: collision with root package name */
    public int f763S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ J f764T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0068z(J j, I4.f fVar) {
        super(1, fVar);
        this.f764T = j;
    }

    @Override // K4.a
    public final I4.f create(I4.f fVar) {
        return new C0068z(this.f764T, fVar);
    }

    @Override // R4.l
    public final Object invoke(Object obj) {
        return ((C0068z) create((I4.f) obj)).invokeSuspend(F4.p.f1660a);
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        J4.a aVar = J4.a.f2168S;
        int i5 = this.f763S;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0323t.b(obj);
            return obj;
        }
        AbstractC0323t.b(obj);
        this.f763S = 1;
        Object invoke = this.f764T.invoke(this);
        return invoke == aVar ? aVar : invoke;
    }
}
