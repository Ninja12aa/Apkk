package x1;

import X2.AbstractC0323t;
import android.app.Activity;
import c5.InterfaceC0765t;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class A extends K4.h implements R4.p {

    /* renamed from: S, reason: collision with root package name */
    public int f12395S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ D f12396T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Activity f12397U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ ArrayList f12398V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ G4.a f12399W;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ ArrayList f12400X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(D d4, Activity activity, ArrayList arrayList, G4.a aVar, ArrayList arrayList2, I4.f fVar) {
        super(2, fVar);
        this.f12396T = d4;
        this.f12397U = activity;
        this.f12398V = arrayList;
        this.f12399W = aVar;
        this.f12400X = arrayList2;
    }

    @Override // K4.a
    public final I4.f create(Object obj, I4.f fVar) {
        G4.a aVar = this.f12399W;
        ArrayList arrayList = this.f12400X;
        return new A(this.f12396T, this.f12397U, this.f12398V, aVar, arrayList, fVar);
    }

    @Override // R4.p
    public final Object invoke(Object obj, Object obj2) {
        return ((A) create((InterfaceC0765t) obj, (I4.f) obj2)).invokeSuspend(F4.p.f1660a);
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        J4.a aVar = J4.a.f2168S;
        int i5 = this.f12395S;
        if (i5 == 0) {
            AbstractC0323t.b(obj);
            d5.c cVar = new d5.c(3, this.f12399W, this.f12400X);
            this.f12395S = 1;
            if (this.f12396T.b(this.f12397U, this.f12398V, 550, cVar, this) == aVar) {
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
