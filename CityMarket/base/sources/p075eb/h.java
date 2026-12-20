package p075eb;

import Ka.c;
import Ka.g;
import com.onesignal.common.threading.O;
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
@e(c = "com.onesignal.notifications.internal.generation.impl.NotificationGenerationProcessor$processNotificationData$3", f = "NotificationGenerationProcessor.kt", l = {124}, m = "invokeSuspend")
public final class h extends i implements Function2<G, b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f26896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p075eb.a f26897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f26898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ F f26899d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f26900e;

    /* JADX INFO: compiled from: NotificationGenerationProcessor.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @e(c = "com.onesignal.notifications.internal.generation.impl.NotificationGenerationProcessor$processNotificationData$3$1", f = "NotificationGenerationProcessor.kt", l = {122}, m = "invokeSuspend")
    public static final class a extends i implements Function1<b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public F f26901a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f26902b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p075eb.a f26903c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ g f26904d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ F f26905e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ c f26906f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(p075eb.a aVar, g gVar, F f10, c cVar, b<? super a> bVar) {
            super(1, bVar);
            this.f26903c = aVar;
            this.f26904d = gVar;
            this.f26905e = f10;
            this.f26906f = cVar;
        }

        @Override // p077ed.a
        @NotNull
        public final b<Unit> create(@NotNull b<?> bVar) {
            return new a(this.f26903c, this.f26904d, this.f26905e, this.f26906f, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(b<? super Unit> bVar) {
            return ((a) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            F f10;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f26902b;
            if (i10 == 0) {
                q.b(obj);
                p090fb.b bVar = this.f26903c.f26853f;
                g gVar = this.f26904d;
                bVar.f(gVar);
                if (gVar.f4333b) {
                    F f11 = this.f26905e;
                    f11.f31217a = false;
                    O<Boolean> o10 = this.f26906f.f4299a;
                    this.f26901a = f11;
                    this.f26902b = 1;
                    Object objB = o10.f25665a.B(this);
                    if (objB == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    f10 = f11;
                    obj = objB;
                }
                return Unit.f31176a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f10 = this.f26901a;
            q.b(obj);
            f10.f31217a = ((Boolean) obj).booleanValue();
            return Unit.f31176a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(p075eb.a aVar, g gVar, F f10, c cVar, b<? super h> bVar) {
        super(2, bVar);
        this.f26897b = aVar;
        this.f26898c = gVar;
        this.f26899d = f10;
        this.f26900e = cVar;
    }

    @Override // p077ed.a
    @NotNull
    public final b<Unit> create(@Nullable Object obj, @NotNull b<?> bVar) {
        return new h(this.f26897b, this.f26898c, this.f26899d, this.f26900e, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, b<? super Unit> bVar) {
        return ((h) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f26896a;
        if (i10 == 0) {
            q.b(obj);
            L0 l0B = com.onesignal.common.threading.F.b(new a(this.f26897b, this.f26898c, this.f26899d, this.f26900e, null));
            this.f26896a = 1;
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
