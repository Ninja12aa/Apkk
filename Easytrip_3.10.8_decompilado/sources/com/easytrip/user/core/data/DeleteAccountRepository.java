package com.easytrip.user.core.data;

import com.easytrip.user.core.datasource.deleteAccount.DeleteAccountDatasource;
import com.easytrip.user.core.models.deleteAccount.DeleteAccountRequest;
import com.easytrip.user.core.models.deleteAccount.DeleteAccountResponse;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DeleteAccountRepository.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/easytrip/user/core/data/DeleteAccountRepository;", "", "tokenManager", "Lcom/easytrip/user/core/data/TokenManager;", "deleteAccountDatasource", "Lcom/easytrip/user/core/datasource/deleteAccount/DeleteAccountDatasource;", "(Lcom/easytrip/user/core/data/TokenManager;Lcom/easytrip/user/core/datasource/deleteAccount/DeleteAccountDatasource;)V", "<set-?>", "", "token", "getToken", "()Ljava/lang/String;", "logoutOutDeleteAccoutUser", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/deleteAccount/DeleteAccountResponse;", "deleteAccountRequest", "Lcom/easytrip/user/core/models/deleteAccount/DeleteAccountRequest;", "(Lcom/easytrip/user/core/models/deleteAccount/DeleteAccountRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class DeleteAccountRepository {
    private final DeleteAccountDatasource deleteAccountDatasource;
    private String token;
    private final TokenManager tokenManager;

    public DeleteAccountRepository(TokenManager tokenManager, DeleteAccountDatasource deleteAccountDatasource) {
        Intrinsics.checkNotNullParameter(tokenManager, "tokenManager");
        Intrinsics.checkNotNullParameter(deleteAccountDatasource, "deleteAccountDatasource");
        this.tokenManager = tokenManager;
        this.deleteAccountDatasource = deleteAccountDatasource;
        this.token = null;
    }

    public final String getToken() {
        return this.token;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object logoutOutDeleteAccoutUser(DeleteAccountRequest deleteAccountRequest, Continuation<? super Resource<DeleteAccountResponse>> continuation) {
        DeleteAccountRepository$logoutOutDeleteAccoutUser$1 deleteAccountRepository$logoutOutDeleteAccoutUser$1;
        int i;
        DeleteAccountRepository deleteAccountRepository;
        Resource resource;
        if (continuation instanceof DeleteAccountRepository$logoutOutDeleteAccoutUser$1) {
            deleteAccountRepository$logoutOutDeleteAccoutUser$1 = (DeleteAccountRepository$logoutOutDeleteAccoutUser$1) continuation;
            if ((deleteAccountRepository$logoutOutDeleteAccoutUser$1.label & Integer.MIN_VALUE) != 0) {
                deleteAccountRepository$logoutOutDeleteAccoutUser$1.label -= Integer.MIN_VALUE;
                Object obj = deleteAccountRepository$logoutOutDeleteAccoutUser$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = deleteAccountRepository$logoutOutDeleteAccoutUser$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    this.tokenManager.getTokenAuthenticated();
                    DeleteAccountDatasource deleteAccountDatasource = this.deleteAccountDatasource;
                    deleteAccountRepository$logoutOutDeleteAccoutUser$1.L$0 = this;
                    deleteAccountRepository$logoutOutDeleteAccoutUser$1.label = 1;
                    obj = deleteAccountDatasource.deleteAccount(deleteAccountRequest, deleteAccountRepository$logoutOutDeleteAccoutUser$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    deleteAccountRepository = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    deleteAccountRepository = (DeleteAccountRepository) deleteAccountRepository$logoutOutDeleteAccoutUser$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                resource = (Resource) obj;
                if (resource.getStatus() == Status.SUCCESS) {
                    deleteAccountRepository.tokenManager.clearAuthenticatedToken();
                    deleteAccountRepository.token = null;
                }
                deleteAccountRepository.tokenManager.getTokenAuthenticated();
                return resource;
            }
        }
        deleteAccountRepository$logoutOutDeleteAccoutUser$1 = new DeleteAccountRepository$logoutOutDeleteAccoutUser$1(this, continuation);
        Object obj2 = deleteAccountRepository$logoutOutDeleteAccoutUser$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = deleteAccountRepository$logoutOutDeleteAccoutUser$1.label;
        if (i != 0) {
        }
        resource = (Resource) obj2;
        if (resource.getStatus() == Status.SUCCESS) {
        }
        deleteAccountRepository.tokenManager.getTokenAuthenticated();
        return resource;
    }
}
