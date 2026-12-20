package p075eb;

import Ka.c;
import Ka.f;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.F;
import p316te.G;
import p316te.L0;

/* JADX INFO: compiled from: NotificationGenerationProcessor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
@e(c = "com.onesignal.notifications.internal.generation.impl.NotificationGenerationProcessor$processNotificationData$2", f = "NotificationGenerationProcessor.kt", l = {91}, m = "invokeSuspend")
public final class g extends i implements Function2<G, b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f26887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p075eb.a f26888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f26889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ F f26890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f26891e;

    /* JADX INFO: compiled from: NotificationGenerationProcessor.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @e(c = "com.onesignal.notifications.internal.generation.impl.NotificationGenerationProcessor$processNotificationData$2$1", f = "NotificationGenerationProcessor.kt", l = {89}, m = "invokeSuspend")
    public static final class a extends i implements Function1<b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p075eb.a f26892a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ f f26893b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ F f26894c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ c f26895d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(p075eb.a aVar, f fVar, F f10, c cVar, b<? super a> bVar) {
            super(1, bVar);
            this.f26892a = aVar;
            this.f26893b = fVar;
            this.f26894c = f10;
            this.f26895d = cVar;
        }

        @Override // p077ed.a
        @NotNull
        public final b<Unit> create(@NotNull b<?> bVar) {
            return new a(this.f26892a, this.f26893b, this.f26894c, this.f26895d, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(b<? super Unit> bVar) {
            return ((a) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            q.b(obj);
            this.f26892a.f26853f.i(this.f26893b);
            return Unit.f31176a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(p075eb.a aVar, f fVar, F f10, c cVar, b<? super g> bVar) {
        super(2, bVar);
        this.f26888b = aVar;
        this.f26889c = fVar;
        this.f26890d = f10;
        this.f26891e = cVar;
    }

    @Override // p077ed.a
    @NotNull
    public final b<Unit> create(@Nullable Object obj, @NotNull b<?> bVar) {
        return new g(this.f26888b, this.f26889c, this.f26890d, this.f26891e, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, b<? super Unit> bVar) {
        return ((g) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f26887a;
        if (i10 == 0) {
            q.b(obj);
            L0 l0B = com.onesignal.common.threading.F.b(new a(this.f26888b, this.f26889c, this.f26890d, this.f26891e, null));
            this.f26887a = 1;
            if (l0B.n(this) == coroutineSingletons) {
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
