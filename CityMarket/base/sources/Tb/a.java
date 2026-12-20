package Tb;

import android.content.Context;
import android.os.Build;
import com.onesignal.common.AndroidUtils;
import com.onesignal.common.NetworkUtils;
import com.onesignal.core.internal.device.IDeviceService;
import com.onesignal.core.internal.operations.ExecutionResult;
import java.util.List;
import kotlin.SynchronizedLazyImpl;
import okhttp3.internal.ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: CustomEventOperationExecutor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u000eB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"LTb/a;", "LE9/b;", "LNb/a;", "customEventBackendService", "Ln9/e;", "applicationService", "Lcom/onesignal/core/internal/device/IDeviceService;", "deviceService", "LQb/c;", "jwtTokenStore", "Lu9/d;", "identityVerificationService", "<init>", "(LNb/a;Ln9/e;Lcom/onesignal/core/internal/device/IDeviceService;LQb/c;Lu9/d;)V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a implements E9.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Nb.a f8042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p215n9.e f8043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final IDeviceService f8044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Qb.c f8045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final p327u9.d f8046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f8047f;

    /* JADX INFO: renamed from: Tb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CustomEventOperationExecutor.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LTb/a$a;", "", "<init>", "()V", "", "CUSTOM_EVENT", "Ljava/lang/String;", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class C0109a {
        private C0109a() {
        }

        public /* synthetic */ C0109a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: CustomEventOperationExecutor.kt */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8048a;

        static {
            int[] iArr = new int[NetworkUtils.ResponseStatusType.values().length];
            try {
                iArr[NetworkUtils.ResponseStatusType.RETRYABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NetworkUtils.ResponseStatusType.UNAUTHORIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f8048a = iArr;
        }
    }

    /* JADX INFO: compiled from: CustomEventOperationExecutor.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LOb/d;", "invoke", "()LOb/d;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class c extends Lambda implements Function0<Ob.d> {
        public c() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Ob.d invoke() {
            a aVar = a.this;
            String strName = aVar.f8044c.f().name();
            p041c9.j.f16545a.getClass();
            String strA = p041c9.j.a();
            AndroidUtils androidUtils = AndroidUtils.f25600a;
            Context contextF = aVar.f8043b.f();
            androidUtils.getClass();
            return new Ob.d(strName, strA, AndroidUtils.a(contextF), "AndroidPush", Build.MODEL, Build.VERSION.RELEASE);
        }
    }

    /* JADX INFO: compiled from: CustomEventOperationExecutor.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.user.internal.operations.impl.executors.CustomEventOperationExecutor", f = "CustomEventOperationExecutor.kt", l = {48}, m = "execute")
    public static final class d extends p077ed.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f8050a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f8052c;

        public d(p045cd.b<? super d> bVar) {
            super(bVar);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f8050a = obj;
            this.f8052c |= Integer.MIN_VALUE;
            return a.this.a(null, this);
        }
    }

    static {
        new C0109a(null);
    }

    public a(@NotNull Nb.a customEventBackendService, @NotNull p215n9.e applicationService, @NotNull IDeviceService deviceService, @NotNull Qb.c jwtTokenStore, @NotNull p327u9.d identityVerificationService) {
        Intrinsics.checkNotNullParameter(customEventBackendService, "customEventBackendService");
        Intrinsics.checkNotNullParameter(applicationService, "applicationService");
        Intrinsics.checkNotNullParameter(deviceService, "deviceService");
        Intrinsics.checkNotNullParameter(jwtTokenStore, "jwtTokenStore");
        Intrinsics.checkNotNullParameter(identityVerificationService, "identityVerificationService");
        this.f8042a = customEventBackendService;
        this.f8043b = applicationService;
        this.f8044c = deviceService;
        this.f8045d = jwtTokenStore;
        this.f8046e = identityVerificationService;
        this.f8047f = kotlin.m.b(new c());
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    @Override // E9.b
    @Nullable
    public final Object a(@NotNull List<? extends E9.e> list, @NotNull p045cd.b<? super E9.a> bVar) {
        d dVar;
        E9.a aVar;
        if (bVar instanceof d) {
            dVar = (d) bVar;
            int i10 = dVar.f8052c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f8052c = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(bVar);
            }
        } else {
            dVar = new d(bVar);
        }
        d dVar2 = dVar;
        Object obj = dVar2.f8050a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = dVar2.f8052c;
        try {
            if (i11 == 0) {
                kotlin.q.b(obj);
                E9.e eVar = (E9.e) CollectionsKt.I(list);
                if (eVar instanceof Sb.m) {
                    String strB = Tb.b.b(eVar, this.f8045d, this.f8046e);
                    Nb.a aVar2 = this.f8042a;
                    String appId = ((Sb.m) eVar).getAppId();
                    String onesignalId = ((Sb.m) eVar).getOnesignalId();
                    String externalId = eVar.getExternalId();
                    long timeStamp = ((Sb.m) eVar).getTimeStamp();
                    String eventName = ((Sb.m) eVar).getEventName();
                    String eventProperties = ((Sb.m) eVar).getEventProperties();
                    Ob.d dVar3 = (Ob.d) this.f8047f.getValue();
                    dVar2.f8052c = 1;
                    if (aVar2.a(appId, onesignalId, externalId, timeStamp, eventName, eventProperties, dVar3, strB, dVar2) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(obj);
            }
            return new E9.a(ExecutionResult.SUCCESS, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
        } catch (p120h9.a e10) {
            NetworkUtils.f25603a.getClass();
            int i12 = b.f8048a[NetworkUtils.a(e10.f28705a).ordinal()];
            if (i12 == 1) {
                aVar = new E9.a(ExecutionResult.FAIL_RETRY, null, null, e10.f28707c, null, null, null, 118, null);
            } else {
                if (i12 != 2) {
                    return new E9.a(ExecutionResult.FAIL_NORETRY, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
                }
                aVar = new E9.a(ExecutionResult.FAIL_UNAUTHORIZED, null, null, e10.f28707c, null, null, null, 118, null);
            }
            return aVar;
        }
    }

    @Override // E9.b
    @NotNull
    public final List<String> b() {
        return C2979o.c("custom-event");
    }
}
