package com.easytrip.user.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.easytrip.user.R;
import com.easytrip.user.cases.login.LoginViewModel;
import com.facebook.login.widget.LoginButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public class FragmentLoginBindingImpl extends FragmentLoginBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private InverseBindingListener accountInputandroidTextAttrChanged;
    private long mDirtyFlags;
    private final ScrollView mboundView0;
    private InverseBindingListener passwordInputandroidTextAttrChanged;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.img_header, 3);
        sparseIntArray.put(R.id.txt_title, 4);
        sparseIntArray.put(R.id.txt_desc_welcome, 5);
        sparseIntArray.put(R.id.txt_desc, 6);
        sparseIntArray.put(R.id.account_input_layout, 7);
        sparseIntArray.put(R.id.password_input_layout, 8);
        sparseIntArray.put(R.id.btn_forgot_nip, 9);
        sparseIntArray.put(R.id.btn_continue, 10);
        sparseIntArray.put(R.id.sign_in_button_google, 11);
        sparseIntArray.put(R.id.login_button, 12);
        sparseIntArray.put(R.id.loader, 13);
        sparseIntArray.put(R.id.loaderGoogle, 14);
        sparseIntArray.put(R.id.loaderFacebook, 15);
        sparseIntArray.put(R.id.txt_no_account_label, 16);
        sparseIntArray.put(R.id.txt_create_account_label, 17);
        sparseIntArray.put(R.id.btn_register, 18);
    }

    public FragmentLoginBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 19, sIncludes, sViewsWithIds));
    }

    private FragmentLoginBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextInputEditText) objArr[1], (TextInputLayout) objArr[7], (Button) objArr[10], (TextView) objArr[9], (Button) objArr[18], (ImageView) objArr[3], (ProgressBar) objArr[13], (ProgressBar) objArr[15], (ProgressBar) objArr[14], (LoginButton) objArr[12], (TextInputEditText) objArr[2], (TextInputLayout) objArr[8], (Button) objArr[11], (TextView) objArr[17], (TextView) objArr[6], (TextView) objArr[5], (TextView) objArr[16], (TextView) objArr[4]);
        this.accountInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentLoginBindingImpl.1
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentLoginBindingImpl.this.accountInput);
                LoginViewModel loginViewModel = FragmentLoginBindingImpl.this.mViewModel;
                if (loginViewModel != null) {
                    loginViewModel.setEmail(textString);
                }
            }
        };
        this.passwordInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentLoginBindingImpl.2
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentLoginBindingImpl.this.passwordInput);
                LoginViewModel loginViewModel = FragmentLoginBindingImpl.this.mViewModel;
                if (loginViewModel != null) {
                    loginViewModel.setPassword(textString);
                }
            }
        };
        this.mDirtyFlags = -1L;
        this.accountInput.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[0];
        this.mboundView0 = scrollView;
        scrollView.setTag(null);
        this.passwordInput.setTag(null);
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
        setViewModel((LoginViewModel) obj);
        return true;
    }

    @Override // com.easytrip.user.databinding.FragmentLoginBinding
    public void setViewModel(LoginViewModel loginViewModel) {
        this.mViewModel = loginViewModel;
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
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        LoginViewModel loginViewModel = this.mViewModel;
        long j2 = 3 & j;
        if (j2 == 0 || loginViewModel == null) {
            str = null;
            str2 = null;
        } else {
            str2 = loginViewModel.getEmail();
            str = loginViewModel.getPassword();
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.accountInput, str2);
            TextViewBindingAdapter.setText(this.passwordInput, str);
        }
        if ((j & 2) != 0) {
            TextViewBindingAdapter.setTextWatcher(this.accountInput, null, null, null, this.accountInputandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.passwordInput, null, null, null, this.passwordInputandroidTextAttrChanged);
        }
    }
}
