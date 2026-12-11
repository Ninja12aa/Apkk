package W0;

import I4.f;
import K4.h;
import R4.p;
import X0.e;
import X2.AbstractC0323t;
import android.net.Uri;
import c5.InterfaceC0765t;

/* loaded from: classes.dex */
public final class c extends h implements p {

    /* renamed from: S, reason: collision with root package name */
    public int f3565S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ d f3566T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Uri f3567U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, Uri uri, f fVar) {
        super(2, fVar);
        this.f3566T = dVar;
        this.f3567U = uri;
    }

    @Override // K4.a
    public final f create(Object obj, f fVar) {
        return new c(this.f3566T, this.f3567U, fVar);
    }

    @Override // R4.p
    public final Object invoke(Object obj, Object obj2) {
        return ((c) create((InterfaceC0765t) obj, (f) obj2)).invokeSuspend(F4.p.f1660a);
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        J4.a aVar = J4.a.f2168S;
        int i5 = this.f3565S;
        if (i5 == 0) {
            AbstractC0323t.b(obj);
            e eVar = this.f3566T.f3568a;
            this.f3565S = 1;
            if (eVar.i(this.f3567U, this) == aVar) {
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
