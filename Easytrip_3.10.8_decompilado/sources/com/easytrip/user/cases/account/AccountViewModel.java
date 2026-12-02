package com.easytrip.user.cases.account;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.core.datasource.account.AccountDatasource;
import com.easytrip.user.core.models.AccountData;
import com.easytrip.user.core.models.AccountResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: AccountViewModel.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0013\u001a\u00020\u0014J\b\u0010\u0015\u001a\u0004\u0018\u00010\u0007R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\r¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/easytrip/user/cases/account/AccountViewModel;", "Landroidx/lifecycle/ViewModel;", "accountDatasource", "Lcom/easytrip/user/core/datasource/account/AccountDatasource;", "(Lcom/easytrip/user/core/datasource/account/AccountDatasource;)V", "_accountData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/core/models/AccountData;", "_accountResource", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/AccountResponse;", "accountData", "Landroidx/lifecycle/LiveData;", "getAccountData", "()Landroidx/lifecycle/LiveData;", "accountDataValue", "accountResource", "getAccountResource", "getAccount", "", "getAccountDataValue", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AccountViewModel extends ViewModel {
    private final MutableLiveData<AccountData> _accountData;
    private final MutableLiveData<Event<Resource<AccountResponse>>> _accountResource;
    private final LiveData<AccountData> accountData;
    private AccountData accountDataValue;
    private final AccountDatasource accountDatasource;
    private final LiveData<Event<Resource<AccountResponse>>> accountResource;

    public AccountViewModel(AccountDatasource accountDatasource) {
        Intrinsics.checkNotNullParameter(accountDatasource, "accountDatasource");
        this.accountDatasource = accountDatasource;
        MutableLiveData<AccountData> mutableLiveData = new MutableLiveData<>();
        this._accountData = mutableLiveData;
        this.accountData = mutableLiveData;
        MutableLiveData<Event<Resource<AccountResponse>>> mutableLiveData2 = new MutableLiveData<>();
        this._accountResource = mutableLiveData2;
        this.accountResource = mutableLiveData2;
    }

    public final LiveData<AccountData> getAccountData() {
        return this.accountData;
    }

    public final LiveData<Event<Resource<AccountResponse>>> getAccountResource() {
        return this.accountResource;
    }

    public final AccountData getAccountDataValue() {
        return this.accountDataValue;
    }

    public final void getAccount() {
        this._accountResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AccountViewModel$getAccount$1(this, null), 3, null);
    }
}
