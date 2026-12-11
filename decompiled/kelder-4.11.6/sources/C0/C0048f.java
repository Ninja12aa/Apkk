package C0;

import X2.AbstractC0323t;
import java.util.List;

/* renamed from: C0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0048f extends K4.h implements R4.p {

    /* renamed from: S, reason: collision with root package name */
    public int f625S;

    /* renamed from: T, reason: collision with root package name */
    public /* synthetic */ Object f626T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ List f627U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0048f(List list, I4.f fVar) {
        super(2, fVar);
        this.f627U = list;
    }

    @Override // K4.a
    public final I4.f create(Object obj, I4.f fVar) {
        C0048f c0048f = new C0048f(this.f627U, fVar);
        c0048f.f626T = obj;
        return c0048f;
    }

    @Override // R4.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0048f) create((C0056m) obj, (I4.f) obj2)).invokeSuspend(F4.p.f1660a);
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        J4.a aVar = J4.a.f2168S;
        int i5 = this.f625S;
        if (i5 == 0) {
            AbstractC0323t.b(obj);
            C0056m c0056m = (C0056m) this.f626T;
            this.f625S = 1;
            if (J3.a.a(this.f627U, c0056m, this) == aVar) {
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
