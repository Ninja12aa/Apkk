package com.onesignal.user.internal.operations.impl.executors;

import android.os.Build;
import com.onesignal.common.AndroidUtils;
import com.onesignal.common.DeviceUtils;
import com.onesignal.common.NetworkUtils;
import com.onesignal.common.OneSignalUtils;
import com.onesignal.common.RootToolsInternalMethods;
import com.onesignal.common.exceptions.BackendException;
import com.onesignal.common.modeling.Model;
import com.onesignal.common.modeling.ModelChangeTags;
import com.onesignal.core.BuildConfig;
import com.onesignal.core.internal.application.IApplicationService;
import com.onesignal.core.internal.config.ConfigModelStore;
import com.onesignal.core.internal.device.IDeviceService;
import com.onesignal.core.internal.operations.ExecutionResponse;
import com.onesignal.core.internal.operations.ExecutionResult;
import com.onesignal.core.internal.operations.IOperationExecutor;
import com.onesignal.core.internal.operations.Operation;
import com.onesignal.debug.LogLevel;
import com.onesignal.debug.internal.logging.Logging;
import com.onesignal.user.internal.backend.ISubscriptionBackendService;
import com.onesignal.user.internal.backend.IdentityConstants;
import com.onesignal.user.internal.backend.SubscriptionObject;
import com.onesignal.user.internal.backend.SubscriptionObjectType;
import com.onesignal.user.internal.builduser.IRebuildUserService;
import com.onesignal.user.internal.operations.CreateSubscriptionOperation;
import com.onesignal.user.internal.operations.DeleteSubscriptionOperation;
import com.onesignal.user.internal.operations.TransferSubscriptionOperation;
import com.onesignal.user.internal.operations.UpdateSubscriptionOperation;
import com.onesignal.user.internal.operations.impl.states.NewRecordsState;
import com.onesignal.user.internal.subscriptions.SubscriptionModel;
import com.onesignal.user.internal.subscriptions.SubscriptionModelStore;
import com.onesignal.user.internal.subscriptions.SubscriptionStatus;
import com.onesignal.user.internal.subscriptions.SubscriptionType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SubscriptionOperationExecutor.kt */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 -2\u00020\u0001:\u0001-B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J'\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0012H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u001fJ\u0019\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\"H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010#J\u001f\u0010$\u001a\u00020\u001b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0012H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010%J\u0019\u0010&\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020(H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010)J'\u0010*\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020+2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0012H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010,R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006."}, d2 = {"Lcom/onesignal/user/internal/operations/impl/executors/SubscriptionOperationExecutor;", "Lcom/onesignal/core/internal/operations/IOperationExecutor;", "_subscriptionBackend", "Lcom/onesignal/user/internal/backend/ISubscriptionBackendService;", "_deviceService", "Lcom/onesignal/core/internal/device/IDeviceService;", "_applicationService", "Lcom/onesignal/core/internal/application/IApplicationService;", "_subscriptionModelStore", "Lcom/onesignal/user/internal/subscriptions/SubscriptionModelStore;", "_configModelStore", "Lcom/onesignal/core/internal/config/ConfigModelStore;", "_buildUserService", "Lcom/onesignal/user/internal/builduser/IRebuildUserService;", "_newRecordState", "Lcom/onesignal/user/internal/operations/impl/states/NewRecordsState;", "(Lcom/onesignal/user/internal/backend/ISubscriptionBackendService;Lcom/onesignal/core/internal/device/IDeviceService;Lcom/onesignal/core/internal/application/IApplicationService;Lcom/onesignal/user/internal/subscriptions/SubscriptionModelStore;Lcom/onesignal/core/internal/config/ConfigModelStore;Lcom/onesignal/user/internal/builduser/IRebuildUserService;Lcom/onesignal/user/internal/operations/impl/states/NewRecordsState;)V", "operations", "", "", "getOperations", "()Ljava/util/List;", "convert", "Lcom/onesignal/user/internal/backend/SubscriptionObjectType;", "subscriptionType", "Lcom/onesignal/user/internal/subscriptions/SubscriptionType;", "createSubscription", "Lcom/onesignal/core/internal/operations/ExecutionResponse;", "createOperation", "Lcom/onesignal/user/internal/operations/CreateSubscriptionOperation;", "Lcom/onesignal/core/internal/operations/Operation;", "(Lcom/onesignal/user/internal/operations/CreateSubscriptionOperation;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteSubscription", "op", "Lcom/onesignal/user/internal/operations/DeleteSubscriptionOperation;", "(Lcom/onesignal/user/internal/operations/DeleteSubscriptionOperation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "execute", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "transferSubscription", "startingOperation", "Lcom/onesignal/user/internal/operations/TransferSubscriptionOperation;", "(Lcom/onesignal/user/internal/operations/TransferSubscriptionOperation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateSubscription", "Lcom/onesignal/user/internal/operations/UpdateSubscriptionOperation;", "(Lcom/onesignal/user/internal/operations/UpdateSubscriptionOperation;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes5.dex */
public final class SubscriptionOperationExecutor implements IOperationExecutor {
    public static final String CREATE_SUBSCRIPTION = "create-subscription";
    public static final String DELETE_SUBSCRIPTION = "delete-subscription";
    public static final String TRANSFER_SUBSCRIPTION = "transfer-subscription";
    public static final String UPDATE_SUBSCRIPTION = "update-subscription";
    private final IApplicationService _applicationService;
    private final IRebuildUserService _buildUserService;
    private final ConfigModelStore _configModelStore;
    private final IDeviceService _deviceService;
    private final NewRecordsState _newRecordState;
    private final ISubscriptionBackendService _subscriptionBackend;
    private final SubscriptionModelStore _subscriptionModelStore;

    /* compiled from: SubscriptionOperationExecutor.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* loaded from: classes5.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[NetworkUtils.ResponseStatusType.values().length];
            iArr[NetworkUtils.ResponseStatusType.RETRYABLE.ordinal()] = 1;
            iArr[NetworkUtils.ResponseStatusType.CONFLICT.ordinal()] = 2;
            iArr[NetworkUtils.ResponseStatusType.INVALID.ordinal()] = 3;
            iArr[NetworkUtils.ResponseStatusType.UNAUTHORIZED.ordinal()] = 4;
            iArr[NetworkUtils.ResponseStatusType.MISSING.ordinal()] = 5;
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SubscriptionType.values().length];
            iArr2[SubscriptionType.SMS.ordinal()] = 1;
            iArr2[SubscriptionType.EMAIL.ordinal()] = 2;
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public SubscriptionOperationExecutor(ISubscriptionBackendService _subscriptionBackend, IDeviceService _deviceService, IApplicationService _applicationService, SubscriptionModelStore _subscriptionModelStore, ConfigModelStore _configModelStore, IRebuildUserService _buildUserService, NewRecordsState _newRecordState) {
        Intrinsics.checkNotNullParameter(_subscriptionBackend, "_subscriptionBackend");
        Intrinsics.checkNotNullParameter(_deviceService, "_deviceService");
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(_subscriptionModelStore, "_subscriptionModelStore");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(_buildUserService, "_buildUserService");
        Intrinsics.checkNotNullParameter(_newRecordState, "_newRecordState");
        this._subscriptionBackend = _subscriptionBackend;
        this._deviceService = _deviceService;
        this._applicationService = _applicationService;
        this._subscriptionModelStore = _subscriptionModelStore;
        this._configModelStore = _configModelStore;
        this._buildUserService = _buildUserService;
        this._newRecordState = _newRecordState;
    }

    @Override // com.onesignal.core.internal.operations.IOperationExecutor
    public List<String> getOperations() {
        return CollectionsKt.listOf((Object[]) new String[]{CREATE_SUBSCRIPTION, UPDATE_SUBSCRIPTION, DELETE_SUBSCRIPTION, TRANSFER_SUBSCRIPTION});
    }

    @Override // com.onesignal.core.internal.operations.IOperationExecutor
    public Object execute(List<? extends Operation> list, Continuation<? super ExecutionResponse> continuation) {
        Logging.log(LogLevel.DEBUG, "SubscriptionOperationExecutor(operations: " + list + ')');
        Operation operation = (Operation) CollectionsKt.first((List) list);
        if (operation instanceof CreateSubscriptionOperation) {
            return createSubscription((CreateSubscriptionOperation) operation, list, continuation);
        }
        List<? extends Operation> list2 = list;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                if (((Operation) it.next()) instanceof DeleteSubscriptionOperation) {
                    if (list.size() > 1) {
                        throw new Exception("Only supports one operation! Attempted operations:\n" + list);
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list2) {
                        if (obj instanceof DeleteSubscriptionOperation) {
                            arrayList.add(obj);
                        }
                    }
                    return deleteSubscription((DeleteSubscriptionOperation) CollectionsKt.first((List) arrayList), continuation);
                }
            }
        }
        if (operation instanceof UpdateSubscriptionOperation) {
            return updateSubscription((UpdateSubscriptionOperation) operation, list, continuation);
        }
        if (operation instanceof TransferSubscriptionOperation) {
            if (list.size() > 1) {
                throw new Exception("TransferSubscriptionOperation only supports one operation! Attempted operations:\n" + list);
            }
            return transferSubscription((TransferSubscriptionOperation) operation, continuation);
        }
        throw new Exception("Unrecognized operation: " + operation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0132 A[Catch: BackendException -> 0x019c, TryCatch #3 {BackendException -> 0x019c, blocks: (B:14:0x012e, B:16:0x0132, B:19:0x0142, B:21:0x0150, B:22:0x0160, B:24:0x0176, B:25:0x0181), top: B:13:0x012e }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0142 A[Catch: BackendException -> 0x019c, TryCatch #3 {BackendException -> 0x019c, blocks: (B:14:0x012e, B:16:0x0132, B:19:0x0142, B:21:0x0150, B:22:0x0160, B:24:0x0176, B:25:0x0181), top: B:13:0x012e }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object createSubscription(CreateSubscriptionOperation createSubscriptionOperation, List<? extends Operation> list, Continuation<? super ExecutionResponse> continuation) {
        SubscriptionOperationExecutor$createSubscription$1 subscriptionOperationExecutor$createSubscription$1;
        int i;
        Operation operation;
        String address;
        SubscriptionStatus status;
        CreateSubscriptionOperation createSubscriptionOperation2;
        SubscriptionOperationExecutor subscriptionOperationExecutor;
        Object createSubscription;
        int i2;
        String str;
        try {
            if (continuation instanceof SubscriptionOperationExecutor$createSubscription$1) {
                subscriptionOperationExecutor$createSubscription$1 = (SubscriptionOperationExecutor$createSubscription$1) continuation;
                if ((subscriptionOperationExecutor$createSubscription$1.label & Integer.MIN_VALUE) != 0) {
                    subscriptionOperationExecutor$createSubscription$1.label -= Integer.MIN_VALUE;
                    SubscriptionOperationExecutor$createSubscription$1 subscriptionOperationExecutor$createSubscription$12 = subscriptionOperationExecutor$createSubscription$1;
                    Object obj = subscriptionOperationExecutor$createSubscription$12.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = subscriptionOperationExecutor$createSubscription$12.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        List<? extends Operation> list2 = list;
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator<T> it = list2.iterator();
                            while (it.hasNext()) {
                                if (((Operation) it.next()) instanceof DeleteSubscriptionOperation) {
                                    return new ExecutionResponse(ExecutionResult.SUCCESS, null, null, null, 14, null);
                                }
                            }
                        }
                        ListIterator<? extends Operation> listIterator = list.listIterator(list.size());
                        while (true) {
                            if (!listIterator.hasPrevious()) {
                                operation = null;
                                break;
                            }
                            operation = listIterator.previous();
                            if (operation instanceof UpdateSubscriptionOperation) {
                                break;
                            }
                        }
                        UpdateSubscriptionOperation updateSubscriptionOperation = (UpdateSubscriptionOperation) operation;
                        boolean enabled = updateSubscriptionOperation != null ? updateSubscriptionOperation.getEnabled() : createSubscriptionOperation.getEnabled();
                        if (updateSubscriptionOperation == null || (address = updateSubscriptionOperation.getAddress()) == null) {
                            address = createSubscriptionOperation.getAddress();
                        }
                        String str2 = address;
                        if (updateSubscriptionOperation == null || (status = updateSubscriptionOperation.getStatus()) == null) {
                            status = createSubscriptionOperation.getStatus();
                        }
                        try {
                            SubscriptionObject subscriptionObject = new SubscriptionObject(null, convert(createSubscriptionOperation.getType()), str2, Boxing.boxBoolean(enabled), Boxing.boxInt(status.getValue()), OneSignalUtils.SDK_VERSION, Build.MODEL, Build.VERSION.RELEASE, Boxing.boxBoolean(RootToolsInternalMethods.INSTANCE.isRooted()), DeviceUtils.INSTANCE.getNetType(this._applicationService.getAppContext()), DeviceUtils.INSTANCE.getCarrierName(this._applicationService.getAppContext()), AndroidUtils.INSTANCE.getAppVersion(this._applicationService.getAppContext()));
                            ISubscriptionBackendService iSubscriptionBackendService = this._subscriptionBackend;
                            String appId = createSubscriptionOperation.getAppId();
                            String onesignalId = createSubscriptionOperation.getOnesignalId();
                            subscriptionOperationExecutor$createSubscription$12.L$0 = this;
                            createSubscriptionOperation2 = createSubscriptionOperation;
                            try {
                                subscriptionOperationExecutor$createSubscription$12.L$1 = createSubscriptionOperation2;
                                subscriptionOperationExecutor$createSubscription$12.label = 1;
                                createSubscription = iSubscriptionBackendService.createSubscription(appId, IdentityConstants.ONESIGNAL_ID, onesignalId, subscriptionObject, subscriptionOperationExecutor$createSubscription$12);
                                if (createSubscription == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                subscriptionOperationExecutor = this;
                            } catch (BackendException e) {
                                e = e;
                                subscriptionOperationExecutor = this;
                                i2 = WhenMappings.$EnumSwitchMapping$0[NetworkUtils.INSTANCE.getResponseStatusType(e.getStatusCode()).ordinal()];
                                if (i2 == 1) {
                                    return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, null, e.getRetryAfterSeconds(), 6, null);
                                }
                                if (i2 == 2 || i2 == 3) {
                                    return new ExecutionResponse(ExecutionResult.FAIL_NORETRY, null, null, null, 14, null);
                                }
                                if (i2 == 4) {
                                    return new ExecutionResponse(ExecutionResult.FAIL_UNAUTHORIZED, null, null, e.getRetryAfterSeconds(), 6, null);
                                }
                                if (i2 != 5) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                if (e.getStatusCode() == 404 && subscriptionOperationExecutor._newRecordState.isInMissingRetryWindow(createSubscriptionOperation2.getOnesignalId())) {
                                    return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, null, e.getRetryAfterSeconds(), 6, null);
                                }
                                List<Operation> rebuildOperationsIfCurrentUser = subscriptionOperationExecutor._buildUserService.getRebuildOperationsIfCurrentUser(createSubscriptionOperation2.getAppId(), createSubscriptionOperation2.getOnesignalId());
                                if (rebuildOperationsIfCurrentUser == null) {
                                    return new ExecutionResponse(ExecutionResult.FAIL_NORETRY, null, null, null, 14, null);
                                }
                                return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, rebuildOperationsIfCurrentUser, e.getRetryAfterSeconds(), 2, null);
                            }
                        } catch (BackendException e2) {
                            e = e2;
                            createSubscriptionOperation2 = createSubscriptionOperation;
                        }
                    } else if (i == 1) {
                        CreateSubscriptionOperation createSubscriptionOperation3 = (CreateSubscriptionOperation) subscriptionOperationExecutor$createSubscription$12.L$1;
                        subscriptionOperationExecutor = (SubscriptionOperationExecutor) subscriptionOperationExecutor$createSubscription$12.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            createSubscription = obj;
                            createSubscriptionOperation2 = createSubscriptionOperation3;
                        } catch (BackendException e3) {
                            e = e3;
                            createSubscriptionOperation2 = createSubscriptionOperation3;
                            i2 = WhenMappings.$EnumSwitchMapping$0[NetworkUtils.INSTANCE.getResponseStatusType(e.getStatusCode()).ordinal()];
                            if (i2 == 1) {
                            }
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = (String) createSubscription;
                    if (str != null) {
                        return new ExecutionResponse(ExecutionResult.SUCCESS, null, null, null, 14, null);
                    }
                    SubscriptionModel subscriptionModel = (SubscriptionModel) subscriptionOperationExecutor._subscriptionModelStore.get(createSubscriptionOperation2.getSubscriptionId());
                    if (subscriptionModel != null) {
                        Model.setStringProperty$default(subscriptionModel, "id", str, ModelChangeTags.HYDRATE, false, 8, null);
                    }
                    if (Intrinsics.areEqual(subscriptionOperationExecutor._configModelStore.getModel().getPushSubscriptionId(), createSubscriptionOperation2.getSubscriptionId())) {
                        subscriptionOperationExecutor._configModelStore.getModel().setPushSubscriptionId(str);
                    }
                    return new ExecutionResponse(ExecutionResult.SUCCESS, MapsKt.mapOf(TuplesKt.to(createSubscriptionOperation2.getSubscriptionId(), str)), null, null, 12, null);
                }
            }
            str = (String) createSubscription;
            if (str != null) {
            }
        } catch (BackendException e4) {
            e = e4;
            i2 = WhenMappings.$EnumSwitchMapping$0[NetworkUtils.INSTANCE.getResponseStatusType(e.getStatusCode()).ordinal()];
            if (i2 == 1) {
            }
        }
        subscriptionOperationExecutor$createSubscription$1 = new SubscriptionOperationExecutor$createSubscription$1(this, continuation);
        SubscriptionOperationExecutor$createSubscription$1 subscriptionOperationExecutor$createSubscription$122 = subscriptionOperationExecutor$createSubscription$1;
        Object obj2 = subscriptionOperationExecutor$createSubscription$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = subscriptionOperationExecutor$createSubscription$122.label;
        if (i != 0) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object updateSubscription(UpdateSubscriptionOperation updateSubscriptionOperation, List<? extends Operation> list, Continuation<? super ExecutionResponse> continuation) {
        SubscriptionOperationExecutor$updateSubscription$1 subscriptionOperationExecutor$updateSubscription$1;
        int i;
        SubscriptionOperationExecutor subscriptionOperationExecutor;
        UpdateSubscriptionOperation updateSubscriptionOperation2;
        int i2;
        if (continuation instanceof SubscriptionOperationExecutor$updateSubscription$1) {
            subscriptionOperationExecutor$updateSubscription$1 = (SubscriptionOperationExecutor$updateSubscription$1) continuation;
            if ((subscriptionOperationExecutor$updateSubscription$1.label & Integer.MIN_VALUE) != 0) {
                subscriptionOperationExecutor$updateSubscription$1.label -= Integer.MIN_VALUE;
                Object obj = subscriptionOperationExecutor$updateSubscription$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = subscriptionOperationExecutor$updateSubscription$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Object last = CollectionsKt.last((List<? extends Object>) list);
                    Intrinsics.checkNotNull(last, "null cannot be cast to non-null type com.onesignal.user.internal.operations.UpdateSubscriptionOperation");
                    UpdateSubscriptionOperation updateSubscriptionOperation3 = (UpdateSubscriptionOperation) last;
                    try {
                        SubscriptionObject subscriptionObject = new SubscriptionObject(null, convert(updateSubscriptionOperation3.getType()), updateSubscriptionOperation3.getAddress(), Boxing.boxBoolean(updateSubscriptionOperation3.getEnabled()), Boxing.boxInt(updateSubscriptionOperation3.getStatus().getValue()), OneSignalUtils.SDK_VERSION, Build.MODEL, Build.VERSION.RELEASE, Boxing.boxBoolean(RootToolsInternalMethods.INSTANCE.isRooted()), DeviceUtils.INSTANCE.getNetType(this._applicationService.getAppContext()), DeviceUtils.INSTANCE.getCarrierName(this._applicationService.getAppContext()), AndroidUtils.INSTANCE.getAppVersion(this._applicationService.getAppContext()));
                        ISubscriptionBackendService iSubscriptionBackendService = this._subscriptionBackend;
                        String appId = updateSubscriptionOperation3.getAppId();
                        String subscriptionId = updateSubscriptionOperation3.getSubscriptionId();
                        subscriptionOperationExecutor$updateSubscription$1.L$0 = this;
                        subscriptionOperationExecutor$updateSubscription$1.L$1 = updateSubscriptionOperation3;
                        subscriptionOperationExecutor$updateSubscription$1.label = 1;
                        if (iSubscriptionBackendService.updateSubscription(appId, subscriptionId, subscriptionObject, subscriptionOperationExecutor$updateSubscription$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } catch (BackendException e) {
                        e = e;
                        subscriptionOperationExecutor = this;
                        updateSubscriptionOperation2 = updateSubscriptionOperation3;
                        i2 = WhenMappings.$EnumSwitchMapping$0[NetworkUtils.INSTANCE.getResponseStatusType(e.getStatusCode()).ordinal()];
                        if (i2 != 1) {
                            return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, null, e.getRetryAfterSeconds(), 6, null);
                        }
                        if (i2 == 5) {
                            if (e.getStatusCode() == 404) {
                                List listOf = CollectionsKt.listOf((Object[]) new String[]{updateSubscriptionOperation2.getOnesignalId(), updateSubscriptionOperation2.getSubscriptionId()});
                                if (!(listOf instanceof Collection) || !listOf.isEmpty()) {
                                    Iterator it = listOf.iterator();
                                    while (it.hasNext()) {
                                        if (subscriptionOperationExecutor._newRecordState.isInMissingRetryWindow((String) it.next())) {
                                            return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, null, e.getRetryAfterSeconds(), 6, null);
                                        }
                                    }
                                }
                            }
                            return new ExecutionResponse(ExecutionResult.FAIL_NORETRY, null, CollectionsKt.listOf(new CreateSubscriptionOperation(updateSubscriptionOperation2.getAppId(), updateSubscriptionOperation2.getOnesignalId(), updateSubscriptionOperation2.getSubscriptionId(), updateSubscriptionOperation2.getType(), updateSubscriptionOperation2.getEnabled(), updateSubscriptionOperation2.getAddress(), updateSubscriptionOperation2.getStatus())), null, 10, null);
                        }
                        return new ExecutionResponse(ExecutionResult.FAIL_NORETRY, null, null, null, 14, null);
                    }
                } else if (i == 1) {
                    updateSubscriptionOperation2 = (UpdateSubscriptionOperation) subscriptionOperationExecutor$updateSubscription$1.L$1;
                    subscriptionOperationExecutor = (SubscriptionOperationExecutor) subscriptionOperationExecutor$updateSubscription$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (BackendException e2) {
                        e = e2;
                        i2 = WhenMappings.$EnumSwitchMapping$0[NetworkUtils.INSTANCE.getResponseStatusType(e.getStatusCode()).ordinal()];
                        if (i2 != 1) {
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return new ExecutionResponse(ExecutionResult.SUCCESS, null, null, null, 14, null);
            }
        }
        subscriptionOperationExecutor$updateSubscription$1 = new SubscriptionOperationExecutor$updateSubscription$1(this, continuation);
        Object obj2 = subscriptionOperationExecutor$updateSubscription$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = subscriptionOperationExecutor$updateSubscription$1.label;
        if (i != 0) {
        }
        return new ExecutionResponse(ExecutionResult.SUCCESS, null, null, null, 14, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object transferSubscription(TransferSubscriptionOperation transferSubscriptionOperation, Continuation<? super ExecutionResponse> continuation) {
        SubscriptionOperationExecutor$transferSubscription$1 subscriptionOperationExecutor$transferSubscription$1;
        int i;
        int i2;
        try {
            if (continuation instanceof SubscriptionOperationExecutor$transferSubscription$1) {
                subscriptionOperationExecutor$transferSubscription$1 = (SubscriptionOperationExecutor$transferSubscription$1) continuation;
                if ((subscriptionOperationExecutor$transferSubscription$1.label & Integer.MIN_VALUE) != 0) {
                    subscriptionOperationExecutor$transferSubscription$1.label -= Integer.MIN_VALUE;
                    SubscriptionOperationExecutor$transferSubscription$1 subscriptionOperationExecutor$transferSubscription$12 = subscriptionOperationExecutor$transferSubscription$1;
                    Object obj = subscriptionOperationExecutor$transferSubscription$12.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = subscriptionOperationExecutor$transferSubscription$12.label;
                    i2 = 1;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        ISubscriptionBackendService iSubscriptionBackendService = this._subscriptionBackend;
                        String appId = transferSubscriptionOperation.getAppId();
                        String subscriptionId = transferSubscriptionOperation.getSubscriptionId();
                        String onesignalId = transferSubscriptionOperation.getOnesignalId();
                        subscriptionOperationExecutor$transferSubscription$12.label = 1;
                        if (iSubscriptionBackendService.transferSubscription(appId, subscriptionId, IdentityConstants.ONESIGNAL_ID, onesignalId, subscriptionOperationExecutor$transferSubscription$12) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    i2 = 0;
                    return new ExecutionResponse(ExecutionResult.SUCCESS, null, null, null, 14, null);
                }
            }
            if (i != 0) {
            }
            i2 = 0;
            return new ExecutionResponse(ExecutionResult.SUCCESS, null, null, null, 14, null);
        } catch (BackendException e) {
            if (WhenMappings.$EnumSwitchMapping$0[NetworkUtils.INSTANCE.getResponseStatusType(e.getStatusCode()).ordinal()] == i2) {
                return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, null, e.getRetryAfterSeconds(), 6, null);
            }
            return new ExecutionResponse(ExecutionResult.FAIL_NORETRY, null, null, null, 14, null);
        }
        subscriptionOperationExecutor$transferSubscription$1 = new SubscriptionOperationExecutor$transferSubscription$1(this, continuation);
        SubscriptionOperationExecutor$transferSubscription$1 subscriptionOperationExecutor$transferSubscription$122 = subscriptionOperationExecutor$transferSubscription$1;
        Object obj2 = subscriptionOperationExecutor$transferSubscription$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = subscriptionOperationExecutor$transferSubscription$122.label;
        i2 = 1;
    }

    private final SubscriptionObjectType convert(SubscriptionType subscriptionType) {
        int i = WhenMappings.$EnumSwitchMapping$1[subscriptionType.ordinal()];
        if (i == 1) {
            return SubscriptionObjectType.SMS;
        }
        if (i == 2) {
            return SubscriptionObjectType.EMAIL;
        }
        return SubscriptionObjectType.INSTANCE.fromDeviceType(this._deviceService.getDeviceType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object deleteSubscription(DeleteSubscriptionOperation deleteSubscriptionOperation, Continuation<? super ExecutionResponse> continuation) {
        SubscriptionOperationExecutor$deleteSubscription$1 subscriptionOperationExecutor$deleteSubscription$1;
        int i;
        DeleteSubscriptionOperation deleteSubscriptionOperation2;
        SubscriptionOperationExecutor subscriptionOperationExecutor;
        DeleteSubscriptionOperation deleteSubscriptionOperation3;
        int i2;
        if (continuation instanceof SubscriptionOperationExecutor$deleteSubscription$1) {
            subscriptionOperationExecutor$deleteSubscription$1 = (SubscriptionOperationExecutor$deleteSubscription$1) continuation;
            if ((subscriptionOperationExecutor$deleteSubscription$1.label & Integer.MIN_VALUE) != 0) {
                subscriptionOperationExecutor$deleteSubscription$1.label -= Integer.MIN_VALUE;
                Object obj = subscriptionOperationExecutor$deleteSubscription$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = subscriptionOperationExecutor$deleteSubscription$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    try {
                        ISubscriptionBackendService iSubscriptionBackendService = this._subscriptionBackend;
                        String appId = deleteSubscriptionOperation.getAppId();
                        String subscriptionId = deleteSubscriptionOperation.getSubscriptionId();
                        subscriptionOperationExecutor$deleteSubscription$1.L$0 = this;
                        deleteSubscriptionOperation2 = deleteSubscriptionOperation;
                        try {
                            subscriptionOperationExecutor$deleteSubscription$1.L$1 = deleteSubscriptionOperation2;
                            subscriptionOperationExecutor$deleteSubscription$1.label = 1;
                            if (iSubscriptionBackendService.deleteSubscription(appId, subscriptionId, subscriptionOperationExecutor$deleteSubscription$1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            subscriptionOperationExecutor = this;
                            deleteSubscriptionOperation3 = deleteSubscriptionOperation2;
                        } catch (BackendException e) {
                            e = e;
                            subscriptionOperationExecutor = this;
                            i2 = WhenMappings.$EnumSwitchMapping$0[NetworkUtils.INSTANCE.getResponseStatusType(e.getStatusCode()).ordinal()];
                            if (i2 != 1) {
                            }
                        }
                    } catch (BackendException e2) {
                        e = e2;
                        deleteSubscriptionOperation2 = deleteSubscriptionOperation;
                    }
                } else if (i == 1) {
                    deleteSubscriptionOperation3 = (DeleteSubscriptionOperation) subscriptionOperationExecutor$deleteSubscription$1.L$1;
                    subscriptionOperationExecutor = (SubscriptionOperationExecutor) subscriptionOperationExecutor$deleteSubscription$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (BackendException e3) {
                        e = e3;
                        deleteSubscriptionOperation2 = deleteSubscriptionOperation3;
                        i2 = WhenMappings.$EnumSwitchMapping$0[NetworkUtils.INSTANCE.getResponseStatusType(e.getStatusCode()).ordinal()];
                        if (i2 != 1) {
                            return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, null, e.getRetryAfterSeconds(), 6, null);
                        }
                        if (i2 == 5) {
                            if (e.getStatusCode() == 404) {
                                List listOf = CollectionsKt.listOf((Object[]) new String[]{deleteSubscriptionOperation2.getOnesignalId(), deleteSubscriptionOperation2.getSubscriptionId()});
                                if (!(listOf instanceof Collection) || !listOf.isEmpty()) {
                                    Iterator it = listOf.iterator();
                                    while (it.hasNext()) {
                                        if (subscriptionOperationExecutor._newRecordState.isInMissingRetryWindow((String) it.next())) {
                                            return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, null, e.getRetryAfterSeconds(), 6, null);
                                        }
                                    }
                                }
                            }
                            return new ExecutionResponse(ExecutionResult.SUCCESS, null, null, null, 14, null);
                        }
                        return new ExecutionResponse(ExecutionResult.FAIL_NORETRY, null, null, null, 14, null);
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                subscriptionOperationExecutor._subscriptionModelStore.remove(deleteSubscriptionOperation3.getSubscriptionId(), ModelChangeTags.HYDRATE);
                return new ExecutionResponse(ExecutionResult.SUCCESS, null, null, null, 14, null);
            }
        }
        subscriptionOperationExecutor$deleteSubscription$1 = new SubscriptionOperationExecutor$deleteSubscription$1(this, continuation);
        Object obj2 = subscriptionOperationExecutor$deleteSubscription$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = subscriptionOperationExecutor$deleteSubscription$1.label;
        if (i != 0) {
        }
        subscriptionOperationExecutor._subscriptionModelStore.remove(deleteSubscriptionOperation3.getSubscriptionId(), ModelChangeTags.HYDRATE);
        return new ExecutionResponse(ExecutionResult.SUCCESS, null, null, null, 14, null);
    }
}
