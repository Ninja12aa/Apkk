package com.easytrip.user.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.easytrip.user.R;
import com.easytrip.user.cases.registerfacebook.RegisterFacebookViewModel;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public class FragmentRegisterSocialBindingImpl extends FragmentRegisterSocialBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private InverseBindingListener accountInputandroidTextAttrChanged;
    private long mDirtyFlags;
    private final NestedScrollView mboundView0;
    private InverseBindingListener tagInputandroidTextAttrChanged;
    private InverseBindingListener telInputandroidTextAttrChanged;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.img_header, 4);
        sparseIntArray.put(R.id.txt_title, 5);
        sparseIntArray.put(R.id.txt_desc, 6);
        sparseIntArray.put(R.id.account_input_layout, 7);
        sparseIntArray.put(R.id.tel_input_layout, 8);
        sparseIntArray.put(R.id.clContainerTag, 9);
        sparseIntArray.put(R.id.glOneTagRegister, 10);
        sparseIntArray.put(R.id.ivCaptureBarCode, 11);
        sparseIntArray.put(R.id.help_tag, 12);
        sparseIntArray.put(R.id.txt_label_required_fields, 13);
        sparseIntArray.put(R.id.switch_terms_conditions, 14);
        sparseIntArray.put(R.id.txt_label_first_aux, 15);
        sparseIntArray.put(R.id.accept_terms_condition_label, 16);
        sparseIntArray.put(R.id.txt_label_aux, 17);
        sparseIntArray.put(R.id.accept_privacy_label, 18);
        sparseIntArray.put(R.id.btn_continue, 19);
        sparseIntArray.put(R.id.loader, 20);
    }

    public FragmentRegisterSocialBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 21, sIncludes, sViewsWithIds));
    }

    private FragmentRegisterSocialBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[18], (TextView) objArr[16], (TextInputEditText) objArr[1], (TextInputLayout) objArr[7], (Button) objArr[19], (ConstraintLayout) objArr[9], (Guideline) objArr[10], (ImageView) objArr[12], (ImageView) objArr[4], (ImageView) objArr[11], (ProgressBar) objArr[20], (SwitchMaterial) objArr[14], (EditText) objArr[3], (TextInputEditText) objArr[2], (TextInputLayout) objArr[8], (TextView) objArr[6], (TextView) objArr[17], (TextView) objArr[15], (TextView) objArr[13], (TextView) objArr[5]);
        this.accountInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentRegisterSocialBindingImpl.1
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentRegisterSocialBindingImpl.this.accountInput);
                RegisterFacebookViewModel registerFacebookViewModel = FragmentRegisterSocialBindingImpl.this.mViewModel;
                if (registerFacebookViewModel != null) {
                    registerFacebookViewModel.setEmail(textString);
                }
            }
        };
        this.tagInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentRegisterSocialBindingImpl.2
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentRegisterSocialBindingImpl.this.tagInput);
                RegisterFacebookViewModel registerFacebookViewModel = FragmentRegisterSocialBindingImpl.this.mViewModel;
                if (registerFacebookViewModel != null) {
                    registerFacebookViewModel.setTag(textString);
                }
            }
        };
        this.telInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentRegisterSocialBindingImpl.3
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentRegisterSocialBindingImpl.this.telInput);
                RegisterFacebookViewModel registerFacebookViewModel = FragmentRegisterSocialBindingImpl.this.mViewModel;
                if (registerFacebookViewModel != null) {
                    registerFacebookViewModel.setPhone(textString);
                }
            }
        };
        this.mDirtyFlags = -1L;
        this.accountInput.setTag(null);
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.mboundView0 = nestedScrollView;
        nestedScrollView.setTag(null);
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
        setViewModel((RegisterFacebookViewModel) obj);
        return true;
    }

    @Override // com.easytrip.user.databinding.FragmentRegisterSocialBinding
    public void setViewModel(RegisterFacebookViewModel registerFacebookViewModel) {
        this.mViewModel = registerFacebookViewModel;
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
        RegisterFacebookViewModel registerFacebookViewModel = this.mViewModel;
        long j2 = 3 & j;
        if (j2 == 0 || registerFacebookViewModel == null) {
            str = null;
            str2 = null;
            str3 = null;
        } else {
            str2 = registerFacebookViewModel.getTag();
            str3 = registerFacebookViewModel.getEmail();
            str = registerFacebookViewModel.getPhone();
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.accountInput, str3);
            TextViewBindingAdapter.setText(this.tagInput, str2);
            TextViewBindingAdapter.setText(this.telInput, str);
        }
        if ((j & 2) != 0) {
            TextViewBindingAdapter.setTextWatcher(this.accountInput, null, null, null, this.accountInputandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.tagInput, null, null, null, this.tagInputandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.telInput, null, null, null, this.telInputandroidTextAttrChanged);
        }
    }
}
