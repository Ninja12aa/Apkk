package com.easytrip.user.cases.deleteAccount;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.core.data.DeleteAccountRepository;
import com.easytrip.user.core.models.deleteAccount.DeleteAccountResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: DeleteAccountViewModel.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u000fJ\u000e\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u000fR \u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/easytrip/user/cases/deleteAccount/DeleteAccountViewModel;", "Landroidx/lifecycle/ViewModel;", "deleteAccountRepository", "Lcom/easytrip/user/core/data/DeleteAccountRepository;", "(Lcom/easytrip/user/core/data/DeleteAccountRepository;)V", "_deleteAccountResource", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/deleteAccount/DeleteAccountResponse;", "deleteAccountResource", "Landroidx/lifecycle/LiveData;", "getDeleteAccountResource", "()Landroidx/lifecycle/LiveData;", "reasonCancelAccount", "", "deleteAccount", "", "getReasonCancelAccount", "setReasonCancelAccount", "value", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class DeleteAccountViewModel extends ViewModel {
    private final MutableLiveData<Event<Resource<DeleteAccountResponse>>> _deleteAccountResource;
    private final DeleteAccountRepository deleteAccountRepository;
    private final LiveData<Event<Resource<DeleteAccountResponse>>> deleteAccountResource;
    private String reasonCancelAccount;

    public DeleteAccountViewModel(DeleteAccountRepository deleteAccountRepository) {
        Intrinsics.checkNotNullParameter(deleteAccountRepository, "deleteAccountRepository");
        this.deleteAccountRepository = deleteAccountRepository;
        this.reasonCancelAccount = "";
        MutableLiveData<Event<Resource<DeleteAccountResponse>>> mutableLiveData = new MutableLiveData<>();
        this._deleteAccountResource = mutableLiveData;
        this.deleteAccountResource = mutableLiveData;
    }

    public final LiveData<Event<Resource<DeleteAccountResponse>>> getDeleteAccountResource() {
        return this.deleteAccountResource;
    }

    public final String getReasonCancelAccount() {
        return this.reasonCancelAccount;
    }

    public final void setReasonCancelAccount(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.reasonCancelAccount, value)) {
            return;
        }
        this.reasonCancelAccount = StringsKt.trim((CharSequence) value).toString();
    }

    public final void deleteAccount() {
        this._deleteAccountResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new DeleteAccountViewModel$deleteAccount$1(this, null), 3, null);
    }
}
