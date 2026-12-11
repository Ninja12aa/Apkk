package com.onesignal.user.internal.operations.impl.executors;

import com.onesignal.common.NetworkUtils;
import com.onesignal.core.BuildConfig;
import com.onesignal.core.internal.config.ConfigModelStore;
import com.onesignal.core.internal.config.impl.IdentityVerificationService;
import com.onesignal.core.internal.operations.ExecutionResponse;
import com.onesignal.core.internal.operations.IOperationExecutor;
import com.onesignal.core.internal.operations.Operation;
import com.onesignal.debug.LogLevel;
import com.onesignal.debug.internal.logging.Logging;
import com.onesignal.user.internal.backend.IUserBackendService;
import com.onesignal.user.internal.backend.SubscriptionObjectType;
import com.onesignal.user.internal.builduser.IRebuildUserService;
import com.onesignal.user.internal.identity.IdentityModelStore;
import com.onesignal.user.internal.jwt.JwtTokenStore;
import com.onesignal.user.internal.operations.RefreshUserOperation;
import com.onesignal.user.internal.operations.impl.states.NewRecordsState;
import com.onesignal.user.internal.properties.PropertiesModelStore;
import com.onesignal.user.internal.subscriptions.SubscriptionModelStore;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RefreshUserOperationExecutor.kt */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 '2\u00020\u0001:\u0001'BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0002\u0010\u0014J\"\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0017H\u0002J\u001c\u0010!\u001a\u00020\"2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020#0\u0016H\u0096@¢\u0006\u0002\u0010$J\u0016\u0010%\u001a\u00020\"2\u0006\u0010\u001c\u001a\u00020\u001dH\u0082@¢\u0006\u0002\u0010&R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006("}, d2 = {"Lcom/onesignal/user/internal/operations/impl/executors/RefreshUserOperationExecutor;", "Lcom/onesignal/core/internal/operations/IOperationExecutor;", "_userBackend", "Lcom/onesignal/user/internal/backend/IUserBackendService;", "_identityModelStore", "Lcom/onesignal/user/internal/identity/IdentityModelStore;", "_propertiesModelStore", "Lcom/onesignal/user/internal/properties/PropertiesModelStore;", "_subscriptionsModelStore", "Lcom/onesignal/user/internal/subscriptions/SubscriptionModelStore;", "_configModelStore", "Lcom/onesignal/core/internal/config/ConfigModelStore;", "_buildUserService", "Lcom/onesignal/user/internal/builduser/IRebuildUserService;", "_newRecordState", "Lcom/onesignal/user/internal/operations/impl/states/NewRecordsState;", "_jwtTokenStore", "Lcom/onesignal/user/internal/jwt/JwtTokenStore;", "_identityVerificationService", "Lcom/onesignal/core/internal/config/impl/IdentityVerificationService;", "(Lcom/onesignal/user/internal/backend/IUserBackendService;Lcom/onesignal/user/internal/identity/IdentityModelStore;Lcom/onesignal/user/internal/properties/PropertiesModelStore;Lcom/onesignal/user/internal/subscriptions/SubscriptionModelStore;Lcom/onesignal/core/internal/config/ConfigModelStore;Lcom/onesignal/user/internal/builduser/IRebuildUserService;Lcom/onesignal/user/internal/operations/impl/states/NewRecordsState;Lcom/onesignal/user/internal/jwt/JwtTokenStore;Lcom/onesignal/core/internal/config/impl/IdentityVerificationService;)V", "operations", "", "", "getOperations", "()Ljava/util/List;", "buildPushSelfHealOperationForStuckSubscription", "Lcom/onesignal/user/internal/operations/UpdateSubscriptionOperation;", "op", "Lcom/onesignal/user/internal/operations/RefreshUserOperation;", "serverSubscription", "Lcom/onesignal/user/internal/backend/SubscriptionObject;", "pushSubscriptionId", "execute", "Lcom/onesignal/core/internal/operations/ExecutionResponse;", "Lcom/onesignal/core/internal/operations/Operation;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUser", "(Lcom/onesignal/user/internal/operations/RefreshUserOperation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class RefreshUserOperationExecutor implements IOperationExecutor {
    public static final String REFRESH_USER = "refresh-user";
    private final IRebuildUserService _buildUserService;
    private final ConfigModelStore _configModelStore;
    private final IdentityModelStore _identityModelStore;
    private final IdentityVerificationService _identityVerificationService;
    private final JwtTokenStore _jwtTokenStore;
    private final NewRecordsState _newRecordState;
    private final PropertiesModelStore _propertiesModelStore;
    private final SubscriptionModelStore _subscriptionsModelStore;
    private final IUserBackendService _userBackend;

    /* compiled from: RefreshUserOperationExecutor.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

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
            $EnumSwitchMapping$0 = iArr;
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
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public RefreshUserOperationExecutor(IUserBackendService _userBackend, IdentityModelStore _identityModelStore, PropertiesModelStore _propertiesModelStore, SubscriptionModelStore _subscriptionsModelStore, ConfigModelStore _configModelStore, IRebuildUserService _buildUserService, NewRecordsState _newRecordState, JwtTokenStore _jwtTokenStore, IdentityVerificationService _identityVerificationService) {
        Intrinsics.checkNotNullParameter(_userBackend, "_userBackend");
        Intrinsics.checkNotNullParameter(_identityModelStore, "_identityModelStore");
        Intrinsics.checkNotNullParameter(_propertiesModelStore, "_propertiesModelStore");
        Intrinsics.checkNotNullParameter(_subscriptionsModelStore, "_subscriptionsModelStore");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(_buildUserService, "_buildUserService");
        Intrinsics.checkNotNullParameter(_newRecordState, "_newRecordState");
        Intrinsics.checkNotNullParameter(_jwtTokenStore, "_jwtTokenStore");
        Intrinsics.checkNotNullParameter(_identityVerificationService, "_identityVerificationService");
        this._userBackend = _userBackend;
        this._identityModelStore = _identityModelStore;
        this._propertiesModelStore = _propertiesModelStore;
        this._subscriptionsModelStore = _subscriptionsModelStore;
        this._configModelStore = _configModelStore;
        this._buildUserService = _buildUserService;
        this._newRecordState = _newRecordState;
        this._jwtTokenStore = _jwtTokenStore;
        this._identityVerificationService = _identityVerificationService;
    }

    @Override // com.onesignal.core.internal.operations.IOperationExecutor
    public List<String> getOperations() {
        return CollectionsKt.listOf(REFRESH_USER);
    }

    @Override // com.onesignal.core.internal.operations.IOperationExecutor
    public Object execute(List<? extends Operation> list, Continuation<? super ExecutionResponse> continuation) {
        Logging.log(LogLevel.DEBUG, "RefreshUserOperationExecutor(operation: " + list + ')');
        List<? extends Operation> list2 = list;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                if (!(((Operation) it.next()) instanceof RefreshUserOperation)) {
                    throw new Exception("Unrecognized operation(s)! Attempted operations:\n" + list);
                }
            }
        }
        Operation operation = (Operation) CollectionsKt.first((List) list);
        if (operation instanceof RefreshUserOperation) {
            return getUser((RefreshUserOperation) operation, continuation);
        }
        throw new Exception("Unrecognized operation: " + operation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0091 A[Catch: BackendException -> 0x003c, TryCatch #1 {BackendException -> 0x003c, blocks: (B:11:0x0038, B:12:0x0079, B:14:0x0091, B:17:0x00a2, B:18:0x00b3, B:20:0x00b9, B:22:0x00ce, B:24:0x00e4, B:25:0x00ef, B:27:0x00f9, B:28:0x0104, B:30:0x010e, B:31:0x011e, B:33:0x0124, B:36:0x0130, B:41:0x0145, B:42:0x016a, B:44:0x0170, B:48:0x018f, B:50:0x019a, B:51:0x01a5, B:53:0x01ad, B:54:0x01af, B:57:0x01c5, B:58:0x01cd, B:60:0x01d8, B:63:0x01e3, B:66:0x01ee, B:69:0x01f9, B:72:0x0204, B:75:0x020f, B:89:0x021a, B:78:0x021f, B:83:0x022b, B:92:0x01c8, B:93:0x01cb, B:94:0x019f, B:97:0x0233, B:99:0x023d, B:100:0x0240, B:102:0x0257, B:103:0x0260), top: B:10:0x0038 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a2 A[Catch: BackendException -> 0x003c, TryCatch #1 {BackendException -> 0x003c, blocks: (B:11:0x0038, B:12:0x0079, B:14:0x0091, B:17:0x00a2, B:18:0x00b3, B:20:0x00b9, B:22:0x00ce, B:24:0x00e4, B:25:0x00ef, B:27:0x00f9, B:28:0x0104, B:30:0x010e, B:31:0x011e, B:33:0x0124, B:36:0x0130, B:41:0x0145, B:42:0x016a, B:44:0x0170, B:48:0x018f, B:50:0x019a, B:51:0x01a5, B:53:0x01ad, B:54:0x01af, B:57:0x01c5, B:58:0x01cd, B:60:0x01d8, B:63:0x01e3, B:66:0x01ee, B:69:0x01f9, B:72:0x0204, B:75:0x020f, B:89:0x021a, B:78:0x021f, B:83:0x022b, B:92:0x01c8, B:93:0x01cb, B:94:0x019f, B:97:0x0233, B:99:0x023d, B:100:0x0240, B:102:0x0257, B:103:0x0260), top: B:10:0x0038 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getUser(com.onesignal.user.internal.operations.RefreshUserOperation r21, kotlin.coroutines.Continuation<? super com.onesignal.core.internal.operations.ExecutionResponse> r22) {
        /*
            Method dump skipped, instructions count: 779
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.user.internal.operations.impl.executors.RefreshUserOperationExecutor.getUser(com.onesignal.user.internal.operations.RefreshUserOperation, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.onesignal.user.internal.operations.UpdateSubscriptionOperation buildPushSelfHealOperationForStuckSubscription(com.onesignal.user.internal.operations.RefreshUserOperation r10, com.onesignal.user.internal.backend.SubscriptionObject r11, java.lang.String r12) {
        /*
            r9 = this;
            com.onesignal.user.internal.subscriptions.SubscriptionModelStore r0 = r9._subscriptionsModelStore
            com.onesignal.common.modeling.Model r0 = r0.get(r12)
            com.onesignal.user.internal.subscriptions.SubscriptionModel r0 = (com.onesignal.user.internal.subscriptions.SubscriptionModel) r0
            r1 = 0
            if (r0 == 0) goto Lb2
            com.onesignal.user.internal.subscriptions.SubscriptionType r2 = r0.getType()
            com.onesignal.user.internal.subscriptions.SubscriptionType r3 = com.onesignal.user.internal.subscriptions.SubscriptionType.PUSH
            if (r2 == r3) goto L15
            goto Lb2
        L15:
            com.onesignal.user.internal.operations.impl.listeners.SubscriptionModelStoreListener$Companion r2 = com.onesignal.user.internal.operations.impl.listeners.SubscriptionModelStoreListener.INSTANCE
            kotlin.Pair r2 = r2.getSubscriptionEnabledAndStatus(r0)
            java.lang.Object r3 = r2.component1()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r6 = r3.booleanValue()
            java.lang.Object r2 = r2.component2()
            r8 = r2
            com.onesignal.user.internal.subscriptions.SubscriptionStatus r8 = (com.onesignal.user.internal.subscriptions.SubscriptionStatus) r8
            java.lang.Boolean r2 = r11.getEnabled()
            r3 = 1
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r3)
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r5)
            r5 = 0
            if (r2 == 0) goto L4c
            java.lang.Integer r2 = r11.getNotificationTypes()
            if (r2 == 0) goto L47
            int r2 = r2.intValue()
            goto L48
        L47:
            r2 = r5
        L48:
            if (r2 <= 0) goto L4c
            r2 = r3
            goto L4d
        L4c:
            r2 = r5
        L4d:
            if (r6 == 0) goto L52
            if (r2 != 0) goto L52
            goto L53
        L52:
            r3 = r5
        L53:
            if (r3 == 0) goto Lb2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "RefreshUserOperationExecutor: push subscription "
            r2.<init>(r3)
            java.lang.StringBuilder r2 = r2.append(r12)
            java.lang.String r3 = " diverged from server (server enabled="
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.Boolean r3 = r11.getEnabled()
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = " notificationTypes="
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.Integer r3 = r11.getNotificationTypes()
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = "; local opted-in and SUBSCRIBED). Enqueuing follow-up update-subscription op to re-assert local truth via PATCH /subscriptions/{id}."
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            r3 = 2
            com.onesignal.debug.internal.logging.Logging.info$default(r2, r1, r3, r1)
            r1 = r0
            com.onesignal.user.internal.operations.UpdateSubscriptionOperation r0 = new com.onesignal.user.internal.operations.UpdateSubscriptionOperation
            r2 = r1
            java.lang.String r1 = r10.getAppId()
            java.lang.String r3 = r10.getOnesignalId()
            com.onesignal.user.internal.identity.IdentityModelStore r5 = r9._identityModelStore
            com.onesignal.common.modeling.Model r5 = r5.getModel()
            com.onesignal.user.internal.identity.IdentityModel r5 = (com.onesignal.user.internal.identity.IdentityModel) r5
            java.lang.String r5 = r5.getExternalId()
            r7 = r2
            r2 = r3
            r3 = r5
            com.onesignal.user.internal.subscriptions.SubscriptionType r5 = r7.getType()
            java.lang.String r7 = r7.getAddress()
            r4 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
        Lb2:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.user.internal.operations.impl.executors.RefreshUserOperationExecutor.buildPushSelfHealOperationForStuckSubscription(com.onesignal.user.internal.operations.RefreshUserOperation, com.onesignal.user.internal.backend.SubscriptionObject, java.lang.String):com.onesignal.user.internal.operations.UpdateSubscriptionOperation");
    }
}
