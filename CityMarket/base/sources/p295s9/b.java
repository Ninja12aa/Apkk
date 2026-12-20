package p295s9;

import java.util.Iterator;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.C3279g;
import p316te.G;
import p316te.W0;
import p316te.X;

/* JADX INFO: compiled from: BackgroundManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
@e(c = "com.onesignal.core.internal.background.impl.BackgroundManager$runBackgroundServices$2", f = "BackgroundManager.kt", l = {}, m = "invokeSuspend")
public final class b extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f35842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p295s9.a f35843b;

    /* JADX INFO: compiled from: BackgroundManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
    @e(c = "com.onesignal.core.internal.background.impl.BackgroundManager$runBackgroundServices$2$1", f = "BackgroundManager.kt", l = {120}, m = "invokeSuspend")
    public static final class a extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Iterator f35844a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f35845b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p295s9.a f35846c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(p295s9.a aVar, p045cd.b<? super a> bVar) {
            super(2, bVar);
            this.f35846c = aVar;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
            return new a(this.f35846c, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((a) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Iterator<p279r9.b> it;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f35845b;
            if (i10 == 0) {
                q.b(obj);
                p295s9.a aVar = this.f35846c;
                synchronized (aVar.f35837e) {
                    aVar.f35838f = 0L;
                    Unit unit = Unit.f31176a;
                }
                it = this.f35846c.f35835c.iterator();
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = this.f35844a;
                q.b(obj);
            }
            while (it.hasNext()) {
                p279r9.b next = it.next();
                this.f35844a = it;
                this.f35845b = 1;
                if (next.f() == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            p295s9.a.d(this.f35846c);
            return Unit.f31176a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(p295s9.a aVar, p045cd.b<? super b> bVar) {
        super(2, bVar);
        this.f35843b = aVar;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
        b bVar2 = new b(this.f35843b, bVar);
        bVar2.f35842a = obj;
        return bVar2;
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
        return ((b) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        q.b(obj);
        G g10 = (G) this.f35842a;
        S9.a.b("OSBackground sync, calling initWithContext");
        W0 w10 = X.f36278b;
        p295s9.a aVar = this.f35843b;
        aVar.f35839g = C3279g.e(g10, w10, null, new a(aVar, null), 2);
        return Unit.f31176a;
    }
}
