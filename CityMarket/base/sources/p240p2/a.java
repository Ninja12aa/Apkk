package p240p2;

import android.app.Activity;
import androidx.datastore.preferences.protobuf.C1443e;
import kotlin.q;
import p045cd.b;
import p077ed.e;
import p077ed.i;
import p083f3.d;
import p098g3.k;
import p161k2.h;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p316te.G;

/* JADX INFO: compiled from: TransitionSafeCurrentActivityWatchdog.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.emarsys.core.activity.TransitionSafeCurrentActivityWatchdog$register$1", f = "TransitionSafeCurrentActivityWatchdog.kt", l = {79}, m = "invokeSuspend", v = 1)
public final class a extends i implements Function2<G, b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f34379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f34380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1<Activity, Unit> f34381d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public a(b bVar, Function1<? super Activity, Unit> function1, b<? super a> bVar2) {
        super(2, bVar2);
        this.f34380c = bVar;
        this.f34381d = function1;
    }

    @Override // p077ed.a
    public final b<Unit> create(Object obj, b<?> bVar) {
        a aVar = new a(this.f34380c, this.f34381d, bVar);
        aVar.f34379b = obj;
        return aVar;
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, b<? super Unit> bVar) {
        return ((a) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        G g10 = (G) this.f34379b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f34378a;
        if (i10 == 0) {
            q.b(obj);
            this.f34379b = g10;
            this.f34378a = 1;
            obj = h.a(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(obj);
        }
        Activity activity = (Activity) obj;
        if (activity == null) {
            d.a aVar = d.f27256h;
            k kVar = new k(g10.getClass(), "TransitionSafeCurrentActivityWatchdog#register", C1443e.r("currentActivity", "null"), null, 8, null);
            aVar.getClass();
            d.a.b(kVar);
        } else {
            this.f34380c.f34383b.set(activity);
            this.f34381d.invoke(activity);
        }
        return Unit.f31176a;
    }
}
