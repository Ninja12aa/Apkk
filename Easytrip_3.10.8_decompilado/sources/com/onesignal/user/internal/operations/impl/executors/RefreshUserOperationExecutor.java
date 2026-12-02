package com.onesignal.user.internal.operations.impl.executors;

import com.onesignal.common.NetworkUtils;
import com.onesignal.common.exceptions.BackendException;
import com.onesignal.common.modeling.MapModel;
import com.onesignal.common.modeling.ModelChangeTags;
import com.onesignal.core.BuildConfig;
import com.onesignal.core.internal.config.ConfigModelStore;
import com.onesignal.core.internal.operations.ExecutionResponse;
import com.onesignal.core.internal.operations.ExecutionResult;
import com.onesignal.core.internal.operations.IOperationExecutor;
import com.onesignal.core.internal.operations.Operation;
import com.onesignal.debug.LogLevel;
import com.onesignal.debug.internal.logging.Logging;
import com.onesignal.user.internal.backend.CreateUserResponse;
import com.onesignal.user.internal.backend.IUserBackendService;
import com.onesignal.user.internal.backend.IdentityConstants;
import com.onesignal.user.internal.backend.SubscriptionObject;
import com.onesignal.user.internal.backend.SubscriptionObjectType;
import com.onesignal.user.internal.builduser.IRebuildUserService;
import com.onesignal.user.internal.identity.IdentityModel;
import com.onesignal.user.internal.identity.IdentityModelStore;
import com.onesignal.user.internal.operations.RefreshUserOperation;
import com.onesignal.user.internal.operations.impl.states.NewRecordsState;
import com.onesignal.user.internal.properties.PropertiesModel;
import com.onesignal.user.internal.properties.PropertiesModelStore;
import com.onesignal.user.internal.subscriptions.SubscriptionModel;
import com.onesignal.user.internal.subscriptions.SubscriptionModelStore;
import com.onesignal.user.internal.subscriptions.SubscriptionStatus;
import com.onesignal.user.internal.subscriptions.SubscriptionType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RefreshUserOperationExecutor.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\u001f\u0010\u0016\u001a\u00020\u00172\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00180\u0012H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001cH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u001dR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001f"}, d2 = {"Lcom/onesignal/user/internal/operations/impl/executors/RefreshUserOperationExecutor;", "Lcom/onesignal/core/internal/operations/IOperationExecutor;", "_userBackend", "Lcom/onesignal/user/internal/backend/IUserBackendService;", "_identityModelStore", "Lcom/onesignal/user/internal/identity/IdentityModelStore;", "_propertiesModelStore", "Lcom/onesignal/user/internal/properties/PropertiesModelStore;", "_subscriptionsModelStore", "Lcom/onesignal/user/internal/subscriptions/SubscriptionModelStore;", "_configModelStore", "Lcom/onesignal/core/internal/config/ConfigModelStore;", "_buildUserService", "Lcom/onesignal/user/internal/builduser/IRebuildUserService;", "_newRecordState", "Lcom/onesignal/user/internal/operations/impl/states/NewRecordsState;", "(Lcom/onesignal/user/internal/backend/IUserBackendService;Lcom/onesignal/user/internal/identity/IdentityModelStore;Lcom/onesignal/user/internal/properties/PropertiesModelStore;Lcom/onesignal/user/internal/subscriptions/SubscriptionModelStore;Lcom/onesignal/core/internal/config/ConfigModelStore;Lcom/onesignal/user/internal/builduser/IRebuildUserService;Lcom/onesignal/user/internal/operations/impl/states/NewRecordsState;)V", "operations", "", "", "getOperations", "()Ljava/util/List;", "execute", "Lcom/onesignal/core/internal/operations/ExecutionResponse;", "Lcom/onesignal/core/internal/operations/Operation;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUser", "op", "Lcom/onesignal/user/internal/operations/RefreshUserOperation;", "(Lcom/onesignal/user/internal/operations/RefreshUserOperation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes5.dex */
public final class RefreshUserOperationExecutor implements IOperationExecutor {
    public static final String REFRESH_USER = "refresh-user";
    private final IRebuildUserService _buildUserService;
    private final ConfigModelStore _configModelStore;
    private final IdentityModelStore _identityModelStore;
    private final NewRecordsState _newRecordState;
    private final PropertiesModelStore _propertiesModelStore;
    private final SubscriptionModelStore _subscriptionsModelStore;
    private final IUserBackendService _userBackend;

    /* compiled from: RefreshUserOperationExecutor.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* loaded from: classes5.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[SubscriptionObjectType.values().length];
            iArr[SubscriptionObjectType.EMAIL.ordinal()] = 1;
            iArr[SubscriptionObjectType.SMS.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[NetworkUtils.ResponseStatusType.values().length];
            iArr2[NetworkUtils.ResponseStatusType.RETRYABLE.ordinal()] = 1;
            iArr2[NetworkUtils.ResponseStatusType.UNAUTHORIZED.ordinal()] = 2;
            iArr2[NetworkUtils.ResponseStatusType.MISSING.ordinal()] = 3;
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public RefreshUserOperationExecutor(IUserBackendService _userBackend, IdentityModelStore _identityModelStore, PropertiesModelStore _propertiesModelStore, SubscriptionModelStore _subscriptionsModelStore, ConfigModelStore _configModelStore, IRebuildUserService _buildUserService, NewRecordsState _newRecordState) {
        Intrinsics.checkNotNullParameter(_userBackend, "_userBackend");
        Intrinsics.checkNotNullParameter(_identityModelStore, "_identityModelStore");
        Intrinsics.checkNotNullParameter(_propertiesModelStore, "_propertiesModelStore");
        Intrinsics.checkNotNullParameter(_subscriptionsModelStore, "_subscriptionsModelStore");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(_buildUserService, "_buildUserService");
        Intrinsics.checkNotNullParameter(_newRecordState, "_newRecordState");
        this._userBackend = _userBackend;
        this._identityModelStore = _identityModelStore;
        this._propertiesModelStore = _propertiesModelStore;
        this._subscriptionsModelStore = _subscriptionsModelStore;
        this._configModelStore = _configModelStore;
        this._buildUserService = _buildUserService;
        this._newRecordState = _newRecordState;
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
    /* JADX WARN: Removed duplicated region for block: B:118:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007c A[Catch: BackendException -> 0x0039, TryCatch #0 {BackendException -> 0x0039, blocks: (B:11:0x0035, B:12:0x0064, B:14:0x007c, B:17:0x008b, B:18:0x009c, B:20:0x00a2, B:22:0x00b7, B:24:0x00cd, B:25:0x00d8, B:27:0x00e2, B:28:0x00ed, B:30:0x00f7, B:31:0x0107, B:33:0x010d, B:36:0x0119, B:41:0x012e, B:43:0x0138, B:44:0x0143, B:45:0x0152, B:47:0x0158, B:51:0x0176, B:53:0x0181, B:54:0x018c, B:56:0x0192, B:57:0x0194, B:60:0x01aa, B:61:0x01b2, B:63:0x01bd, B:66:0x01c8, B:69:0x01d2, B:72:0x01dc, B:75:0x01e6, B:78:0x01f1, B:80:0x01fc, B:83:0x0212, B:90:0x01ad, B:91:0x01b0, B:92:0x0186, B:94:0x0217), top: B:10:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008b A[Catch: BackendException -> 0x0039, TryCatch #0 {BackendException -> 0x0039, blocks: (B:11:0x0035, B:12:0x0064, B:14:0x007c, B:17:0x008b, B:18:0x009c, B:20:0x00a2, B:22:0x00b7, B:24:0x00cd, B:25:0x00d8, B:27:0x00e2, B:28:0x00ed, B:30:0x00f7, B:31:0x0107, B:33:0x010d, B:36:0x0119, B:41:0x012e, B:43:0x0138, B:44:0x0143, B:45:0x0152, B:47:0x0158, B:51:0x0176, B:53:0x0181, B:54:0x018c, B:56:0x0192, B:57:0x0194, B:60:0x01aa, B:61:0x01b2, B:63:0x01bd, B:66:0x01c8, B:69:0x01d2, B:72:0x01dc, B:75:0x01e6, B:78:0x01f1, B:80:0x01fc, B:83:0x0212, B:90:0x01ad, B:91:0x01b0, B:92:0x0186, B:94:0x0217), top: B:10:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0255  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getUser(RefreshUserOperation refreshUserOperation, Continuation<? super ExecutionResponse> continuation) {
        RefreshUserOperationExecutor$getUser$1 refreshUserOperationExecutor$getUser$1;
        int i;
        RefreshUserOperation refreshUserOperation2;
        RefreshUserOperationExecutor refreshUserOperationExecutor;
        RefreshUserOperation refreshUserOperation3;
        int i2;
        SubscriptionType subscriptionType;
        if (continuation instanceof RefreshUserOperationExecutor$getUser$1) {
            refreshUserOperationExecutor$getUser$1 = (RefreshUserOperationExecutor$getUser$1) continuation;
            if ((refreshUserOperationExecutor$getUser$1.label & Integer.MIN_VALUE) != 0) {
                refreshUserOperationExecutor$getUser$1.label -= Integer.MIN_VALUE;
                Object obj = refreshUserOperationExecutor$getUser$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = refreshUserOperationExecutor$getUser$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    try {
                        IUserBackendService iUserBackendService = this._userBackend;
                        String appId = refreshUserOperation.getAppId();
                        String onesignalId = refreshUserOperation.getOnesignalId();
                        refreshUserOperationExecutor$getUser$1.L$0 = this;
                        refreshUserOperation2 = refreshUserOperation;
                        try {
                            refreshUserOperationExecutor$getUser$1.L$1 = refreshUserOperation2;
                            refreshUserOperationExecutor$getUser$1.label = 1;
                            obj = iUserBackendService.getUser(appId, IdentityConstants.ONESIGNAL_ID, onesignalId, refreshUserOperationExecutor$getUser$1);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            refreshUserOperationExecutor = this;
                            refreshUserOperation3 = refreshUserOperation2;
                        } catch (BackendException e) {
                            e = e;
                            refreshUserOperationExecutor = this;
                            refreshUserOperation3 = refreshUserOperation2;
                            i2 = WhenMappings.$EnumSwitchMapping$1[NetworkUtils.INSTANCE.getResponseStatusType(e.getStatusCode()).ordinal()];
                            if (i2 != 1) {
                            }
                        }
                    } catch (BackendException e2) {
                        e = e2;
                        refreshUserOperation2 = refreshUserOperation;
                    }
                } else if (i == 1) {
                    refreshUserOperation3 = (RefreshUserOperation) refreshUserOperationExecutor$getUser$1.L$1;
                    refreshUserOperationExecutor = (RefreshUserOperationExecutor) refreshUserOperationExecutor$getUser$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (BackendException e3) {
                        e = e3;
                        i2 = WhenMappings.$EnumSwitchMapping$1[NetworkUtils.INSTANCE.getResponseStatusType(e.getStatusCode()).ordinal()];
                        if (i2 != 1) {
                            return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, null, e.getRetryAfterSeconds(), 6, null);
                        }
                        if (i2 == 2) {
                            return new ExecutionResponse(ExecutionResult.FAIL_UNAUTHORIZED, null, null, e.getRetryAfterSeconds(), 6, null);
                        }
                        if (i2 == 3) {
                            if (e.getStatusCode() == 404 && refreshUserOperationExecutor._newRecordState.isInMissingRetryWindow(refreshUserOperation3.getOnesignalId())) {
                                return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, null, e.getRetryAfterSeconds(), 6, null);
                            }
                            List<Operation> rebuildOperationsIfCurrentUser = refreshUserOperationExecutor._buildUserService.getRebuildOperationsIfCurrentUser(refreshUserOperation3.getAppId(), refreshUserOperation3.getOnesignalId());
                            if (rebuildOperationsIfCurrentUser == null) {
                                return new ExecutionResponse(ExecutionResult.FAIL_NORETRY, null, null, null, 14, null);
                            }
                            return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, rebuildOperationsIfCurrentUser, e.getRetryAfterSeconds(), 2, null);
                        }
                        return new ExecutionResponse(ExecutionResult.FAIL_NORETRY, null, null, null, 14, null);
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                CreateUserResponse createUserResponse = (CreateUserResponse) obj;
                if (Intrinsics.areEqual(refreshUserOperation3.getOnesignalId(), refreshUserOperationExecutor._identityModelStore.getModel().getOnesignalId())) {
                    return new ExecutionResponse(ExecutionResult.SUCCESS, null, null, null, 14, null);
                }
                IdentityModel identityModel = new IdentityModel();
                for (Map.Entry<String, String> entry : createUserResponse.getIdentities().entrySet()) {
                    identityModel.put((IdentityModel) entry.getKey(), entry.getValue());
                }
                PropertiesModel propertiesModel = new PropertiesModel();
                propertiesModel.setOnesignalId(refreshUserOperation3.getOnesignalId());
                if (createUserResponse.getProperties().getCountry() != null) {
                    propertiesModel.setCountry(createUserResponse.getProperties().getCountry());
                }
                if (createUserResponse.getProperties().getLanguage() != null) {
                    propertiesModel.setLanguage(createUserResponse.getProperties().getLanguage());
                }
                if (createUserResponse.getProperties().getTags() != null) {
                    for (Map.Entry<String, String> entry2 : createUserResponse.getProperties().getTags().entrySet()) {
                        if (entry2.getValue() != null) {
                            MapModel<String> tags = propertiesModel.getTags();
                            String key = entry2.getKey();
                            String value = entry2.getValue();
                            Intrinsics.checkNotNull(value);
                            tags.put((MapModel<String>) key, value);
                        }
                    }
                }
                if (createUserResponse.getProperties().getTimezoneId() != null) {
                    propertiesModel.setTimezone(createUserResponse.getProperties().getTimezoneId());
                }
                ArrayList arrayList = new ArrayList();
                for (SubscriptionObject subscriptionObject : createUserResponse.getSubscriptions()) {
                    SubscriptionModel subscriptionModel = new SubscriptionModel();
                    String id = subscriptionObject.getId();
                    Intrinsics.checkNotNull(id);
                    subscriptionModel.setId(id);
                    String token = subscriptionObject.getToken();
                    String str = "";
                    if (token == null) {
                        token = "";
                    }
                    subscriptionModel.setAddress(token);
                    SubscriptionStatus.Companion companion = SubscriptionStatus.INSTANCE;
                    Integer notificationTypes = subscriptionObject.getNotificationTypes();
                    SubscriptionStatus fromInt = companion.fromInt(notificationTypes != null ? notificationTypes.intValue() : SubscriptionStatus.SUBSCRIBED.getValue());
                    if (fromInt == null) {
                        fromInt = SubscriptionStatus.SUBSCRIBED;
                    }
                    subscriptionModel.setStatus(fromInt);
                    SubscriptionObjectType type = subscriptionObject.getType();
                    Intrinsics.checkNotNull(type);
                    int i3 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                    if (i3 == 1) {
                        subscriptionType = SubscriptionType.EMAIL;
                    } else if (i3 == 2) {
                        subscriptionType = SubscriptionType.SMS;
                    } else {
                        subscriptionType = SubscriptionType.PUSH;
                    }
                    subscriptionModel.setType(subscriptionType);
                    subscriptionModel.setOptedIn((subscriptionModel.getStatus() == SubscriptionStatus.UNSUBSCRIBE || subscriptionModel.getStatus() == SubscriptionStatus.DISABLED_FROM_REST_API_DEFAULT_REASON) ? false : true);
                    String sdk = subscriptionObject.getSdk();
                    if (sdk == null) {
                        sdk = "";
                    }
                    subscriptionModel.setSdk(sdk);
                    String deviceOS = subscriptionObject.getDeviceOS();
                    if (deviceOS == null) {
                        deviceOS = "";
                    }
                    subscriptionModel.setDeviceOS(deviceOS);
                    String carrier = subscriptionObject.getCarrier();
                    if (carrier == null) {
                        carrier = "";
                    }
                    subscriptionModel.setCarrier(carrier);
                    String appVersion = subscriptionObject.getAppVersion();
                    if (appVersion != null) {
                        str = appVersion;
                    }
                    subscriptionModel.setAppVersion(str);
                    if (subscriptionModel.getType() != SubscriptionType.PUSH || Intrinsics.areEqual(subscriptionModel.getId(), refreshUserOperationExecutor._configModelStore.getModel().getPushSubscriptionId())) {
                        arrayList.add(subscriptionModel);
                    }
                }
                refreshUserOperationExecutor._identityModelStore.replace(identityModel, ModelChangeTags.HYDRATE);
                refreshUserOperationExecutor._propertiesModelStore.replace(propertiesModel, ModelChangeTags.HYDRATE);
                refreshUserOperationExecutor._subscriptionsModelStore.replaceAll(arrayList, ModelChangeTags.HYDRATE);
                return new ExecutionResponse(ExecutionResult.SUCCESS, null, null, null, 14, null);
            }
        }
        refreshUserOperationExecutor$getUser$1 = new RefreshUserOperationExecutor$getUser$1(this, continuation);
        Object obj2 = refreshUserOperationExecutor$getUser$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = refreshUserOperationExecutor$getUser$1.label;
        if (i != 0) {
        }
        CreateUserResponse createUserResponse2 = (CreateUserResponse) obj2;
        if (Intrinsics.areEqual(refreshUserOperation3.getOnesignalId(), refreshUserOperationExecutor._identityModelStore.getModel().getOnesignalId())) {
        }
    }
}
