package J4;

import I4.k;
import R4.p;
import X2.AbstractC0323t;
import c5.AbstractC0747a;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.y;

/* loaded from: classes.dex */
public final class c extends K4.c {

    /* renamed from: S, reason: collision with root package name */
    public int f2175S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ p f2176T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ AbstractC0747a f2177U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(AbstractC0747a abstractC0747a, k kVar, p pVar, AbstractC0747a abstractC0747a2) {
        super(abstractC0747a, kVar);
        this.f2176T = pVar;
        this.f2177U = abstractC0747a2;
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        int i5 = this.f2175S;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f2175S = 2;
            AbstractC0323t.b(obj);
            return obj;
        }
        this.f2175S = 1;
        AbstractC0323t.b(obj);
        p pVar = this.f2176T;
        l.d(pVar, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
        y.b(2, pVar);
        return pVar.invoke(this.f2177U, this);
    }
}
