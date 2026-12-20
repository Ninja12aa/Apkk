package p348ve;

import kotlin.Result;
import kotlin.q;
import p045cd.b;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.G;

/* JADX INFO: compiled from: Channels.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlinx/coroutines/channels/ChannelResult;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "kotlinx.coroutines.channels.ChannelsKt__ChannelsKt$trySendBlocking$2", f = "Channels.kt", l = {39}, m = "invokeSuspend", v = 1)
public final class o extends i implements Function2<G, b<? super l<? extends Unit>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f36771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z<Object> f36772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f36773d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(z<Object> zVar, Object obj, b<? super o> bVar) {
        super(2, bVar);
        this.f36772c = zVar;
        this.f36773d = obj;
    }

    @Override // p077ed.a
    public final b<Unit> create(Object obj, b<?> bVar) {
        o oVar = new o(this.f36772c, this.f36773d, bVar);
        oVar.f36771b = obj;
        return oVar;
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, b<? super l<? extends Unit>> bVar) {
        return ((o) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        Object objA;
        Object objA2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f36770a;
        try {
            if (i10 == 0) {
                q.b(obj);
                z<Object> zVar = this.f36772c;
                Object obj2 = this.f36773d;
                Result.a aVar = Result.f10350b;
                this.f36771b = null;
                this.f36770a = 1;
                if (zVar.f(this, obj2) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            objA = Unit.f31176a;
            Result.a aVar2 = Result.f10350b;
        } catch (Throwable th) {
            Result.a aVar3 = Result.f10350b;
            objA = q.a(th);
        }
        if (objA instanceof Result.b) {
            l.b bVar = l.f36764b;
            Throwable thB = Result.b(objA);
            bVar.getClass();
            objA2 = l.b.a(thB);
        } else {
            l.b bVar2 = l.f36764b;
            objA2 = Unit.f31176a;
            bVar2.getClass();
        }
        return l.a(objA2);
    }
}
