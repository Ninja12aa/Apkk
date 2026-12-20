package Tb;

import com.appsflyer.AdRevenueScheme;
import com.onesignal.common.NetworkUtils;
import com.onesignal.core.internal.operations.ExecutionResult;
import com.onesignal.debug.LogLevel;
import com.onesignal.user.internal.backend.SubscriptionObjectType;
import com.onesignal.user.internal.subscriptions.SubscriptionStatus;
import com.onesignal.user.internal.subscriptions.SubscriptionType;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okhttp3.internal.ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RefreshUserOperationExecutor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0016BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"LTb/n;", "LE9/b;", "LJb/d;", "_userBackend", "LPb/b;", "_identityModelStore", "LWb/b;", "_propertiesModelStore", "LYb/e;", "_subscriptionsModelStore", "Lt9/b;", "_configModelStore", "LLb/a;", "_buildUserService", "LVb/a;", "_newRecordState", "LQb/c;", "_jwtTokenStore", "Lu9/d;", "_identityVerificationService", "<init>", "(LJb/d;LPb/b;LWb/b;LYb/e;Lt9/b;LLb/a;LVb/a;LQb/c;Lu9/d;)V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class n implements E9.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f8120j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Jb.d f8121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Pb.b f8122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Wb.b f8123c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Yb.e f8124d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final p311t9.b f8125e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final Lb.a f8126f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final Vb.a f8127g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final Qb.c f8128h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final p327u9.d f8129i;

    /* JADX INFO: compiled from: RefreshUserOperationExecutor.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LTb/n$a;", "", "<init>", "()V", "", "REFRESH_USER", "Ljava/lang/String;", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: RefreshUserOperationExecutor.kt */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8130a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f8131b;

        static {
            int[] iArr = new int[SubscriptionObjectType.values().length];
            try {
                iArr[SubscriptionObjectType.EMAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SubscriptionObjectType.SMS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f8130a = iArr;
            int[] iArr2 = new int[NetworkUtils.ResponseStatusType.values().length];
            try {
                iArr2[NetworkUtils.ResponseStatusType.RETRYABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[NetworkUtils.ResponseStatusType.UNAUTHORIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[NetworkUtils.ResponseStatusType.MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f8131b = iArr2;
        }
    }

    static {
        new a(null);
    }

    public n(@NotNull Jb.d _userBackend, @NotNull Pb.b _identityModelStore, @NotNull Wb.b _propertiesModelStore, @NotNull Yb.e _subscriptionsModelStore, @NotNull p311t9.b _configModelStore, @NotNull Lb.a _buildUserService, @NotNull Vb.a _newRecordState, @NotNull Qb.c _jwtTokenStore, @NotNull p327u9.d _identityVerificationService) {
        Intrinsics.checkNotNullParameter(_userBackend, "_userBackend");
        Intrinsics.checkNotNullParameter(_identityModelStore, "_identityModelStore");
        Intrinsics.checkNotNullParameter(_propertiesModelStore, "_propertiesModelStore");
        Intrinsics.checkNotNullParameter(_subscriptionsModelStore, "_subscriptionsModelStore");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(_buildUserService, "_buildUserService");
        Intrinsics.checkNotNullParameter(_newRecordState, "_newRecordState");
        Intrinsics.checkNotNullParameter(_jwtTokenStore, "_jwtTokenStore");
        Intrinsics.checkNotNullParameter(_identityVerificationService, "_identityVerificationService");
        this.f8121a = _userBackend;
        this.f8122b = _identityModelStore;
        this.f8123c = _propertiesModelStore;
        this.f8124d = _subscriptionsModelStore;
        this.f8125e = _configModelStore;
        this.f8126f = _buildUserService;
        this.f8127g = _newRecordState;
        this.f8128h = _jwtTokenStore;
        this.f8129i = _identityVerificationService;
    }

    @Override // E9.b
    @Nullable
    public final Object a(@NotNull List<? extends E9.e> list, @NotNull p045cd.b<? super E9.a> bVar) throws Exception {
        S9.a.f(LogLevel.DEBUG, "RefreshUserOperationExecutor(operation: " + list + ')');
        if (!list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!(((E9.e) it.next()) instanceof Sb.i)) {
                    throw new Exception("Unrecognized operation(s)! Attempted operations:\n" + list);
                }
            }
        }
        E9.e eVar = (E9.e) CollectionsKt.I(list);
        if (eVar instanceof Sb.i) {
            return d((Sb.i) eVar, (p077ed.c) bVar);
        }
        throw new Exception("Unrecognized operation: " + eVar);
    }

    @Override // E9.b
    @NotNull
    public final List<String> b() {
        return C2979o.c("refresh-user");
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0045  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Sb.r c(Sb.i iVar, Jb.h hVar, String str) {
        boolean z10;
        Yb.d dVar = (Yb.d) this.f8124d.n(str);
        if (dVar == null || dVar.getType() != SubscriptionType.PUSH) {
            return null;
        }
        Ub.c.f8394e.getClass();
        Pair pairA = Ub.c.a.a(dVar);
        boolean zBooleanValue = ((Boolean) pairA.f31174a).booleanValue();
        SubscriptionStatus subscriptionStatus = (SubscriptionStatus) pairA.f31175b;
        Boolean bool = Boolean.TRUE;
        Boolean bool2 = hVar.f3876d;
        boolean zA = Intrinsics.a(bool2, bool);
        boolean z11 = false;
        Integer num = hVar.f3877e;
        if (zA) {
            if ((num != null ? num.intValue() : 0) > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        SubscriptionStatus.INSTANCE.getClass();
        boolean z12 = SubscriptionStatus.Companion.b(num) != null;
        if (zBooleanValue && !z10 && !z12) {
            z11 = true;
        }
        if (!z11) {
            return null;
        }
        S9.a.d("RefreshUserOperationExecutor: push subscription " + str + " diverged from server (server enabled=" + bool2 + " notificationTypes=" + num + "; local opted-in and SUBSCRIBED). Enqueuing follow-up update-subscription op to re-assert local truth via PATCH /subscriptions/{id}.", null);
        return new Sb.r(iVar.getAppId(), iVar.getOnesignalId(), this.f8122b.f().getExternalId(), str, dVar.getType(), zBooleanValue, dVar.getAddress(), subscriptionStatus);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0236 A[Catch: a -> 0x0038, TryCatch #1 {a -> 0x0038, blocks: (B:13:0x0034, B:24:0x006c, B:26:0x0084, B:28:0x009d, B:30:0x00a6, B:31:0x00ae, B:33:0x00b4, B:34:0x00c6, B:36:0x00de, B:37:0x00e6, B:39:0x00ea, B:40:0x00ef, B:42:0x00f3, B:43:0x00fb, B:45:0x0101, B:47:0x010d, B:48:0x0120, B:49:0x014d, B:51:0x0153, B:55:0x016e, B:57:0x0177, B:59:0x0182, B:62:0x019d, B:65:0x01a5, B:67:0x01b2, B:74:0x01cf, B:77:0x01d8, B:80:0x01e1, B:83:0x01ea, B:86:0x01f3, B:88:0x01fe, B:89:0x0202, B:92:0x020c, B:63:0x01a0, B:64:0x01a3, B:58:0x017c, B:96:0x021a, B:98:0x0222, B:99:0x0225, B:101:0x0236, B:103:0x023f), top: B:130:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:102:0x023d  */
    /* JADX WARN: Code duplicated, block: B:110:0x026d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x026f  */
    /* JADX WARN: Code duplicated, block: B:113:0x0272  */
    /* JADX WARN: Code duplicated, block: B:114:0x0286  */
    /* JADX WARN: Code duplicated, block: B:122:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:123:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:125:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:126:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:133:0x010d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x00fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0084 A[Catch: a -> 0x0038, TryCatch #1 {a -> 0x0038, blocks: (B:13:0x0034, B:24:0x006c, B:26:0x0084, B:28:0x009d, B:30:0x00a6, B:31:0x00ae, B:33:0x00b4, B:34:0x00c6, B:36:0x00de, B:37:0x00e6, B:39:0x00ea, B:40:0x00ef, B:42:0x00f3, B:43:0x00fb, B:45:0x0101, B:47:0x010d, B:48:0x0120, B:49:0x014d, B:51:0x0153, B:55:0x016e, B:57:0x0177, B:59:0x0182, B:62:0x019d, B:65:0x01a5, B:67:0x01b2, B:74:0x01cf, B:77:0x01d8, B:80:0x01e1, B:83:0x01ea, B:86:0x01f3, B:88:0x01fe, B:89:0x0202, B:92:0x020c, B:63:0x01a0, B:64:0x01a3, B:58:0x017c, B:96:0x021a, B:98:0x0222, B:99:0x0225, B:101:0x0236, B:103:0x023f), top: B:130:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x009d A[Catch: a -> 0x0038, TRY_LEAVE, TryCatch #1 {a -> 0x0038, blocks: (B:13:0x0034, B:24:0x006c, B:26:0x0084, B:28:0x009d, B:30:0x00a6, B:31:0x00ae, B:33:0x00b4, B:34:0x00c6, B:36:0x00de, B:37:0x00e6, B:39:0x00ea, B:40:0x00ef, B:42:0x00f3, B:43:0x00fb, B:45:0x0101, B:47:0x010d, B:48:0x0120, B:49:0x014d, B:51:0x0153, B:55:0x016e, B:57:0x0177, B:59:0x0182, B:62:0x019d, B:65:0x01a5, B:67:0x01b2, B:74:0x01cf, B:77:0x01d8, B:80:0x01e1, B:83:0x01ea, B:86:0x01f3, B:88:0x01fe, B:89:0x0202, B:92:0x020c, B:63:0x01a0, B:64:0x01a3, B:58:0x017c, B:96:0x021a, B:98:0x0222, B:99:0x0225, B:101:0x0236, B:103:0x023f), top: B:130:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b4 A[Catch: a -> 0x0038, LOOP:0: B:31:0x00ae->B:33:0x00b4, LOOP_END, TryCatch #1 {a -> 0x0038, blocks: (B:13:0x0034, B:24:0x006c, B:26:0x0084, B:28:0x009d, B:30:0x00a6, B:31:0x00ae, B:33:0x00b4, B:34:0x00c6, B:36:0x00de, B:37:0x00e6, B:39:0x00ea, B:40:0x00ef, B:42:0x00f3, B:43:0x00fb, B:45:0x0101, B:47:0x010d, B:48:0x0120, B:49:0x014d, B:51:0x0153, B:55:0x016e, B:57:0x0177, B:59:0x0182, B:62:0x019d, B:65:0x01a5, B:67:0x01b2, B:74:0x01cf, B:77:0x01d8, B:80:0x01e1, B:83:0x01ea, B:86:0x01f3, B:88:0x01fe, B:89:0x0202, B:92:0x020c, B:63:0x01a0, B:64:0x01a3, B:58:0x017c, B:96:0x021a, B:98:0x0222, B:99:0x0225, B:101:0x0236, B:103:0x023f), top: B:130:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00de A[Catch: a -> 0x0038, TryCatch #1 {a -> 0x0038, blocks: (B:13:0x0034, B:24:0x006c, B:26:0x0084, B:28:0x009d, B:30:0x00a6, B:31:0x00ae, B:33:0x00b4, B:34:0x00c6, B:36:0x00de, B:37:0x00e6, B:39:0x00ea, B:40:0x00ef, B:42:0x00f3, B:43:0x00fb, B:45:0x0101, B:47:0x010d, B:48:0x0120, B:49:0x014d, B:51:0x0153, B:55:0x016e, B:57:0x0177, B:59:0x0182, B:62:0x019d, B:65:0x01a5, B:67:0x01b2, B:74:0x01cf, B:77:0x01d8, B:80:0x01e1, B:83:0x01ea, B:86:0x01f3, B:88:0x01fe, B:89:0x0202, B:92:0x020c, B:63:0x01a0, B:64:0x01a3, B:58:0x017c, B:96:0x021a, B:98:0x0222, B:99:0x0225, B:101:0x0236, B:103:0x023f), top: B:130:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ea A[Catch: a -> 0x0038, TryCatch #1 {a -> 0x0038, blocks: (B:13:0x0034, B:24:0x006c, B:26:0x0084, B:28:0x009d, B:30:0x00a6, B:31:0x00ae, B:33:0x00b4, B:34:0x00c6, B:36:0x00de, B:37:0x00e6, B:39:0x00ea, B:40:0x00ef, B:42:0x00f3, B:43:0x00fb, B:45:0x0101, B:47:0x010d, B:48:0x0120, B:49:0x014d, B:51:0x0153, B:55:0x016e, B:57:0x0177, B:59:0x0182, B:62:0x019d, B:65:0x01a5, B:67:0x01b2, B:74:0x01cf, B:77:0x01d8, B:80:0x01e1, B:83:0x01ea, B:86:0x01f3, B:88:0x01fe, B:89:0x0202, B:92:0x020c, B:63:0x01a0, B:64:0x01a3, B:58:0x017c, B:96:0x021a, B:98:0x0222, B:99:0x0225, B:101:0x0236, B:103:0x023f), top: B:130:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00f3 A[Catch: a -> 0x0038, TryCatch #1 {a -> 0x0038, blocks: (B:13:0x0034, B:24:0x006c, B:26:0x0084, B:28:0x009d, B:30:0x00a6, B:31:0x00ae, B:33:0x00b4, B:34:0x00c6, B:36:0x00de, B:37:0x00e6, B:39:0x00ea, B:40:0x00ef, B:42:0x00f3, B:43:0x00fb, B:45:0x0101, B:47:0x010d, B:48:0x0120, B:49:0x014d, B:51:0x0153, B:55:0x016e, B:57:0x0177, B:59:0x0182, B:62:0x019d, B:65:0x01a5, B:67:0x01b2, B:74:0x01cf, B:77:0x01d8, B:80:0x01e1, B:83:0x01ea, B:86:0x01f3, B:88:0x01fe, B:89:0x0202, B:92:0x020c, B:63:0x01a0, B:64:0x01a3, B:58:0x017c, B:96:0x021a, B:98:0x0222, B:99:0x0225, B:101:0x0236, B:103:0x023f), top: B:130:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0101 A[Catch: a -> 0x0038, TryCatch #1 {a -> 0x0038, blocks: (B:13:0x0034, B:24:0x006c, B:26:0x0084, B:28:0x009d, B:30:0x00a6, B:31:0x00ae, B:33:0x00b4, B:34:0x00c6, B:36:0x00de, B:37:0x00e6, B:39:0x00ea, B:40:0x00ef, B:42:0x00f3, B:43:0x00fb, B:45:0x0101, B:47:0x010d, B:48:0x0120, B:49:0x014d, B:51:0x0153, B:55:0x016e, B:57:0x0177, B:59:0x0182, B:62:0x019d, B:65:0x01a5, B:67:0x01b2, B:74:0x01cf, B:77:0x01d8, B:80:0x01e1, B:83:0x01ea, B:86:0x01f3, B:88:0x01fe, B:89:0x0202, B:92:0x020c, B:63:0x01a0, B:64:0x01a3, B:58:0x017c, B:96:0x021a, B:98:0x0222, B:99:0x0225, B:101:0x0236, B:103:0x023f), top: B:130:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0153 A[Catch: a -> 0x0038, TRY_LEAVE, TryCatch #1 {a -> 0x0038, blocks: (B:13:0x0034, B:24:0x006c, B:26:0x0084, B:28:0x009d, B:30:0x00a6, B:31:0x00ae, B:33:0x00b4, B:34:0x00c6, B:36:0x00de, B:37:0x00e6, B:39:0x00ea, B:40:0x00ef, B:42:0x00f3, B:43:0x00fb, B:45:0x0101, B:47:0x010d, B:48:0x0120, B:49:0x014d, B:51:0x0153, B:55:0x016e, B:57:0x0177, B:59:0x0182, B:62:0x019d, B:65:0x01a5, B:67:0x01b2, B:74:0x01cf, B:77:0x01d8, B:80:0x01e1, B:83:0x01ea, B:86:0x01f3, B:88:0x01fe, B:89:0x0202, B:92:0x020c, B:63:0x01a0, B:64:0x01a3, B:58:0x017c, B:96:0x021a, B:98:0x0222, B:99:0x0225, B:101:0x0236, B:103:0x023f), top: B:130:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x016c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0177 A[Catch: a -> 0x0038, TryCatch #1 {a -> 0x0038, blocks: (B:13:0x0034, B:24:0x006c, B:26:0x0084, B:28:0x009d, B:30:0x00a6, B:31:0x00ae, B:33:0x00b4, B:34:0x00c6, B:36:0x00de, B:37:0x00e6, B:39:0x00ea, B:40:0x00ef, B:42:0x00f3, B:43:0x00fb, B:45:0x0101, B:47:0x010d, B:48:0x0120, B:49:0x014d, B:51:0x0153, B:55:0x016e, B:57:0x0177, B:59:0x0182, B:62:0x019d, B:65:0x01a5, B:67:0x01b2, B:74:0x01cf, B:77:0x01d8, B:80:0x01e1, B:83:0x01ea, B:86:0x01f3, B:88:0x01fe, B:89:0x0202, B:92:0x020c, B:63:0x01a0, B:64:0x01a3, B:58:0x017c, B:96:0x021a, B:98:0x0222, B:99:0x0225, B:101:0x0236, B:103:0x023f), top: B:130:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x017c A[Catch: a -> 0x0038, TryCatch #1 {a -> 0x0038, blocks: (B:13:0x0034, B:24:0x006c, B:26:0x0084, B:28:0x009d, B:30:0x00a6, B:31:0x00ae, B:33:0x00b4, B:34:0x00c6, B:36:0x00de, B:37:0x00e6, B:39:0x00ea, B:40:0x00ef, B:42:0x00f3, B:43:0x00fb, B:45:0x0101, B:47:0x010d, B:48:0x0120, B:49:0x014d, B:51:0x0153, B:55:0x016e, B:57:0x0177, B:59:0x0182, B:62:0x019d, B:65:0x01a5, B:67:0x01b2, B:74:0x01cf, B:77:0x01d8, B:80:0x01e1, B:83:0x01ea, B:86:0x01f3, B:88:0x01fe, B:89:0x0202, B:92:0x020c, B:63:0x01a0, B:64:0x01a3, B:58:0x017c, B:96:0x021a, B:98:0x0222, B:99:0x0225, B:101:0x0236, B:103:0x023f), top: B:130:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x019b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x019d A[Catch: a -> 0x0038, TryCatch #1 {a -> 0x0038, blocks: (B:13:0x0034, B:24:0x006c, B:26:0x0084, B:28:0x009d, B:30:0x00a6, B:31:0x00ae, B:33:0x00b4, B:34:0x00c6, B:36:0x00de, B:37:0x00e6, B:39:0x00ea, B:40:0x00ef, B:42:0x00f3, B:43:0x00fb, B:45:0x0101, B:47:0x010d, B:48:0x0120, B:49:0x014d, B:51:0x0153, B:55:0x016e, B:57:0x0177, B:59:0x0182, B:62:0x019d, B:65:0x01a5, B:67:0x01b2, B:74:0x01cf, B:77:0x01d8, B:80:0x01e1, B:83:0x01ea, B:86:0x01f3, B:88:0x01fe, B:89:0x0202, B:92:0x020c, B:63:0x01a0, B:64:0x01a3, B:58:0x017c, B:96:0x021a, B:98:0x0222, B:99:0x0225, B:101:0x0236, B:103:0x023f), top: B:130:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x01a0 A[Catch: a -> 0x0038, TryCatch #1 {a -> 0x0038, blocks: (B:13:0x0034, B:24:0x006c, B:26:0x0084, B:28:0x009d, B:30:0x00a6, B:31:0x00ae, B:33:0x00b4, B:34:0x00c6, B:36:0x00de, B:37:0x00e6, B:39:0x00ea, B:40:0x00ef, B:42:0x00f3, B:43:0x00fb, B:45:0x0101, B:47:0x010d, B:48:0x0120, B:49:0x014d, B:51:0x0153, B:55:0x016e, B:57:0x0177, B:59:0x0182, B:62:0x019d, B:65:0x01a5, B:67:0x01b2, B:74:0x01cf, B:77:0x01d8, B:80:0x01e1, B:83:0x01ea, B:86:0x01f3, B:88:0x01fe, B:89:0x0202, B:92:0x020c, B:63:0x01a0, B:64:0x01a3, B:58:0x017c, B:96:0x021a, B:98:0x0222, B:99:0x0225, B:101:0x0236, B:103:0x023f), top: B:130:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01a3 A[Catch: a -> 0x0038, TryCatch #1 {a -> 0x0038, blocks: (B:13:0x0034, B:24:0x006c, B:26:0x0084, B:28:0x009d, B:30:0x00a6, B:31:0x00ae, B:33:0x00b4, B:34:0x00c6, B:36:0x00de, B:37:0x00e6, B:39:0x00ea, B:40:0x00ef, B:42:0x00f3, B:43:0x00fb, B:45:0x0101, B:47:0x010d, B:48:0x0120, B:49:0x014d, B:51:0x0153, B:55:0x016e, B:57:0x0177, B:59:0x0182, B:62:0x019d, B:65:0x01a5, B:67:0x01b2, B:74:0x01cf, B:77:0x01d8, B:80:0x01e1, B:83:0x01ea, B:86:0x01f3, B:88:0x01fe, B:89:0x0202, B:92:0x020c, B:63:0x01a0, B:64:0x01a3, B:58:0x017c, B:96:0x021a, B:98:0x0222, B:99:0x0225, B:101:0x0236, B:103:0x023f), top: B:130:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x01b2 A[Catch: a -> 0x0038, TryCatch #1 {a -> 0x0038, blocks: (B:13:0x0034, B:24:0x006c, B:26:0x0084, B:28:0x009d, B:30:0x00a6, B:31:0x00ae, B:33:0x00b4, B:34:0x00c6, B:36:0x00de, B:37:0x00e6, B:39:0x00ea, B:40:0x00ef, B:42:0x00f3, B:43:0x00fb, B:45:0x0101, B:47:0x010d, B:48:0x0120, B:49:0x014d, B:51:0x0153, B:55:0x016e, B:57:0x0177, B:59:0x0182, B:62:0x019d, B:65:0x01a5, B:67:0x01b2, B:74:0x01cf, B:77:0x01d8, B:80:0x01e1, B:83:0x01ea, B:86:0x01f3, B:88:0x01fe, B:89:0x0202, B:92:0x020c, B:63:0x01a0, B:64:0x01a3, B:58:0x017c, B:96:0x021a, B:98:0x0222, B:99:0x0225, B:101:0x0236, B:103:0x023f), top: B:130:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:70:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:72:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:73:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:79:0x01df  */
    /* JADX WARN: Code duplicated, block: B:82:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:85:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:88:0x01fe A[Catch: a -> 0x0038, TryCatch #1 {a -> 0x0038, blocks: (B:13:0x0034, B:24:0x006c, B:26:0x0084, B:28:0x009d, B:30:0x00a6, B:31:0x00ae, B:33:0x00b4, B:34:0x00c6, B:36:0x00de, B:37:0x00e6, B:39:0x00ea, B:40:0x00ef, B:42:0x00f3, B:43:0x00fb, B:45:0x0101, B:47:0x010d, B:48:0x0120, B:49:0x014d, B:51:0x0153, B:55:0x016e, B:57:0x0177, B:59:0x0182, B:62:0x019d, B:65:0x01a5, B:67:0x01b2, B:74:0x01cf, B:77:0x01d8, B:80:0x01e1, B:83:0x01ea, B:86:0x01f3, B:88:0x01fe, B:89:0x0202, B:92:0x020c, B:63:0x01a0, B:64:0x01a3, B:58:0x017c, B:96:0x021a, B:98:0x0222, B:99:0x0225, B:101:0x0236, B:103:0x023f), top: B:130:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0202 A[Catch: a -> 0x0038, TryCatch #1 {a -> 0x0038, blocks: (B:13:0x0034, B:24:0x006c, B:26:0x0084, B:28:0x009d, B:30:0x00a6, B:31:0x00ae, B:33:0x00b4, B:34:0x00c6, B:36:0x00de, B:37:0x00e6, B:39:0x00ea, B:40:0x00ef, B:42:0x00f3, B:43:0x00fb, B:45:0x0101, B:47:0x010d, B:48:0x0120, B:49:0x014d, B:51:0x0153, B:55:0x016e, B:57:0x0177, B:59:0x0182, B:62:0x019d, B:65:0x01a5, B:67:0x01b2, B:74:0x01cf, B:77:0x01d8, B:80:0x01e1, B:83:0x01ea, B:86:0x01f3, B:88:0x01fe, B:89:0x0202, B:92:0x020c, B:63:0x01a0, B:64:0x01a3, B:58:0x017c, B:96:0x021a, B:98:0x0222, B:99:0x0225, B:101:0x0236, B:103:0x023f), top: B:130:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object d(Sb.i iVar, p077ed.c cVar) {
        o oVar;
        n nVar;
        int i10;
        int i11;
        Jb.a aVar;
        Pb.a aVar2;
        Wb.a aVar3;
        String value;
        String str;
        Map<String, String> map;
        String pushSubscriptionId;
        ArrayList arrayList;
        Sb.r rVarC;
        List listC;
        Yb.d dVar;
        Yb.d dVar2;
        String str2;
        Integer num;
        int value2;
        int i12;
        SubscriptionType subscriptionType;
        boolean z10;
        String str3;
        String str4;
        String str5;
        String str6;
        boolean z11;
        Sb.i iVar2 = iVar;
        if (cVar instanceof o) {
            oVar = (o) cVar;
            int i13 = oVar.f8136e;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                oVar.f8136e = i13 - Integer.MIN_VALUE;
            } else {
                oVar = new o(this, cVar);
            }
        } else {
            oVar = new o(this, cVar);
        }
        o oVar2 = oVar;
        Object objB = oVar2.f8134c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i14 = oVar2.f8136e;
        if (i14 != 0) {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            iVar2 = oVar2.f8133b;
            nVar = oVar2.f8132a;
            try {
                kotlin.q.b(objB);
                aVar = (Jb.a) objB;
                if (!Intrinsics.a(iVar2.getOnesignalId(), nVar.f8122b.f().getOnesignalId())) {
                    return new E9.a(ExecutionResult.SUCCESS, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
                }
                aVar2 = new Pb.a();
                Map<String, String> map2 = aVar.f3856a;
                Jb.f fVar = aVar.f3857b;
                for (Map.Entry<String, String> entry : map2.entrySet()) {
                    aVar2.put(entry.getKey(), entry.getValue());
                }
                aVar3 = new Wb.a();
                String value3 = iVar2.getOnesignalId();
                Intrinsics.checkNotNullParameter(value3, "value");
                p136i9.g.f0(aVar3, "onesignalId", value3, null, 12);
                value = fVar.f3867d;
                if (value != null) {
                    Intrinsics.checkNotNullParameter(value, "value");
                    p136i9.g.f0(aVar3, AdRevenueScheme.COUNTRY, value, null, 12);
                }
                str = fVar.f3865b;
                if (str != null) {
                    p136i9.g.e0(aVar3, "language", str, null, 12);
                }
                map = fVar.f3864a;
                if (map != null) {
                    for (Map.Entry<String, String> entry2 : map.entrySet()) {
                        if (entry2.getValue() != null) {
                            p136i9.f<String> tags = aVar3.getTags();
                            String key = entry2.getKey();
                            String value4 = entry2.getValue();
                            Intrinsics.c(value4);
                            tags.put(key, value4);
                        }
                    }
                }
                p041c9.o.f16555a.getClass();
                String id2 = ZoneId.systemDefault().getId();
                Intrinsics.c(id2);
                p136i9.g.e0(aVar3, "timezone", id2, null, 12);
                pushSubscriptionId = nVar.f8125e.f().getPushSubscriptionId();
                arrayList = new ArrayList();
                rVarC = null;
                for (Jb.h hVar : aVar.f3858c) {
                    dVar2 = new Yb.d();
                    String str7 = hVar.f3873a;
                    Intrinsics.c(str7);
                    dVar2.W(str7);
                    str2 = hVar.f3875c;
                    if (str2 == null) {
                        str2 = "";
                    }
                    dVar2.h0(str2);
                    SubscriptionStatus.Companion companion = SubscriptionStatus.INSTANCE;
                    num = hVar.f3877e;
                    if (num != null) {
                        value2 = num.intValue();
                    } else {
                        value2 = SubscriptionStatus.SUBSCRIBED.getValue();
                    }
                    companion.getClass();
                    dVar2.n0(SubscriptionStatus.Companion.a(value2));
                    SubscriptionObjectType subscriptionObjectType = hVar.f3874b;
                    Intrinsics.c(subscriptionObjectType);
                    i12 = b.f8130a[subscriptionObjectType.ordinal()];
                    if (i12 != 1) {
                        subscriptionType = SubscriptionType.EMAIL;
                    } else if (i12 != 2) {
                        subscriptionType = SubscriptionType.PUSH;
                    } else {
                        subscriptionType = SubscriptionType.SMS;
                    }
                    dVar2.o0(subscriptionType);
                    if (dVar2.getStatus() == SubscriptionStatus.UNSUBSCRIBE) {
                        z10 = false;
                    } else {
                        if (SubscriptionStatus.Companion.b(new Integer(dVar2.getStatus().getValue())) != null) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z11) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                    }
                    dVar2.l0(z10);
                    str3 = hVar.f3878f;
                    if (str3 == null) {
                        str3 = "";
                    }
                    dVar2.m0(str3);
                    str4 = hVar.f3880h;
                    if (str4 == null) {
                        str4 = "";
                    }
                    dVar2.k0(str4);
                    str5 = hVar.f3883k;
                    if (str5 == null) {
                        str5 = "";
                    }
                    dVar2.j0(str5);
                    str6 = hVar.f3884l;
                    if (str6 == null) {
                        str6 = "";
                    }
                    dVar2.i0(str6);
                    if (dVar2.getType() != SubscriptionType.PUSH) {
                        arrayList.add(dVar2);
                    } else if (!Intrinsics.a(hVar.f3873a, pushSubscriptionId) && rVarC == null) {
                        nVar.e(hVar, pushSubscriptionId);
                        rVarC = nVar.c(iVar2, hVar, pushSubscriptionId);
                    }
                }
                Yb.e eVar = nVar.f8124d;
                if (pushSubscriptionId != null && (dVar = (Yb.d) eVar.n(pushSubscriptionId)) != null) {
                    arrayList.add(dVar);
                }
                nVar.f8122b.l(aVar2, "HYDRATE");
                nVar.f8123c.l(aVar3, "HYDRATE");
                eVar.I("HYDRATE", arrayList);
                ExecutionResult executionResult = ExecutionResult.SUCCESS;
                if (rVarC != null) {
                    listC = C2979o.c(rVarC);
                } else {
                    listC = null;
                }
                return new E9.a(executionResult, null, listC, null, null, null, null, 122, null);
            } catch (p120h9.a e10) {
                e = e10;
                NetworkUtils.f25603a.getClass();
                i10 = e.f28705a;
                i11 = b.f8131b[NetworkUtils.a(i10).ordinal()];
                if (i11 != 1) {
                    return new E9.a(ExecutionResult.FAIL_RETRY, null, null, e.f28707c, null, null, null, 118, null);
                }
                if (i11 != 2) {
                    return new E9.a(ExecutionResult.FAIL_UNAUTHORIZED, null, null, e.f28707c, null, null, null, 118, null);
                }
                if (i11 != 3) {
                    return new E9.a(ExecutionResult.FAIL_NORETRY, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
                }
                if (i10 != 404) {
                }
                ArrayList arrayListA = nVar.f8126f.a(iVar2.getAppId(), iVar2.getOnesignalId());
                return arrayListA == null ? new E9.a(ExecutionResult.FAIL_NORETRY, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null) : new E9.a(ExecutionResult.FAIL_RETRY, null, arrayListA, e.f28707c, null, null, null, 114, null);
            }
        }
        kotlin.q.b(objB);
        d dVarA = Tb.b.a(iVar2, iVar.getOnesignalId(), this.f8128h, this.f8129i);
        try {
            Jb.d dVar3 = this.f8121a;
            String appId = iVar.getAppId();
            String str8 = dVarA.f8066a;
            String str9 = dVarA.f8067b;
            String str10 = dVarA.f8068c;
            oVar2.f8132a = this;
            oVar2.f8133b = iVar2;
            oVar2.f8136e = 1;
            objB = dVar3.b(appId, str8, str9, str10, oVar2);
            if (objB == coroutineSingletons) {
                return coroutineSingletons;
            }
            nVar = this;
            aVar = (Jb.a) objB;
            if (!Intrinsics.a(iVar2.getOnesignalId(), nVar.f8122b.f().getOnesignalId())) {
                return new E9.a(ExecutionResult.SUCCESS, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
            }
            aVar2 = new Pb.a();
            Map<String, String> map3 = aVar.f3856a;
            Jb.f fVar2 = aVar.f3857b;
            while (r7.hasNext()) {
                aVar2.put(entry.getKey(), entry.getValue());
            }
            aVar3 = new Wb.a();
            String value5 = iVar2.getOnesignalId();
            Intrinsics.checkNotNullParameter(value5, "value");
            p136i9.g.f0(aVar3, "onesignalId", value5, null, 12);
            value = fVar2.f3867d;
            if (value != null) {
                Intrinsics.checkNotNullParameter(value, "value");
                p136i9.g.f0(aVar3, AdRevenueScheme.COUNTRY, value, null, 12);
            }
            str = fVar2.f3865b;
            if (str != null) {
                p136i9.g.e0(aVar3, "language", str, null, 12);
            }
            map = fVar2.f3864a;
            if (map != null) {
                while (r3.hasNext()) {
                    if (entry2.getValue() != null) {
                        p136i9.f<String> tags2 = aVar3.getTags();
                        String key2 = entry2.getKey();
                        String value6 = entry2.getValue();
                        Intrinsics.c(value6);
                        tags2.put(key2, value6);
                    }
                }
            }
            p041c9.o.f16555a.getClass();
            String id3 = ZoneId.systemDefault().getId();
            Intrinsics.c(id3);
            p136i9.g.e0(aVar3, "timezone", id3, null, 12);
            pushSubscriptionId = nVar.f8125e.f().getPushSubscriptionId();
            arrayList = new ArrayList();
            rVarC = null;
            while (r0.hasNext()) {
                dVar2 = new Yb.d();
                String str11 = hVar.f3873a;
                Intrinsics.c(str11);
                dVar2.W(str11);
                str2 = hVar.f3875c;
                if (str2 == null) {
                    str2 = "";
                }
                dVar2.h0(str2);
                SubscriptionStatus.Companion companion2 = SubscriptionStatus.INSTANCE;
                num = hVar.f3877e;
                if (num != null) {
                    value2 = num.intValue();
                } else {
                    value2 = SubscriptionStatus.SUBSCRIBED.getValue();
                }
                companion2.getClass();
                dVar2.n0(SubscriptionStatus.Companion.a(value2));
                SubscriptionObjectType subscriptionObjectType2 = hVar.f3874b;
                Intrinsics.c(subscriptionObjectType2);
                i12 = b.f8130a[subscriptionObjectType2.ordinal()];
                if (i12 != 1) {
                    subscriptionType = SubscriptionType.EMAIL;
                } else if (i12 != 2) {
                    subscriptionType = SubscriptionType.PUSH;
                } else {
                    subscriptionType = SubscriptionType.SMS;
                }
                dVar2.o0(subscriptionType);
                if (dVar2.getStatus() == SubscriptionStatus.UNSUBSCRIBE) {
                    z10 = false;
                } else {
                    if (SubscriptionStatus.Companion.b(new Integer(dVar2.getStatus().getValue())) != null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                dVar2.l0(z10);
                str3 = hVar.f3878f;
                if (str3 == null) {
                    str3 = "";
                }
                dVar2.m0(str3);
                str4 = hVar.f3880h;
                if (str4 == null) {
                    str4 = "";
                }
                dVar2.k0(str4);
                str5 = hVar.f3883k;
                if (str5 == null) {
                    str5 = "";
                }
                dVar2.j0(str5);
                str6 = hVar.f3884l;
                if (str6 == null) {
                    str6 = "";
                }
                dVar2.i0(str6);
                if (dVar2.getType() != SubscriptionType.PUSH) {
                    arrayList.add(dVar2);
                } else if (!Intrinsics.a(hVar.f3873a, pushSubscriptionId)) {
                }
            }
            Yb.e eVar2 = nVar.f8124d;
            if (pushSubscriptionId != null) {
                arrayList.add(dVar);
            }
            nVar.f8122b.l(aVar2, "HYDRATE");
            nVar.f8123c.l(aVar3, "HYDRATE");
            eVar2.I("HYDRATE", arrayList);
            ExecutionResult executionResult2 = ExecutionResult.SUCCESS;
            if (rVarC != null) {
                listC = C2979o.c(rVarC);
            } else {
                listC = null;
            }
            return new E9.a(executionResult2, null, listC, null, null, null, null, 122, null);
        } catch (p120h9.a e11) {
            e = e11;
            nVar = this;
            NetworkUtils.f25603a.getClass();
            i10 = e.f28705a;
            i11 = b.f8131b[NetworkUtils.a(i10).ordinal()];
            if (i11 != 1) {
                return new E9.a(ExecutionResult.FAIL_RETRY, null, null, e.f28707c, null, null, null, 118, null);
            }
            if (i11 != 2) {
                return new E9.a(ExecutionResult.FAIL_UNAUTHORIZED, null, null, e.f28707c, null, null, null, 118, null);
            }
            if (i11 != 3) {
                return new E9.a(ExecutionResult.FAIL_NORETRY, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
            }
            if (i10 != 404 && nVar.f8127g.b(iVar2.getOnesignalId())) {
                return new E9.a(ExecutionResult.FAIL_RETRY, null, null, e.f28707c, null, null, null, 118, null);
            }
            ArrayList arrayListA2 = nVar.f8126f.a(iVar2.getAppId(), iVar2.getOnesignalId());
            if (arrayListA2 == null) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(Jb.h hVar, String str) {
        String str2;
        Yb.d dVar = (Yb.d) this.f8124d.n(str);
        Integer num = hVar.f3877e;
        if (dVar == null || num == null) {
            return;
        }
        SubscriptionStatus.INSTANCE.getClass();
        int iIntValue = SubscriptionStatus.Companion.b(num) != null ? num.intValue() : 0;
        if (iIntValue == 0) {
            dVar.remoteDisableClearedByUser = false;
        } else if (dVar.getRemoteDisableClearedByUser()) {
            S9.a.b("RefreshUserOperationExecutor: keeping an opt-in over a stale remote disable report");
            return;
        }
        if (dVar.getRemoteDisabledReason() != iIntValue) {
            if (iIntValue != 0) {
                str2 = "RefreshUserOperationExecutor: recording remote disable " + iIntValue + " for push subscription " + str;
            } else {
                str2 = "RefreshUserOperationExecutor: clearing remote disable " + dVar.getRemoteDisabledReason() + " for push subscription " + str;
            }
            S9.a.b(str2);
            p136i9.g.X(dVar, "remoteDisabledReason", iIntValue, "NORMAL", 8);
        }
    }
}
