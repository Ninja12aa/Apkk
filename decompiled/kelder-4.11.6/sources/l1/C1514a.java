package l1;

import C0.C0064v;
import I4.f;
import K4.h;
import R4.p;
import X2.AbstractC0323t;
import c5.InterfaceC0765t;
import f5.InterfaceC1329e;

/* renamed from: l1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1514a extends h implements p {

    /* renamed from: S, reason: collision with root package name */
    public int f10600S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1329e f10601T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ v0.a f10602U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1514a(InterfaceC1329e interfaceC1329e, v0.a aVar, f fVar) {
        super(2, fVar);
        this.f10601T = interfaceC1329e;
        this.f10602U = aVar;
    }

    @Override // K4.a
    public final f create(Object obj, f fVar) {
        return new C1514a(this.f10601T, this.f10602U, fVar);
    }

    @Override // R4.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C1514a) create((InterfaceC0765t) obj, (f) obj2)).invokeSuspend(F4.p.f1660a);
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        J4.a aVar = J4.a.f2168S;
        int i5 = this.f10600S;
        if (i5 == 0) {
            AbstractC0323t.b(obj);
            C0064v c0064v = new C0064v(2, this.f10602U);
            this.f10600S = 1;
            if (this.f10601T.collect(c0064v, this) == aVar) {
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
