package C0;

import X2.AbstractC0323t;

/* renamed from: C0.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0061s extends K4.h implements R4.p {

    /* renamed from: S, reason: collision with root package name */
    public /* synthetic */ Object f721S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ B0 f722T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0061s(B0 b02, I4.f fVar) {
        super(2, fVar);
        this.f722T = b02;
    }

    @Override // K4.a
    public final I4.f create(Object obj, I4.f fVar) {
        C0061s c0061s = new C0061s(this.f722T, fVar);
        c0061s.f721S = obj;
        return c0061s;
    }

    @Override // R4.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0061s) create((B0) obj, (I4.f) obj2)).invokeSuspend(F4.p.f1660a);
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        J4.a aVar = J4.a.f2168S;
        AbstractC0323t.b(obj);
        B0 b02 = (B0) this.f721S;
        return Boolean.valueOf((b02 instanceof C0046e) && b02.f495a <= this.f722T.f495a);
    }
}
