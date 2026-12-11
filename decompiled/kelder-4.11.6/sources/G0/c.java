package G0;

import R4.p;
import X2.AbstractC0323t;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class c extends K4.h implements p {

    /* renamed from: S, reason: collision with root package name */
    public int f1692S;

    /* renamed from: T, reason: collision with root package name */
    public /* synthetic */ Object f1693T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ K4.h f1694U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public c(p pVar, I4.f fVar) {
        super(2, fVar);
        this.f1694U = (K4.h) pVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [K4.h, R4.p] */
    @Override // K4.a
    public final I4.f create(Object obj, I4.f fVar) {
        c cVar = new c(this.f1694U, fVar);
        cVar.f1693T = obj;
        return cVar;
    }

    @Override // R4.p
    public final Object invoke(Object obj, Object obj2) {
        return ((c) create((g) obj, (I4.f) obj2)).invokeSuspend(F4.p.f1660a);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [K4.h, R4.p] */
    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        J4.a aVar = J4.a.f2168S;
        int i5 = this.f1692S;
        if (i5 == 0) {
            AbstractC0323t.b(obj);
            g gVar = (g) this.f1693T;
            this.f1692S = 1;
            obj = this.f1694U.invoke(gVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0323t.b(obj);
        }
        g gVar2 = (g) obj;
        l.d(gVar2, "null cannot be cast to non-null type androidx.datastore.preferences.core.MutablePreferences");
        ((AtomicBoolean) ((b) gVar2).f1691b.f2167T).set(true);
        return gVar2;
    }
}
