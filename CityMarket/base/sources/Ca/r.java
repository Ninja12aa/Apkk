package Ca;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.G;

/* JADX INFO: compiled from: ObservabilityEventRecorder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
@p077ed.e(c = "com.onesignal.logger.ObservabilityEventRecorder$emit$1", f = "ObservabilityEventRecorder.kt", l = {128}, m = "invokeSuspend")
public final class r extends p077ed.i implements Function2<G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Iterator f1037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public o f1038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List<o> f1040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f1041e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f1042f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(List<o> list, g gVar, q qVar, p045cd.b<? super r> bVar) {
        super(2, bVar);
        this.f1040d = list;
        this.f1041e = gVar;
        this.f1042f = qVar;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
        return new r(this.f1040d, this.f1041e, this.f1042f, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
        return ((r) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0043 -> B:15:0x0027). Please report as a decompilation issue!!! */
    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Iterator<o> it;
        o next;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f1039c;
        if (i10 == 0) {
            kotlin.q.b(obj);
            it = this.f1040d.iterator();
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            next = this.f1038b;
            it = this.f1037a;
            try {
                kotlin.q.b(obj);
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception e11) {
                String str = "failed to emit " + next.f1018b + ": " + e11.getMessage();
                int i11 = q.f1023j;
                this.f1042f.e(str);
            }
        }
        while (it.hasNext()) {
            next = it.next();
            g gVar = this.f1041e;
            this.f1037a = it;
            this.f1038b = next;
            this.f1039c = 1;
            if (gVar.c(next, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.f31176a;
    }
}
