package A7;

import I7.p;
import kotlin.jvm.internal.v;
import z7.InterfaceC1572f;
import z7.k;

/* loaded from: classes.dex */
public final class c extends B7.c {

    /* renamed from: a, reason: collision with root package name */
    public int f173a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f174b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1572f f175c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(InterfaceC1572f interfaceC1572f, k kVar, p pVar, InterfaceC1572f interfaceC1572f2) {
        super(interfaceC1572f, kVar);
        this.f174b = pVar;
        this.f175c = interfaceC1572f2;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        int i9 = this.f173a;
        if (i9 != 0) {
            if (i9 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f173a = 2;
            p8.a.B(obj);
            return obj;
        }
        this.f173a = 1;
        p8.a.B(obj);
        p pVar = this.f174b;
        kotlin.jvm.internal.k.d(pVar, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
        v.b(2, pVar);
        return pVar.invoke(this.f175c, this);
    }
}
