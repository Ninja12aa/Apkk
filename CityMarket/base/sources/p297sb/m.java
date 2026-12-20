package p297sb;

import com.amazon.device.messaging.ADM;
import com.onesignal.common.threading.O;
import com.onesignal.user.internal.subscriptions.SubscriptionStatus;
import io.flutter.Build;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p061dd.d;
import p077ed.c;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.I;
import p174kotlin.jvm.internal.Intrinsics;
import p215n9.e;
import p316te.G;
import p316te.V0;

/* JADX INFO: compiled from: PushRegistratorADM.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lsb/m;", "Lrb/a;", "Lsb/l;", "Ln9/e;", "_applicationService", "<init>", "(Ln9/e;)V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class m implements p281rb.a, l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f35907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public O<String> f35908b;

    /* JADX INFO: compiled from: PushRegistratorADM.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.notifications.internal.registration.impl.PushRegistratorADM", f = "PushRegistratorADM.kt", l = {35}, m = "registerForPush")
    public static final class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public I f35909a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f35910b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f35912d;

        public a(p045cd.b<? super a> bVar) {
            super(bVar);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f35910b = obj;
            this.f35912d |= Integer.MIN_VALUE;
            return m.this.b(this);
        }
    }

    /* JADX INFO: compiled from: PushRegistratorADM.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
    @p077ed.e(c = "com.onesignal.notifications.internal.registration.impl.PushRegistratorADM$registerForPush$2", f = "PushRegistratorADM.kt", l = {Build.API_LEVELS.API_36}, m = "invokeSuspend")
    public static final class b extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public I f35913a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f35914b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ I<String> f35915c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ m f35916d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(I<String> i10, m mVar, p045cd.b<? super b> bVar) {
            super(2, bVar);
            this.f35915c = i10;
            this.f35916d = mVar;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
            return new b(this.f35915c, this.f35916d, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((b) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            I<String> i10;
            T t10;
            I<String> i11;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i12 = this.f35914b;
            if (i12 == 0) {
                q.b(obj);
                O<String> o10 = this.f35916d.f35908b;
                i10 = this.f35915c;
                if (o10 != null) {
                    this.f35913a = i10;
                    this.f35914b = 1;
                    obj = o10.f25665a.B(this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    i11 = i10;
                } else {
                    t10 = 0;
                }
                i10.f31220a = t10;
                return Unit.f31176a;
            }
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i11 = this.f35913a;
            q.b(obj);
            i10 = i11;
            t10 = (String) obj;
            i10.f31220a = t10;
            return Unit.f31176a;
        }
    }

    public m(@NotNull e _applicationService) {
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        this.f35907a = _applicationService;
    }

    @Override // p297sb.l
    @Nullable
    public final Object a(@Nullable String str) {
        O<String> o10 = this.f35908b;
        if (o10 != null) {
            o10.b(str);
        }
        return Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [T, java.lang.String] */
    @Override // p281rb.a
    @Nullable
    public final Object b(@NotNull p045cd.b<? super p281rb.a.C0451a> bVar) {
        a aVar;
        I i10;
        if (bVar instanceof a) {
            aVar = (a) bVar;
            int i11 = aVar.f35912d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                aVar.f35912d = i11 - Integer.MIN_VALUE;
            } else {
                aVar = new a(bVar);
            }
        } else {
            aVar = new a(bVar);
        }
        Object obj = aVar.f35910b;
        CoroutineSingletons coroutineSingletonsD = d.d();
        int i12 = aVar.f35912d;
        if (i12 == 0) {
            q.b(obj);
            this.f35908b = new O<>();
            ADM adm = new ADM(this.f35907a.f());
            I i13 = new I();
            ?? registrationId = adm.getRegistrationId();
            i13.f31220a = registrationId;
            if (registrationId != 0) {
                S9.a.b("ADM Already registered with ID:" + ((String) i13.f31220a));
                return new p281rb.a.C0451a((String) i13.f31220a, SubscriptionStatus.SUBSCRIBED, false, 4, null);
            }
            adm.startRegister();
            b bVar2 = new b(i13, this, null);
            aVar.f35909a = i13;
            aVar.f35912d = 1;
            if (V0.b(30000L, bVar2, aVar) == coroutineSingletonsD) {
                return coroutineSingletonsD;
            }
            i10 = i13;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = aVar.f35909a;
            q.b(obj);
        }
        if (i10.f31220a == 0) {
            S9.a.d("com.onesignal.ADMMessageHandler timed out, please check that your have the receiver, service, and your package name matches(NOTE: Case Sensitive) per the OneSignal instructions.", null);
            return new p281rb.a.C0451a(null, SubscriptionStatus.ERROR, false, 4, null);
        }
        S9.a.b("ADM registered with ID:" + ((String) i10.f31220a));
        return new p281rb.a.C0451a((String) i10.f31220a, SubscriptionStatus.SUBSCRIBED, false, 4, null);
    }
}
