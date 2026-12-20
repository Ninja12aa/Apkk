package p379xe;

import B8.h;
import kotlin.q;
import kotlinx.coroutines.CoroutineStart;
import p045cd.b;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.B;
import p316te.G;
import p348ve.k;
import p348ve.v;
import p363we.InterfaceC3326f;

/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@p077ed.e(c = "kotlinx.coroutines.flow.internal.ChannelFlow$collect$2", f = "ChannelFlow.kt", l = {119}, m = "invokeSuspend", v = 1)
public final class e extends i implements Function2<G, b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f37532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3326f<Object> f37533c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g<Object> f37534d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(InterfaceC3326f<Object> interfaceC3326f, g<Object> gVar, b<? super e> bVar) {
        super(2, bVar);
        this.f37533c = interfaceC3326f;
        this.f37534d = gVar;
    }

    @Override // p077ed.a
    public final b<Unit> create(Object obj, b<?> bVar) {
        e eVar = new e(this.f37533c, this.f37534d, bVar);
        eVar.f37532b = obj;
        return eVar;
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, b<? super Unit> bVar) {
        return ((e) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        G g10 = (G) this.f37532b;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f37531a;
        if (i10 == 0) {
            q.b(obj);
            g<Object> gVar = this.f37534d;
            int i11 = gVar.f37539b;
            if (i11 == -3) {
                i11 = -2;
            }
            CoroutineStart coroutineStart = CoroutineStart.ATOMIC;
            f fVar = new f(gVar, null);
            v vVar = new v(B.b(g10, gVar.f37538a), k.a(i11, gVar.f37540c, null, 4));
            coroutineStart.invoke(fVar, vVar, vVar);
            this.f37532b = null;
            this.f37531a = 1;
            Object objO = h.o(this.f37533c, vVar, true, this);
            if (objO != obj2) {
                objO = Unit.f31176a;
            }
            if (objO == obj2) {
                return obj2;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(obj);
        }
        return Unit.f31176a;
    }
}
