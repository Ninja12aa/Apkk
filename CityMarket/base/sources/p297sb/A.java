package p297sb;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.agconnect.config.impl.AGConnectServicesConfigImpl;
import com.huawei.hms.common.ApiException;
import com.onesignal.common.threading.O;
import com.onesignal.core.internal.device.IDeviceService;
import com.onesignal.user.internal.subscriptions.SubscriptionStatus;
import io.flutter.Build;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.c;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.I;
import p174kotlin.jvm.internal.Intrinsics;
import p215n9.e;
import p316te.V0;

/* JADX INFO: compiled from: PushRegistratorHMS.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\tB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lsb/A;", "Lrb/a;", "Lsb/l;", "Lcom/onesignal/core/internal/device/IDeviceService;", "_deviceService", "Ln9/e;", "_applicationService", "<init>", "(Lcom/onesignal/core/internal/device/IDeviceService;Ln9/e;)V", "a", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class A implements p281rb.a, l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f35869d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final IDeviceService f35870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final e f35871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public O<String> f35872c;

    /* JADX INFO: compiled from: PushRegistratorHMS.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lsb/A$a;", "", "<init>", "()V", "", "HMS_CLIENT_APP_ID", "Ljava/lang/String;", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PushRegistratorHMS.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.notifications.internal.registration.impl.PushRegistratorHMS", f = "PushRegistratorHMS.kt", l = {Build.API_LEVELS.API_34}, m = "registerForPush")
    public static final class b extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f35873a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f35875c;

        public b(p045cd.b<? super b> bVar) {
            super(bVar);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f35873a = obj;
            this.f35875c |= Integer.MIN_VALUE;
            return A.this.b(this);
        }
    }

    static {
        new a(null);
    }

    public A(@NotNull IDeviceService _deviceService, @NotNull e _applicationService) {
        Intrinsics.checkNotNullParameter(_deviceService, "_deviceService");
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        this.f35870a = _deviceService;
        this.f35871b = _applicationService;
    }

    @Override // p297sb.l
    @Nullable
    public final Object a(@Nullable String str) {
        O<String> o10 = this.f35872c;
        if (o10 != null) {
            o10.b(str);
        }
        return Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p281rb.a
    @Nullable
    public final Object b(@NotNull p045cd.b<? super p281rb.a.C0451a> bVar) {
        b bVar2;
        p281rb.a.C0451a c0451a;
        if (bVar instanceof b) {
            bVar2 = (b) bVar;
            int i10 = bVar2.f35875c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar2.f35875c = i10 - Integer.MIN_VALUE;
            } else {
                bVar2 = new b(bVar);
            }
        } else {
            bVar2 = new b(bVar);
        }
        Object objC = bVar2.f35873a;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar2.f35875c;
        try {
            if (i11 == 0) {
                q.b(objC);
                Context contextF = this.f35871b.f();
                bVar2.f35875c = 1;
                objC = c(contextF, bVar2);
                if (objC == obj) {
                    return obj;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(objC);
            }
            c0451a = (p281rb.a.C0451a) objC;
        } catch (ApiException e10) {
            S9.a.c("HMS ApiException getting Huawei push token!", e10);
            c0451a = new p281rb.a.C0451a(null, e10.getStatusCode() == 907135000 ? SubscriptionStatus.HMS_ARGUMENTS_INVALID : SubscriptionStatus.HMS_API_EXCEPTION_OTHER, false, 4, null);
        }
        Intrinsics.c(c0451a);
        return c0451a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2, types: [T, java.lang.CharSequence, java.lang.String] */
    public final Object c(Context context, c cVar) throws ApiException {
        B b10;
        I i10;
        if (cVar instanceof B) {
            b10 = (B) cVar;
            int i11 = b10.f35879d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                b10.f35879d = i11 - Integer.MIN_VALUE;
            } else {
                b10 = new B(this, cVar);
            }
        } else {
            b10 = new B(this, cVar);
        }
        Object obj = b10.f35877b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = b10.f35879d;
        if (i12 == 0) {
            q.b(obj);
            if (!this.f35870a.b()) {
                return new p281rb.a.C0451a(null, SubscriptionStatus.MISSING_HMS_PUSHKIT_LIBRARY, false, 4, null);
            }
            this.f35872c = new O<>();
            ((AGConnectServicesConfigImpl) AGConnectServicesConfig.d(context)).a("client/app_id");
            p246p8.b bVarA = p246p8.b.a(context);
            I i13 = new I();
            ?? B10 = bVarA.b("HCM");
            i13.f31220a = B10;
            if (!TextUtils.isEmpty(B10)) {
                S9.a.d("Device registered for HMS, push token = " + ((String) i13.f31220a), null);
                return new p281rb.a.C0451a((String) i13.f31220a, SubscriptionStatus.SUBSCRIBED, false, 4, null);
            }
            C c10 = new C(i13, this, null);
            b10.f35876a = i13;
            b10.f35879d = 1;
            if (V0.b(30000L, c10, b10) == coroutineSingletons) {
                return coroutineSingletons;
            }
            i10 = i13;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = b10.f35876a;
            q.b(obj);
        }
        if (i10.f31220a == 0) {
            S9.a.i("HmsMessageServiceOneSignal.onNewToken timed out.", null);
            return new p281rb.a.C0451a(null, SubscriptionStatus.HMS_TOKEN_TIMEOUT, false, 4, null);
        }
        S9.a.b("HMS registered with ID:" + ((String) i10.f31220a));
        return new p281rb.a.C0451a((String) i10.f31220a, SubscriptionStatus.SUBSCRIBED, false, 4, null);
    }
}
