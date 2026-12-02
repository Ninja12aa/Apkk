package com.onesignal.user.internal.operations.impl.executors;

import com.onesignal.common.NetworkUtils;
import com.onesignal.common.exceptions.BackendException;
import com.onesignal.common.modeling.Model;
import com.onesignal.common.modeling.ModelChangeTags;
import com.onesignal.core.BuildConfig;
import com.onesignal.core.internal.operations.ExecutionResponse;
import com.onesignal.core.internal.operations.ExecutionResult;
import com.onesignal.core.internal.operations.IOperationExecutor;
import com.onesignal.core.internal.operations.Operation;
import com.onesignal.debug.internal.logging.Logging;
import com.onesignal.user.internal.backend.IIdentityBackendService;
import com.onesignal.user.internal.backend.IdentityConstants;
import com.onesignal.user.internal.builduser.IRebuildUserService;
import com.onesignal.user.internal.identity.IdentityModelStore;
import com.onesignal.user.internal.operations.DeleteAliasOperation;
import com.onesignal.user.internal.operations.SetAliasOperation;
import com.onesignal.user.internal.operations.impl.states.NewRecordsState;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IdentityOperationExecutor.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u00112\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00120\fH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, d2 = {"Lcom/onesignal/user/internal/operations/impl/executors/IdentityOperationExecutor;", "Lcom/onesignal/core/internal/operations/IOperationExecutor;", "_identityBackend", "Lcom/onesignal/user/internal/backend/IIdentityBackendService;", "_identityModelStore", "Lcom/onesignal/user/internal/identity/IdentityModelStore;", "_buildUserService", "Lcom/onesignal/user/internal/builduser/IRebuildUserService;", "_newRecordState", "Lcom/onesignal/user/internal/operations/impl/states/NewRecordsState;", "(Lcom/onesignal/user/internal/backend/IIdentityBackendService;Lcom/onesignal/user/internal/identity/IdentityModelStore;Lcom/onesignal/user/internal/builduser/IRebuildUserService;Lcom/onesignal/user/internal/operations/impl/states/NewRecordsState;)V", "operations", "", "", "getOperations", "()Ljava/util/List;", "execute", "Lcom/onesignal/core/internal/operations/ExecutionResponse;", "Lcom/onesignal/core/internal/operations/Operation;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes5.dex */
public final class IdentityOperationExecutor implements IOperationExecutor {
    public static final String DELETE_ALIAS = "delete-alias";
    public static final String SET_ALIAS = "set-alias";
    private final IRebuildUserService _buildUserService;
    private final IIdentityBackendService _identityBackend;
    private final IdentityModelStore _identityModelStore;
    private final NewRecordsState _newRecordState;

    /* compiled from: IdentityOperationExecutor.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* loaded from: classes5.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NetworkUtils.ResponseStatusType.values().length];
            iArr[NetworkUtils.ResponseStatusType.RETRYABLE.ordinal()] = 1;
            iArr[NetworkUtils.ResponseStatusType.INVALID.ordinal()] = 2;
            iArr[NetworkUtils.ResponseStatusType.CONFLICT.ordinal()] = 3;
            iArr[NetworkUtils.ResponseStatusType.UNAUTHORIZED.ordinal()] = 4;
            iArr[NetworkUtils.ResponseStatusType.MISSING.ordinal()] = 5;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public IdentityOperationExecutor(IIdentityBackendService _identityBackend, IdentityModelStore _identityModelStore, IRebuildUserService _buildUserService, NewRecordsState _newRecordState) {
        Intrinsics.checkNotNullParameter(_identityBackend, "_identityBackend");
        Intrinsics.checkNotNullParameter(_identityModelStore, "_identityModelStore");
        Intrinsics.checkNotNullParameter(_buildUserService, "_buildUserService");
        Intrinsics.checkNotNullParameter(_newRecordState, "_newRecordState");
        this._identityBackend = _identityBackend;
        this._identityModelStore = _identityModelStore;
        this._buildUserService = _buildUserService;
        this._newRecordState = _newRecordState;
    }

    @Override // com.onesignal.core.internal.operations.IOperationExecutor
    public List<String> getOperations() {
        return CollectionsKt.listOf((Object[]) new String[]{SET_ALIAS, DELETE_ALIAS});
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0283 A[Catch: BackendException -> 0x0044, TRY_LEAVE, TryCatch #3 {BackendException -> 0x0044, blocks: (B:12:0x003f, B:13:0x026a, B:15:0x0283), top: B:11:0x003f }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x015d A[Catch: BackendException -> 0x005e, TRY_LEAVE, TryCatch #1 {BackendException -> 0x005e, blocks: (B:49:0x0059, B:50:0x0144, B:52:0x015d), top: B:48:0x0059 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    @Override // com.onesignal.core.internal.operations.IOperationExecutor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object execute(List<? extends Operation> list, Continuation<? super ExecutionResponse> continuation) {
        IdentityOperationExecutor$execute$1 identityOperationExecutor$execute$1;
        int i;
        IdentityOperationExecutor identityOperationExecutor;
        Operation operation;
        IdentityOperationExecutor identityOperationExecutor2;
        Operation operation2;
        int i2;
        int i3;
        if (continuation instanceof IdentityOperationExecutor$execute$1) {
            identityOperationExecutor$execute$1 = (IdentityOperationExecutor$execute$1) continuation;
            if ((identityOperationExecutor$execute$1.label & Integer.MIN_VALUE) != 0) {
                identityOperationExecutor$execute$1.label -= Integer.MIN_VALUE;
                IdentityOperationExecutor$execute$1 identityOperationExecutor$execute$12 = identityOperationExecutor$execute$1;
                Object obj = identityOperationExecutor$execute$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = identityOperationExecutor$execute$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Logging.debug$default("IdentityOperationExecutor(operations: " + list + ')', null, 2, null);
                    List<? extends Operation> list2 = list;
                    boolean z = list2 instanceof Collection;
                    if (!z || !list2.isEmpty()) {
                        for (Operation operation3 : list2) {
                            if (!(operation3 instanceof SetAliasOperation) && !(operation3 instanceof DeleteAliasOperation)) {
                                throw new Exception("Unrecognized operation(s)! Attempted operations:\n" + list);
                            }
                        }
                    }
                    if (!z || !list2.isEmpty()) {
                        Iterator<T> it = list2.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            if (((Operation) it.next()) instanceof SetAliasOperation) {
                                if (!z || !list2.isEmpty()) {
                                    Iterator<T> it2 = list2.iterator();
                                    while (it2.hasNext()) {
                                        if (((Operation) it2.next()) instanceof DeleteAliasOperation) {
                                            throw new Exception("Can't process SetAliasOperation and DeleteAliasOperation at the same time.");
                                        }
                                    }
                                }
                            }
                        }
                    }
                    Operation operation4 = (Operation) CollectionsKt.last((List) list);
                    if (operation4 instanceof SetAliasOperation) {
                        try {
                            IIdentityBackendService iIdentityBackendService = this._identityBackend;
                            String appId = ((SetAliasOperation) operation4).getAppId();
                            String onesignalId = ((SetAliasOperation) operation4).getOnesignalId();
                            Map<String, String> mapOf = MapsKt.mapOf(TuplesKt.to(((SetAliasOperation) operation4).getLabel(), ((SetAliasOperation) operation4).getValue()));
                            identityOperationExecutor$execute$12.L$0 = this;
                            identityOperationExecutor$execute$12.L$1 = operation4;
                            identityOperationExecutor$execute$12.label = 1;
                            if (iIdentityBackendService.setAlias(appId, IdentityConstants.ONESIGNAL_ID, onesignalId, mapOf, identityOperationExecutor$execute$12) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            identityOperationExecutor = this;
                            operation = operation4;
                            if (Intrinsics.areEqual(identityOperationExecutor._identityModelStore.getModel().getOnesignalId(), ((SetAliasOperation) operation).getOnesignalId())) {
                            }
                            return new ExecutionResponse(ExecutionResult.SUCCESS, null, null, null, 14, null);
                        } catch (BackendException e) {
                            e = e;
                            identityOperationExecutor = this;
                            operation = operation4;
                            i2 = WhenMappings.$EnumSwitchMapping$0[NetworkUtils.INSTANCE.getResponseStatusType(e.getStatusCode()).ordinal()];
                            if (i2 != 1) {
                                return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, null, e.getRetryAfterSeconds(), 6, null);
                            }
                            if (i2 == 2) {
                                return new ExecutionResponse(ExecutionResult.FAIL_NORETRY, null, null, null, 14, null);
                            }
                            if (i2 == 3) {
                                return new ExecutionResponse(ExecutionResult.FAIL_CONFLICT, null, null, e.getRetryAfterSeconds(), 6, null);
                            }
                            if (i2 == 4) {
                                return new ExecutionResponse(ExecutionResult.FAIL_UNAUTHORIZED, null, null, e.getRetryAfterSeconds(), 6, null);
                            }
                            if (i2 != 5) {
                                throw new NoWhenBranchMatchedException();
                            }
                            if (e.getStatusCode() == 404 && identityOperationExecutor._newRecordState.isInMissingRetryWindow(((SetAliasOperation) operation).getOnesignalId())) {
                                return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, null, e.getRetryAfterSeconds(), 6, null);
                            }
                            SetAliasOperation setAliasOperation = (SetAliasOperation) operation;
                            List<Operation> rebuildOperationsIfCurrentUser = identityOperationExecutor._buildUserService.getRebuildOperationsIfCurrentUser(setAliasOperation.getAppId(), setAliasOperation.getOnesignalId());
                            if (rebuildOperationsIfCurrentUser == null) {
                                return new ExecutionResponse(ExecutionResult.FAIL_NORETRY, null, null, null, 14, null);
                            }
                            return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, rebuildOperationsIfCurrentUser, e.getRetryAfterSeconds(), 2, null);
                        }
                    }
                    if (operation4 instanceof DeleteAliasOperation) {
                        try {
                            IIdentityBackendService iIdentityBackendService2 = this._identityBackend;
                            String appId2 = ((DeleteAliasOperation) operation4).getAppId();
                            String onesignalId2 = ((DeleteAliasOperation) operation4).getOnesignalId();
                            String label = ((DeleteAliasOperation) operation4).getLabel();
                            identityOperationExecutor$execute$12.L$0 = this;
                            identityOperationExecutor$execute$12.L$1 = operation4;
                            identityOperationExecutor$execute$12.label = 2;
                            if (iIdentityBackendService2.deleteAlias(appId2, IdentityConstants.ONESIGNAL_ID, onesignalId2, label, identityOperationExecutor$execute$12) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            identityOperationExecutor2 = this;
                            operation2 = operation4;
                            if (Intrinsics.areEqual(identityOperationExecutor2._identityModelStore.getModel().getOnesignalId(), ((DeleteAliasOperation) operation2).getOnesignalId())) {
                            }
                        } catch (BackendException e2) {
                            e = e2;
                            identityOperationExecutor2 = this;
                            operation2 = operation4;
                            i3 = WhenMappings.$EnumSwitchMapping$0[NetworkUtils.INSTANCE.getResponseStatusType(e.getStatusCode()).ordinal()];
                            if (i3 != 1) {
                                return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, null, e.getRetryAfterSeconds(), 6, null);
                            }
                            if (i3 == 2) {
                                return new ExecutionResponse(ExecutionResult.FAIL_NORETRY, null, null, null, 14, null);
                            }
                            if (i3 == 3) {
                                return new ExecutionResponse(ExecutionResult.SUCCESS, null, null, null, 14, null);
                            }
                            if (i3 == 4) {
                                return new ExecutionResponse(ExecutionResult.FAIL_UNAUTHORIZED, null, null, e.getRetryAfterSeconds(), 6, null);
                            }
                            if (i3 == 5) {
                                if (e.getStatusCode() == 404 && identityOperationExecutor2._newRecordState.isInMissingRetryWindow(((DeleteAliasOperation) operation2).getOnesignalId())) {
                                    return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, null, e.getRetryAfterSeconds(), 6, null);
                                }
                                return new ExecutionResponse(ExecutionResult.SUCCESS, null, null, null, 14, null);
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    return new ExecutionResponse(ExecutionResult.SUCCESS, null, null, null, 14, null);
                }
                if (i == 1) {
                    operation = (Operation) identityOperationExecutor$execute$12.L$1;
                    identityOperationExecutor = (IdentityOperationExecutor) identityOperationExecutor$execute$12.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        if (Intrinsics.areEqual(identityOperationExecutor._identityModelStore.getModel().getOnesignalId(), ((SetAliasOperation) operation).getOnesignalId())) {
                            Model.setStringProperty$default(identityOperationExecutor._identityModelStore.getModel(), ((SetAliasOperation) operation).getLabel(), ((SetAliasOperation) operation).getValue(), ModelChangeTags.HYDRATE, false, 8, null);
                        }
                        return new ExecutionResponse(ExecutionResult.SUCCESS, null, null, null, 14, null);
                    } catch (BackendException e3) {
                        e = e3;
                        i2 = WhenMappings.$EnumSwitchMapping$0[NetworkUtils.INSTANCE.getResponseStatusType(e.getStatusCode()).ordinal()];
                        if (i2 != 1) {
                        }
                    }
                } else if (i == 2) {
                    operation2 = (Operation) identityOperationExecutor$execute$12.L$1;
                    identityOperationExecutor2 = (IdentityOperationExecutor) identityOperationExecutor$execute$12.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        if (Intrinsics.areEqual(identityOperationExecutor2._identityModelStore.getModel().getOnesignalId(), ((DeleteAliasOperation) operation2).getOnesignalId())) {
                            Model.setOptStringProperty$default(identityOperationExecutor2._identityModelStore.getModel(), ((DeleteAliasOperation) operation2).getLabel(), null, ModelChangeTags.HYDRATE, false, 8, null);
                        }
                        return new ExecutionResponse(ExecutionResult.SUCCESS, null, null, null, 14, null);
                    } catch (BackendException e4) {
                        e = e4;
                        i3 = WhenMappings.$EnumSwitchMapping$0[NetworkUtils.INSTANCE.getResponseStatusType(e.getStatusCode()).ordinal()];
                        if (i3 != 1) {
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        identityOperationExecutor$execute$1 = new IdentityOperationExecutor$execute$1(this, continuation);
        IdentityOperationExecutor$execute$1 identityOperationExecutor$execute$122 = identityOperationExecutor$execute$1;
        Object obj2 = identityOperationExecutor$execute$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = identityOperationExecutor$execute$122.label;
        if (i != 0) {
        }
    }
}
