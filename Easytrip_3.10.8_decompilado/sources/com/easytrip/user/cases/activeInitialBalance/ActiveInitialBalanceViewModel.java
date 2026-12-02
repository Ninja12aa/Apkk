package com.easytrip.user.cases.activeInitialBalance;

import android.util.Patterns;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.R;
import com.easytrip.user.core.datasource.activeInitialbalance.ActiveInitialBalanceDatasource;
import com.easytrip.user.core.models.activeInitialBalance.ActiveInitialBalanceResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: ActiveInitialBalanceViewModel.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0015\u001a\u00020\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0002J\u0006\u0010\u0018\u001a\u00020\u0013J\u0006\u0010\u0019\u001a\u00020\u0013J\b\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u001bH\u0002J\u000e\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u0013J\u000e\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u0013R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR#\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\r¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/easytrip/user/cases/activeInitialBalance/ActiveInitialBalanceViewModel;", "Landroidx/lifecycle/ViewModel;", "activeInitialBalanceDatasource", "Lcom/easytrip/user/core/datasource/activeInitialbalance/ActiveInitialBalanceDatasource;", "(Lcom/easytrip/user/core/datasource/activeInitialbalance/ActiveInitialBalanceDatasource;)V", "_activeBalanceForm", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/cases/activeInitialBalance/ActiveInitialBalanceFormState;", "_activeBalanceResource", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/activeInitialBalance/ActiveInitialBalanceResponse;", "activeBalanceForm", "Landroidx/lifecycle/LiveData;", "getActiveBalanceForm", "()Landroidx/lifecycle/LiveData;", "activeBalanceResource", "getActiveBalanceResource", "shopifyEmail", "", "shopifyOrder", "activeBalance", "", "activeBalanceDataChanged", "getShopifyEmail", "getShopifyOrder", "isShopifyEmailValid", "", "isShopifyOrderValid", "setShopifyEmail", "value", "setShopifyOrder", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ActiveInitialBalanceViewModel extends ViewModel {
    private final MutableLiveData<ActiveInitialBalanceFormState> _activeBalanceForm;
    private final MutableLiveData<Event<Resource<ActiveInitialBalanceResponse>>> _activeBalanceResource;
    private final LiveData<ActiveInitialBalanceFormState> activeBalanceForm;
    private final LiveData<Event<Resource<ActiveInitialBalanceResponse>>> activeBalanceResource;
    private final ActiveInitialBalanceDatasource activeInitialBalanceDatasource;
    private String shopifyEmail;
    private String shopifyOrder;

    public ActiveInitialBalanceViewModel(ActiveInitialBalanceDatasource activeInitialBalanceDatasource) {
        Intrinsics.checkNotNullParameter(activeInitialBalanceDatasource, "activeInitialBalanceDatasource");
        this.activeInitialBalanceDatasource = activeInitialBalanceDatasource;
        this.shopifyEmail = "";
        this.shopifyOrder = "";
        MutableLiveData<ActiveInitialBalanceFormState> mutableLiveData = new MutableLiveData<>();
        this._activeBalanceForm = mutableLiveData;
        this.activeBalanceForm = mutableLiveData;
        MutableLiveData<Event<Resource<ActiveInitialBalanceResponse>>> mutableLiveData2 = new MutableLiveData<>();
        this._activeBalanceResource = mutableLiveData2;
        this.activeBalanceResource = mutableLiveData2;
        mutableLiveData.setValue(new ActiveInitialBalanceFormState(null, null, false, 3, null));
    }

    public final LiveData<ActiveInitialBalanceFormState> getActiveBalanceForm() {
        return this.activeBalanceForm;
    }

    public final LiveData<Event<Resource<ActiveInitialBalanceResponse>>> getActiveBalanceResource() {
        return this.activeBalanceResource;
    }

    public final String getShopifyEmail() {
        return this.shopifyEmail;
    }

    public final void setShopifyEmail(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.shopifyEmail, value)) {
            return;
        }
        this.shopifyEmail = value;
        activeBalanceDataChanged();
    }

    public final String getShopifyOrder() {
        return this.shopifyOrder;
    }

    public final void setShopifyOrder(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.shopifyOrder, value)) {
            return;
        }
        this.shopifyOrder = StringsKt.trim((CharSequence) value).toString();
        activeBalanceDataChanged();
    }

    public final void activeBalance() {
        this._activeBalanceResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ActiveInitialBalanceViewModel$activeBalance$1(this, null), 3, null);
    }

    private final void activeBalanceDataChanged() {
        if (!isShopifyEmailValid()) {
            this._activeBalanceForm.setValue(new ActiveInitialBalanceFormState(Integer.valueOf(R.string.error_input_email), null, false, 6, null));
        } else if (!isShopifyOrderValid()) {
            this._activeBalanceForm.setValue(new ActiveInitialBalanceFormState(null, Integer.valueOf(R.string.error_input_order_number), false, 5, null));
        } else {
            this._activeBalanceForm.setValue(new ActiveInitialBalanceFormState(null, null, true, 3, null));
        }
    }

    private final boolean isShopifyEmailValid() {
        return StringsKt.trim((CharSequence) this.shopifyEmail).toString().length() > 0 && Patterns.EMAIL_ADDRESS.matcher(this.shopifyEmail).matches();
    }

    private final boolean isShopifyOrderValid() {
        return this.shopifyOrder.length() > 0;
    }
}
