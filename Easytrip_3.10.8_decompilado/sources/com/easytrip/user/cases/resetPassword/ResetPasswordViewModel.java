package com.easytrip.user.cases.resetPassword;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.R;
import com.easytrip.user.core.datasource.resetPassword.ResetPasswordDatasource;
import com.easytrip.user.core.models.ResetPasswordResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: ResetPasswordViewModel.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\u0006\u0010\u0016\u001a\u00020\rJ\b\u0010\u0017\u001a\u00020\u0018H\u0002J\u0006\u0010\u0019\u001a\u00020\u0015J\u000e\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\rR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R#\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/easytrip/user/cases/resetPassword/ResetPasswordViewModel;", "Landroidx/lifecycle/ViewModel;", "resetPasswordDatasource", "Lcom/easytrip/user/core/datasource/resetPassword/ResetPasswordDatasource;", "(Lcom/easytrip/user/core/datasource/resetPassword/ResetPasswordDatasource;)V", "_resetPasswordForm", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/cases/resetPassword/ResetPasswordFormState;", "_resetPasswordResource", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/ResetPasswordResponse;", "email", "", "resetPasswordForm", "Landroidx/lifecycle/LiveData;", "getResetPasswordForm", "()Landroidx/lifecycle/LiveData;", "resetPasswordResource", "getResetPasswordResource", "ResetPasswordDataChanged", "", "getEmail", "isUserNameValid", "", "resetPassword", "setEmail", "value", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ResetPasswordViewModel extends ViewModel {
    private final MutableLiveData<ResetPasswordFormState> _resetPasswordForm;
    private final MutableLiveData<Event<Resource<ResetPasswordResponse>>> _resetPasswordResource;
    private String email;
    private final ResetPasswordDatasource resetPasswordDatasource;
    private final LiveData<ResetPasswordFormState> resetPasswordForm;
    private final LiveData<Event<Resource<ResetPasswordResponse>>> resetPasswordResource;

    public ResetPasswordViewModel(ResetPasswordDatasource resetPasswordDatasource) {
        Intrinsics.checkNotNullParameter(resetPasswordDatasource, "resetPasswordDatasource");
        this.resetPasswordDatasource = resetPasswordDatasource;
        this.email = "";
        MutableLiveData<ResetPasswordFormState> mutableLiveData = new MutableLiveData<>();
        this._resetPasswordForm = mutableLiveData;
        this.resetPasswordForm = mutableLiveData;
        MutableLiveData<Event<Resource<ResetPasswordResponse>>> mutableLiveData2 = new MutableLiveData<>();
        this._resetPasswordResource = mutableLiveData2;
        this.resetPasswordResource = mutableLiveData2;
        mutableLiveData.setValue(new ResetPasswordFormState(null, false, 1, null));
    }

    public final LiveData<ResetPasswordFormState> getResetPasswordForm() {
        return this.resetPasswordForm;
    }

    public final LiveData<Event<Resource<ResetPasswordResponse>>> getResetPasswordResource() {
        return this.resetPasswordResource;
    }

    public final String getEmail() {
        return this.email;
    }

    public final void setEmail(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.email, value)) {
            return;
        }
        this.email = StringsKt.trim((CharSequence) value).toString();
        ResetPasswordDataChanged();
    }

    public final void resetPassword() {
        this._resetPasswordResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ResetPasswordViewModel$resetPassword$1(this, null), 3, null);
    }

    private final void ResetPasswordDataChanged() {
        if (!isUserNameValid()) {
            this._resetPasswordForm.setValue(new ResetPasswordFormState(Integer.valueOf(R.string.error_input), false, 2, null));
        } else {
            this._resetPasswordForm.setValue(new ResetPasswordFormState(null, true, 1, null));
        }
    }

    private final boolean isUserNameValid() {
        return this.email.length() > 0;
    }
}
