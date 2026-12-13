package A7;

import B7.g;
import I7.p;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.v;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class b extends g {

    /* renamed from: a, reason: collision with root package name */
    public int f170a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f171b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1572f f172c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(p pVar, InterfaceC1572f interfaceC1572f, InterfaceC1572f interfaceC1572f2) {
        super(interfaceC1572f);
        this.f171b = pVar;
        this.f172c = interfaceC1572f2;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        int i9 = this.f170a;
        if (i9 != 0) {
            if (i9 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f170a = 2;
            p8.a.B(obj);
            return obj;
        }
        this.f170a = 1;
        p8.a.B(obj);
        p pVar = this.f171b;
        k.d(pVar, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
        v.b(2, pVar);
        return pVar.invoke(this.f172c, this);
    }
}
