package p264qa;

import Dc.a;
import com.onesignal.internal.InitState;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.C3304t;
import p316te.G;

/* JADX INFO: compiled from: OneSignalImp.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
@e(c = "com.onesignal.internal.OneSignalImp$waitForInit$wait$1$1", f = "OneSignalImp.kt", l = {559}, m = "invokeSuspend")
public final class l extends i implements Function2<G, b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f35404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f35405c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(f fVar, String str, b<? super l> bVar) {
        super(2, bVar);
        this.f35404b = fVar;
        this.f35405c = str;
    }

    @Override // p077ed.a
    @NotNull
    public final b<Unit> create(@Nullable Object obj, @NotNull b<?> bVar) {
        return new l(this.f35404b, this.f35405c, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, b<? super Unit> bVar) {
        return ((l) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        InitState initState;
        C3304t c3304t;
        Object objP;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f35403a;
        if (i10 == 0) {
            q.b(obj);
            f fVar = this.f35404b;
            String str = this.f35405c;
            this.f35403a = 1;
            synchronized (fVar.f35354r) {
                initState = fVar.f35338b;
                c3304t = fVar.f35337a;
                Unit unit = Unit.f31176a;
            }
            int i11 = f.a.f35361a[initState.ordinal()];
            if (i11 == 1) {
                throw new IllegalStateException(str != null ? a.j('\'', "Must call 'initWithContext' before '", str) : "Must call 'initWithContext' before use");
            }
            if (i11 == 2) {
                objP = fVar.p(c3304t, str, this);
                if (objP != coroutineSingletons) {
                    objP = Unit.f31176a;
                }
            } else {
                if (i11 == 3) {
                    IllegalStateException illegalStateException = fVar.f35339c;
                    if (illegalStateException != null) {
                        throw illegalStateException;
                    }
                    throw new IllegalStateException("Initialization failed. Cannot proceed.");
                }
                objP = Unit.f31176a;
            }
            if (objP == coroutineSingletons) {
                return coroutineSingletons;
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
