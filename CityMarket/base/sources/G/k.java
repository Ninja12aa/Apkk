package G;

import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.C2986p;

/* JADX INFO: compiled from: Mutexes.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final /* synthetic */ class k extends C2986p implements Function2<Ce.a, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f2346a = new k();

    public k() {
        super(2, m.class, "lockWithoutOwner", "lockWithoutOwner(Lkotlinx/coroutines/sync/Mutex;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(Ce.a aVar, p045cd.b<? super Unit> bVar) {
        Object objA = aVar.a(bVar, null);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f31176a;
    }
}
