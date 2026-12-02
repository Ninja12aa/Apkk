package com.easytrip.user.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.easytrip.user.R;
import com.easytrip.user.cases.register.RegisterViewModel;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public class FragmentRegisterBindingImpl extends FragmentRegisterBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private InverseBindingListener accountInputandroidTextAttrChanged;
    private long mDirtyFlags;
    private final ScrollView mboundView0;
    private InverseBindingListener passwordConfirmInputandroidTextAttrChanged;
    private InverseBindingListener passwordInputandroidTextAttrChanged;
    private InverseBindingListener tagInputandroidTextAttrChanged;
    private InverseBindingListener telInputandroidTextAttrChanged;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.img_header, 6);
        sparseIntArray.put(R.id.txt_title, 7);
        sparseIntArray.put(R.id.txt_desc, 8);
        sparseIntArray.put(R.id.account_input_layout, 9);
        sparseIntArray.put(R.id.tel_input_layout, 10);
        sparseIntArray.put(R.id.clContainerTag, 11);
        sparseIntArray.put(R.id.glOneTagRegister, 12);
        sparseIntArray.put(R.id.ivCaptureBarCode, 13);
        sparseIntArray.put(R.id.help_tag, 14);
        sparseIntArray.put(R.id.password_input_layout, 15);
        sparseIntArray.put(R.id.password_confirm_input_layout, 16);
        sparseIntArray.put(R.id.txt_label_required_fields, 17);
        sparseIntArray.put(R.id.switch_terms_conditions, 18);
        sparseIntArray.put(R.id.txt_label_first_aux, 19);
        sparseIntArray.put(R.id.accept_terms_condition_label, 20);
        sparseIntArray.put(R.id.txt_label_aux, 21);
        sparseIntArray.put(R.id.accept_privacy_label, 22);
        sparseIntArray.put(R.id.btn_continue, 23);
        sparseIntArray.put(R.id.loader, 24);
    }

    public FragmentRegisterBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 25, sIncludes, sViewsWithIds));
    }

    private FragmentRegisterBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[22], (TextView) objArr[20], (TextInputEditText) objArr[1], (TextInputLayout) objArr[9], (Button) objArr[23], (ConstraintLayout) objArr[11], (Guideline) objArr[12], (ImageView) objArr[14], (ImageView) objArr[6], (ImageView) objArr[13], (ProgressBar) objArr[24], (TextInputEditText) objArr[5], (TextInputLayout) objArr[16], (TextInputEditText) objArr[4], (TextInputLayout) objArr[15], (SwitchMaterial) objArr[18], (EditText) objArr[3], (TextInputEditText) objArr[2], (TextInputLayout) objArr[10], (TextView) objArr[8], (TextView) objArr[21], (TextView) objArr[19], (TextView) objArr[17], (TextView) objArr[7]);
        this.accountInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentRegisterBindingImpl.1
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentRegisterBindingImpl.this.accountInput);
                RegisterViewModel registerViewModel = FragmentRegisterBindingImpl.this.mViewModel;
                if (registerViewModel != null) {
                    registerViewModel.setEmail(textString);
                }
            }
        };
        this.passwordConfirmInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentRegisterBindingImpl.2
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentRegisterBindingImpl.this.passwordConfirmInput);
                RegisterViewModel registerViewModel = FragmentRegisterBindingImpl.this.mViewModel;
                if (registerViewModel != null) {
                    registerViewModel.setPasswordConfirmation(textString);
                }
            }
        };
        this.passwordInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentRegisterBindingImpl.3
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentRegisterBindingImpl.this.passwordInput);
                RegisterViewModel registerViewModel = FragmentRegisterBindingImpl.this.mViewModel;
                if (registerViewModel != null) {
                    registerViewModel.setPassword(textString);
                }
            }
        };
        this.tagInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentRegisterBindingImpl.4
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentRegisterBindingImpl.this.tagInput);
                RegisterViewModel registerViewModel = FragmentRegisterBindingImpl.this.mViewModel;
                if (registerViewModel != null) {
                    registerViewModel.setTag(textString);
                }
            }
        };
        this.telInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentRegisterBindingImpl.5
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentRegisterBindingImpl.this.telInput);
                RegisterViewModel registerViewModel = FragmentRegisterBindingImpl.this.mViewModel;
                if (registerViewModel != null) {
                    registerViewModel.setPhone(textString);
                }
            }
        };
        this.mDirtyFlags = -1L;
        this.accountInput.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[0];
        this.mboundView0 = scrollView;
        scrollView.setTag(null);
        this.passwordConfirmInput.setTag(null);
        this.passwordInput.setTag(null);
        this.tagInput.setTag(null);
        this.telInput.setTag(null);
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
        setViewModel((RegisterViewModel) obj);
        return true;
    }

    @Override // com.easytrip.user.databinding.FragmentRegisterBinding
    public void setViewModel(RegisterViewModel registerViewModel) {
        this.mViewModel = registerViewModel;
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
        String str4;
        String str5;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        RegisterViewModel registerViewModel = this.mViewModel;
        long j2 = 3 & j;
        if (j2 == 0 || registerViewModel == null) {
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
        } else {
            str2 = registerViewModel.getTag();
            str3 = registerViewModel.getPasswordConfirmation();
            str4 = registerViewModel.getEmail();
            str5 = registerViewModel.getPhone();
            str = registerViewModel.getPassword();
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.accountInput, str4);
            TextViewBindingAdapter.setText(this.passwordConfirmInput, str3);
            TextViewBindingAdapter.setText(this.passwordInput, str);
            TextViewBindingAdapter.setText(this.tagInput, str2);
            TextViewBindingAdapter.setText(this.telInput, str5);
        }
        if ((j & 2) != 0) {
            TextViewBindingAdapter.setTextWatcher(this.accountInput, null, null, null, this.accountInputandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.passwordConfirmInput, null, null, null, this.passwordConfirmInputandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.passwordInput, null, null, null, this.passwordInputandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.tagInput, null, null, null, this.tagInputandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.telInput, null, null, null, this.telInputandroidTextAttrChanged);
        }
    }
}
