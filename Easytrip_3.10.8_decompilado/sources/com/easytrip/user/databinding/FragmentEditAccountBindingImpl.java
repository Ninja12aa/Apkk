package com.easytrip.user.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.easytrip.user.R;
import com.easytrip.user.cases.personalAccountUpdate.PersonalAccountUpdateViewModel;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public class FragmentEditAccountBindingImpl extends FragmentEditAccountBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private InverseBindingListener firstNameInputandroidTextAttrChanged;
    private InverseBindingListener lastNameInputandroidTextAttrChanged;
    private long mDirtyFlags;
    private final ScrollView mboundView0;
    private InverseBindingListener phoneInputandroidTextAttrChanged;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.first_name_input_layout, 4);
        sparseIntArray.put(R.id.last_name_input_layout, 5);
        sparseIntArray.put(R.id.phone_input_layout, 6);
        sparseIntArray.put(R.id.gender_input_layout, 7);
        sparseIntArray.put(R.id.gender_autocomplete_textview, 8);
        sparseIntArray.put(R.id.btn_date_picker, 9);
        sparseIntArray.put(R.id.txt_label_required_fields, 10);
        sparseIntArray.put(R.id.btn_continue, 11);
        sparseIntArray.put(R.id.loader, 12);
        sparseIntArray.put(R.id.btn_cancel_account, 13);
        sparseIntArray.put(R.id.btn_back, 14);
    }

    public FragmentEditAccountBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 15, sIncludes, sViewsWithIds));
    }

    private FragmentEditAccountBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[14], (Button) objArr[13], (Button) objArr[11], (MaterialButton) objArr[9], (TextInputEditText) objArr[1], (TextInputLayout) objArr[4], (AutoCompleteTextView) objArr[8], (TextInputLayout) objArr[7], (TextInputEditText) objArr[2], (TextInputLayout) objArr[5], (ProgressBar) objArr[12], (TextInputEditText) objArr[3], (TextInputLayout) objArr[6], (TextView) objArr[10]);
        this.firstNameInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentEditAccountBindingImpl.1
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentEditAccountBindingImpl.this.firstNameInput);
                PersonalAccountUpdateViewModel personalAccountUpdateViewModel = FragmentEditAccountBindingImpl.this.mViewModel;
                if (personalAccountUpdateViewModel != null) {
                    personalAccountUpdateViewModel.setFirstName(textString);
                }
            }
        };
        this.lastNameInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentEditAccountBindingImpl.2
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentEditAccountBindingImpl.this.lastNameInput);
                PersonalAccountUpdateViewModel personalAccountUpdateViewModel = FragmentEditAccountBindingImpl.this.mViewModel;
                if (personalAccountUpdateViewModel != null) {
                    personalAccountUpdateViewModel.setLastName(textString);
                }
            }
        };
        this.phoneInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentEditAccountBindingImpl.3
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentEditAccountBindingImpl.this.phoneInput);
                PersonalAccountUpdateViewModel personalAccountUpdateViewModel = FragmentEditAccountBindingImpl.this.mViewModel;
                if (personalAccountUpdateViewModel != null) {
                    personalAccountUpdateViewModel.setPhone(textString);
                }
            }
        };
        this.mDirtyFlags = -1L;
        this.firstNameInput.setTag(null);
        this.lastNameInput.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[0];
        this.mboundView0 = scrollView;
        scrollView.setTag(null);
        this.phoneInput.setTag(null);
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
        setViewModel((PersonalAccountUpdateViewModel) obj);
        return true;
    }

    @Override // com.easytrip.user.databinding.FragmentEditAccountBinding
    public void setViewModel(PersonalAccountUpdateViewModel personalAccountUpdateViewModel) {
        this.mViewModel = personalAccountUpdateViewModel;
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
        PersonalAccountUpdateViewModel personalAccountUpdateViewModel = this.mViewModel;
        long j2 = 3 & j;
        if (j2 == 0 || personalAccountUpdateViewModel == null) {
            str = null;
            str2 = null;
            str3 = null;
        } else {
            str2 = personalAccountUpdateViewModel.getLastName();
            str3 = personalAccountUpdateViewModel.getFirstName();
            str = personalAccountUpdateViewModel.getPhone();
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.firstNameInput, str3);
            TextViewBindingAdapter.setText(this.lastNameInput, str2);
            TextViewBindingAdapter.setText(this.phoneInput, str);
        }
        if ((j & 2) != 0) {
            TextViewBindingAdapter.setTextWatcher(this.firstNameInput, null, null, null, this.firstNameInputandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.lastNameInput, null, null, null, this.lastNameInputandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.phoneInput, null, null, null, this.phoneInputandroidTextAttrChanged);
        }
    }
}
