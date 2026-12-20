package p348ve;

import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.Intrinsics;
import p203md.n;
import p395ye.v;

/* JADX INFO: compiled from: BufferedChannel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final /* synthetic */ class e extends C2986p implements n<Throwable, l<Object>, CoroutineContext, Unit> {
    public e(Object obj) {
        super(3, obj, c.class, "onCancellationChannelResultImplDoNotCall", "onCancellationChannelResultImplDoNotCall-5_sEAP8(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
    }

    @Override // p203md.n
    public final Unit a(Throwable th, l<Object> lVar, CoroutineContext coroutineContext) {
        Object obj = lVar.f36766a;
        CoroutineContext coroutineContext2 = coroutineContext;
        Function1<E, Unit> function1 = ((c) this.receiver).f36731b;
        Intrinsics.c(function1);
        if (obj instanceof l.c) {
            obj = null;
        }
        Intrinsics.c(obj);
        v.a(function1, obj, coroutineContext2);
        return Unit.f31176a;
    }
}
