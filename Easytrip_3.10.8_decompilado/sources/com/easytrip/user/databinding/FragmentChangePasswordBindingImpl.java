package com.easytrip.user.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.easytrip.user.R;
import com.easytrip.user.cases.changePassword.ChangePasswordViewModel;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public class FragmentChangePasswordBindingImpl extends FragmentChangePasswordBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private InverseBindingListener currentPasswordInputandroidTextAttrChanged;
    private long mDirtyFlags;
    private final ScrollView mboundView0;
    private InverseBindingListener newPasswordConfirmationInputandroidTextAttrChanged;
    private InverseBindingListener newPasswordInputandroidTextAttrChanged;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.current_password_input_layout, 4);
        sparseIntArray.put(R.id.new_password_input_layout, 5);
        sparseIntArray.put(R.id.new_password_confirmation_input_layout, 6);
        sparseIntArray.put(R.id.txt_label_required_fields, 7);
        sparseIntArray.put(R.id.btn_continue, 8);
        sparseIntArray.put(R.id.loader, 9);
        sparseIntArray.put(R.id.btn_back, 10);
    }

    public FragmentChangePasswordBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 11, sIncludes, sViewsWithIds));
    }

    private FragmentChangePasswordBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[10], (Button) objArr[8], (TextInputEditText) objArr[1], (TextInputLayout) objArr[4], (ProgressBar) objArr[9], (TextInputEditText) objArr[3], (TextInputLayout) objArr[6], (TextInputEditText) objArr[2], (TextInputLayout) objArr[5], (TextView) objArr[7]);
        this.currentPasswordInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentChangePasswordBindingImpl.1
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentChangePasswordBindingImpl.this.currentPasswordInput);
                ChangePasswordViewModel changePasswordViewModel = FragmentChangePasswordBindingImpl.this.mViewModel;
                if (changePasswordViewModel != null) {
                    changePasswordViewModel.setCurrentPassword(textString);
                }
            }
        };
        this.newPasswordConfirmationInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentChangePasswordBindingImpl.2
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentChangePasswordBindingImpl.this.newPasswordConfirmationInput);
                ChangePasswordViewModel changePasswordViewModel = FragmentChangePasswordBindingImpl.this.mViewModel;
                if (changePasswordViewModel != null) {
                    changePasswordViewModel.setNewPasswordConfirmation(textString);
                }
            }
        };
        this.newPasswordInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentChangePasswordBindingImpl.3
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentChangePasswordBindingImpl.this.newPasswordInput);
                ChangePasswordViewModel changePasswordViewModel = FragmentChangePasswordBindingImpl.this.mViewModel;
                if (changePasswordViewModel != null) {
                    changePasswordViewModel.setNewPassword(textString);
                }
            }
        };
        this.mDirtyFlags = -1L;
        this.currentPasswordInput.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[0];
        this.mboundView0 = scrollView;
        scrollView.setTag(null);
        this.newPasswordConfirmationInput.setTag(null);
        this.newPasswordInput.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.mDirtyFlags != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        if (1 != i) {
            return false;
        }
        setViewModel((ChangePasswordViewModel) obj);
        return true;
    }

    @Override // com.easytrip.user.databinding.FragmentChangePasswordBinding
    public void setViewModel(ChangePasswordViewModel changePasswordViewModel) {
        this.mViewModel = changePasswordViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(1);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        String str;
        String str2;
        String str3;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        ChangePasswordViewModel changePasswordViewModel = this.mViewModel;
        long j2 = 3 & j;
        if (j2 == 0 || changePasswordViewModel == null) {
            str = null;
            str2 = null;
            str3 = null;
        } else {
            str2 = changePasswordViewModel.getNewPassword();
            str3 = changePasswordViewModel.getCurrentPassword();
            str = changePasswordViewModel.getNewPasswordConfirmation();
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.currentPasswordInput, str3);
            TextViewBindingAdapter.setText(this.newPasswordConfirmationInput, str);
            TextViewBindingAdapter.setText(this.newPasswordInput, str2);
        }
        if ((j & 2) != 0) {
            TextViewBindingAdapter.setTextWatcher(this.currentPasswordInput, null, null, null, this.currentPasswordInputandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.newPasswordConfirmationInput, null, null, null, this.newPasswordConfirmationInputandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.newPasswordInput, null, null, null, this.newPasswordInputandroidTextAttrChanged);
        }
    }
}
