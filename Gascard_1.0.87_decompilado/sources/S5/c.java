package S5;

import O2.J7;
import s5.C1686n;
import w5.EnumC1877a;
import x5.AbstractC1903c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c extends T5.e {

    /* renamed from: Q, reason: collision with root package name */
    public final T5.c f4088Q;

    /* renamed from: X, reason: collision with root package name */
    public final T5.c f4089X;

    public c(T5.c cVar, v5.j jVar, int i6, R5.a aVar) {
        super(jVar, i6, aVar);
        this.f4088Q = cVar;
        this.f4089X = cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0053 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // T5.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(R5.r rVar, v5.e eVar) {
        b bVar;
        int i6;
        if (eVar instanceof b) {
            bVar = (b) eVar;
            int i7 = bVar.f4087Z;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                bVar.f4087Z = i7 - Integer.MIN_VALUE;
                Object obj = bVar.f4085X;
                EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                i6 = bVar.f4087Z;
                C1686n c1686n = C1686n.f12852a;
                if (i6 == 0) {
                    if (i6 == 1) {
                        rVar = bVar.f4084Q;
                        J7.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    J7.b(obj);
                    bVar.f4084Q = rVar;
                    bVar.f4087Z = 1;
                    Object invoke = this.f4088Q.invoke(rVar, bVar);
                    if (invoke != enumC1877a) {
                        invoke = c1686n;
                    }
                    if (invoke == enumC1877a) {
                        return enumC1877a;
                    }
                }
                if (!((R5.q) rVar).f4041Q.s()) {
                    return c1686n;
                }
                throw new IllegalStateException("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
            }
        }
        bVar = new b(this, (AbstractC1903c) eVar);
        Object obj2 = bVar.f4085X;
        EnumC1877a enumC1877a2 = EnumC1877a.COROUTINE_SUSPENDED;
        i6 = bVar.f4087Z;
        C1686n c1686n2 = C1686n.f12852a;
        if (i6 == 0) {
        }
        if (!((R5.q) rVar).f4041Q.s()) {
        }
    }

    @Override // T5.e
    public final String toString() {
        return "block[" + this.f4088Q + "] -> " + super.toString();
    }
}
