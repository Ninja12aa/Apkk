package Tb;

import com.onesignal.common.NetworkUtils;
import com.onesignal.core.internal.operations.ExecutionResult;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import okhttp3.internal.ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoginUserFromSubscriptionOperationExecutor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\fB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"LTb/f;", "LE9/b;", "LJb/c;", "_subscriptionBackend", "LPb/b;", "_identityModelStore", "LWb/b;", "_propertiesModelStore", "Lu9/d;", "_identityVerificationService", "<init>", "(LJb/c;LPb/b;LWb/b;Lu9/d;)V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class f implements E9.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f8072e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Jb.c f8073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Pb.b f8074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Wb.b f8075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p327u9.d f8076d;

    /* JADX INFO: compiled from: LoginUserFromSubscriptionOperationExecutor.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LTb/f$a;", "", "<init>", "()V", "", "LOGIN_USER_FROM_SUBSCRIPTION_USER", "Ljava/lang/String;", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: LoginUserFromSubscriptionOperationExecutor.kt */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8077a;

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
            f8077a = iArr;
        }
    }

    static {
        new a(null);
    }

    public f(@NotNull Jb.c _subscriptionBackend, @NotNull Pb.b _identityModelStore, @NotNull Wb.b _propertiesModelStore, @NotNull p327u9.d _identityVerificationService) {
        Intrinsics.checkNotNullParameter(_subscriptionBackend, "_subscriptionBackend");
        Intrinsics.checkNotNullParameter(_identityModelStore, "_identityModelStore");
        Intrinsics.checkNotNullParameter(_propertiesModelStore, "_propertiesModelStore");
        Intrinsics.checkNotNullParameter(_identityVerificationService, "_identityVerificationService");
        this.f8073a = _subscriptionBackend;
        this.f8074b = _identityModelStore;
        this.f8075c = _propertiesModelStore;
        this.f8076d = _identityVerificationService;
    }

    @Override // E9.b
    @Nullable
    public final Object a(@NotNull List<? extends E9.e> list, @NotNull p045cd.b<? super E9.a> bVar) throws Exception {
        S9.a.b("LoginUserFromSubscriptionOperationExecutor(operation: " + list + ')');
        p327u9.d dVar = this.f8076d;
        if (dVar.c() && dVar.b()) {
            S9.a.i("LoginUserFromSubscriptionOperation is not supported when identity verification is enabled. Dropping.", null);
            return new E9.a(ExecutionResult.FAIL_NORETRY, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
        }
        if (((ArrayList) list).size() > 1) {
            throw new Exception("Only supports one operation! Attempted operations:\n" + list);
        }
        E9.e eVar = (E9.e) CollectionsKt.I(list);
        if (eVar instanceof Sb.e) {
            return c((Sb.e) eVar, (p077ed.c) bVar);
        }
        throw new Exception("Unrecognized operation: " + eVar);
    }

    @Override // E9.b
    @NotNull
    public final List<String> b() {
        return C2979o.c("login-user-from-subscription");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object c(Sb.e eVar, p077ed.c cVar) {
        g gVar;
        f fVar;
        Sb.e eVar2;
        if (cVar instanceof g) {
            gVar = (g) cVar;
            int i10 = gVar.f8082e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f8082e = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(this, cVar);
            }
        } else {
            gVar = new g(this, cVar);
        }
        Object objE = gVar.f8080c;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = gVar.f8082e;
        try {
            if (i11 == 0) {
                kotlin.q.b(objE);
                Jb.c cVar2 = this.f8073a;
                String appId = eVar.getAppId();
                String subscriptionId = eVar.getSubscriptionId();
                gVar.f8078a = this;
                gVar.f8079b = eVar;
                gVar.f8082e = 1;
                objE = cVar2.e(appId, subscriptionId, gVar);
                if (objE == obj) {
                    return obj;
                }
                fVar = this;
                eVar2 = eVar;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                eVar2 = gVar.f8079b;
                fVar = gVar.f8078a;
                kotlin.q.b(objE);
            }
            String str = (String) ((Map) objE).get("onesignal_id");
            if (str == null) {
                str = null;
            }
            if (str == null) {
                S9.a.i("Subscription " + eVar2.getSubscriptionId() + " has no onesignal_id!", null);
                return new E9.a(ExecutionResult.FAIL_NORETRY, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(eVar2.getOnesignalId(), str);
            Pb.a aVarF = fVar.f8074b.f();
            Wb.a aVarF2 = fVar.f8075c.f();
            if (Intrinsics.a(aVarF.getOnesignalId(), eVar2.getOnesignalId())) {
                p136i9.g.f0(aVarF, "onesignal_id", str, "HYDRATE", 8);
            }
            if (Intrinsics.a(aVarF2.getOnesignalId(), eVar2.getOnesignalId())) {
                p136i9.g.f0(aVarF2, "onesignalId", str, "HYDRATE", 8);
            }
            return new E9.a(ExecutionResult.SUCCESS, linkedHashMap, C2979o.c(new Sb.i(eVar2.getAppId(), str, eVar2.getExternalId())), null, null, null, null, 120, null);
        } catch (p120h9.a e10) {
            NetworkUtils.f25603a.getClass();
            int i12 = b.f8077a[NetworkUtils.a(e10.f28705a).ordinal()];
            if (i12 != 1) {
                return i12 != 2 ? new E9.a(ExecutionResult.FAIL_NORETRY, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null) : new E9.a(ExecutionResult.FAIL_UNAUTHORIZED, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
            }
            return new E9.a(ExecutionResult.FAIL_RETRY, null, null, e10.f28707c, null, null, null, 118, null);
        }
    }
}
