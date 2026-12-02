package com.easytrip.user.cases.changePassword;

import androidx.autofill.HintConstants;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.R;
import com.easytrip.user.core.datasource.changePassword.ChangePasswordDatasource;
import com.easytrip.user.core.models.ChangePasswordResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: ChangePasswordViewModel.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0016\u001a\u00020\u0017J\b\u0010\u0018\u001a\u00020\u0017H\u0002J\u0006\u0010\u0019\u001a\u00020\u0013J\u0006\u0010\u001a\u001a\u00020\u0013J\u0006\u0010\u001b\u001a\u00020\u0013J\b\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u001dH\u0002J\b\u0010\u001f\u001a\u00020\u001dH\u0002J\u000e\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u0013J\u000e\u0010\"\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u0013J\u000e\u0010#\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u0013R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR#\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\r¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/easytrip/user/cases/changePassword/ChangePasswordViewModel;", "Landroidx/lifecycle/ViewModel;", "changePasswordDatasource", "Lcom/easytrip/user/core/datasource/changePassword/ChangePasswordDatasource;", "(Lcom/easytrip/user/core/datasource/changePassword/ChangePasswordDatasource;)V", "_changePasswordForm", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/cases/changePassword/ChangePasswordFormState;", "_changePasswordResource", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/ChangePasswordResponse;", "changePasswordForm", "Landroidx/lifecycle/LiveData;", "getChangePasswordForm", "()Landroidx/lifecycle/LiveData;", "changePasswordResource", "getChangePasswordResource", "currentPassword", "", HintConstants.AUTOFILL_HINT_NEW_PASSWORD, "newPasswordConfirmation", "changePassword", "", "changePasswordDataChanged", "getCurrentPassword", "getNewPassword", "getNewPasswordConfirmation", "isCurrentPasswordValid", "", "isNewPasswordConfirmationValid", "isNewPasswordValid", "setCurrentPassword", "value", "setNewPassword", "setNewPasswordConfirmation", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ChangePasswordViewModel extends ViewModel {
    private final MutableLiveData<ChangePasswordFormState> _changePasswordForm;
    private final MutableLiveData<Event<Resource<ChangePasswordResponse>>> _changePasswordResource;
    private final ChangePasswordDatasource changePasswordDatasource;
    private final LiveData<ChangePasswordFormState> changePasswordForm;
    private final LiveData<Event<Resource<ChangePasswordResponse>>> changePasswordResource;
    private String currentPassword;
    private String newPassword;
    private String newPasswordConfirmation;

    public ChangePasswordViewModel(ChangePasswordDatasource changePasswordDatasource) {
        Intrinsics.checkNotNullParameter(changePasswordDatasource, "changePasswordDatasource");
        this.changePasswordDatasource = changePasswordDatasource;
        this.currentPassword = "";
        this.newPassword = "";
        this.newPasswordConfirmation = "";
        MutableLiveData<ChangePasswordFormState> mutableLiveData = new MutableLiveData<>();
        this._changePasswordForm = mutableLiveData;
        this.changePasswordForm = mutableLiveData;
        MutableLiveData<Event<Resource<ChangePasswordResponse>>> mutableLiveData2 = new MutableLiveData<>();
        this._changePasswordResource = mutableLiveData2;
        this.changePasswordResource = mutableLiveData2;
        mutableLiveData.setValue(new ChangePasswordFormState(null, null, null, false, 7, null));
    }

    public final LiveData<ChangePasswordFormState> getChangePasswordForm() {
        return this.changePasswordForm;
    }

    public final LiveData<Event<Resource<ChangePasswordResponse>>> getChangePasswordResource() {
        return this.changePasswordResource;
    }

    public final String getCurrentPassword() {
        return this.currentPassword;
    }

    public final void setCurrentPassword(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.currentPassword, value)) {
            return;
        }
        this.currentPassword = StringsKt.trim((CharSequence) value).toString();
        changePasswordDataChanged();
    }

    public final String getNewPassword() {
        return this.newPassword;
    }

    public final void setNewPassword(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.newPassword, value)) {
            return;
        }
        this.newPassword = value;
        changePasswordDataChanged();
    }

    public final String getNewPasswordConfirmation() {
        return this.newPasswordConfirmation;
    }

    public final void setNewPasswordConfirmation(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.newPasswordConfirmation, value)) {
            return;
        }
        this.newPasswordConfirmation = value;
        changePasswordDataChanged();
    }

    public final void changePassword() {
        this._changePasswordResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ChangePasswordViewModel$changePassword$1(this, null), 3, null);
    }

    private final void changePasswordDataChanged() {
        boolean isCurrentPasswordValid = isCurrentPasswordValid();
        Integer valueOf = Integer.valueOf(R.string.error_input_password);
        if (!isCurrentPasswordValid) {
            this._changePasswordForm.setValue(new ChangePasswordFormState(valueOf, null, null, false, 14, null));
            return;
        }
        if (!isNewPasswordValid()) {
            this._changePasswordForm.setValue(new ChangePasswordFormState(null, valueOf, null, false, 13, null));
        } else if (!isNewPasswordConfirmationValid()) {
            this._changePasswordForm.setValue(new ChangePasswordFormState(null, null, Integer.valueOf(R.string.error_input_password_confirmation), false, 11, null));
        } else {
            this._changePasswordForm.setValue(new ChangePasswordFormState(null, null, null, true, 7, null));
        }
    }

    private final boolean isCurrentPasswordValid() {
        return this.currentPassword.length() > 0;
    }

    private final boolean isNewPasswordValid() {
        return this.newPassword.length() > 0;
    }

    private final boolean isNewPasswordConfirmationValid() {
        return this.newPasswordConfirmation.length() > 0 && Intrinsics.areEqual(this.newPasswordConfirmation, this.newPassword);
    }
}
