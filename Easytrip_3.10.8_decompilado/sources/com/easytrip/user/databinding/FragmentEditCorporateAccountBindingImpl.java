package com.easytrip.user.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.AutoCompleteTextView;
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
import com.easytrip.user.cases.corporateAccountUpdate.CorporateAccountViewModel;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public class FragmentEditCorporateAccountBindingImpl extends FragmentEditCorporateAccountBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private InverseBindingListener contactInputandroidTextAttrChanged;
    private InverseBindingListener designationInputandroidTextAttrChanged;
    private long mDirtyFlags;
    private final ScrollView mboundView0;
    private InverseBindingListener phoneInputandroidTextAttrChanged;
    private InverseBindingListener rfcInputandroidTextAttrChanged;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.designation_input_layout, 5);
        sparseIntArray.put(R.id.help_rfc, 6);
        sparseIntArray.put(R.id.rfc_input_layout, 7);
        sparseIntArray.put(R.id.contact_input_layout, 8);
        sparseIntArray.put(R.id.business_type_input_layout, 9);
        sparseIntArray.put(R.id.business_type_autocomplete_textview, 10);
        sparseIntArray.put(R.id.phone_input_layout, 11);
        sparseIntArray.put(R.id.txt_label_required_fields, 12);
        sparseIntArray.put(R.id.btn_continue, 13);
        sparseIntArray.put(R.id.btn_cancel_account, 14);
        sparseIntArray.put(R.id.loader, 15);
        sparseIntArray.put(R.id.btn_back, 16);
    }

    public FragmentEditCorporateAccountBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 17, sIncludes, sViewsWithIds));
    }

    private FragmentEditCorporateAccountBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[16], (Button) objArr[14], (Button) objArr[13], (AutoCompleteTextView) objArr[10], (TextInputLayout) objArr[9], (TextInputEditText) objArr[3], (TextInputLayout) objArr[8], (TextInputEditText) objArr[1], (TextInputLayout) objArr[5], (ImageView) objArr[6], (ProgressBar) objArr[15], (TextInputEditText) objArr[4], (TextInputLayout) objArr[11], (TextInputEditText) objArr[2], (TextInputLayout) objArr[7], (TextView) objArr[12]);
        this.contactInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentEditCorporateAccountBindingImpl.1
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentEditCorporateAccountBindingImpl.this.contactInput);
                CorporateAccountViewModel corporateAccountViewModel = FragmentEditCorporateAccountBindingImpl.this.mViewModel;
                if (corporateAccountViewModel != null) {
                    corporateAccountViewModel.setContact(textString);
                }
            }
        };
        this.designationInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentEditCorporateAccountBindingImpl.2
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentEditCorporateAccountBindingImpl.this.designationInput);
                CorporateAccountViewModel corporateAccountViewModel = FragmentEditCorporateAccountBindingImpl.this.mViewModel;
                if (corporateAccountViewModel != null) {
                    corporateAccountViewModel.setDesignation(textString);
                }
            }
        };
        this.phoneInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentEditCorporateAccountBindingImpl.3
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentEditCorporateAccountBindingImpl.this.phoneInput);
                CorporateAccountViewModel corporateAccountViewModel = FragmentEditCorporateAccountBindingImpl.this.mViewModel;
                if (corporateAccountViewModel != null) {
                    corporateAccountViewModel.setPhone(textString);
                }
            }
        };
        this.rfcInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentEditCorporateAccountBindingImpl.4
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentEditCorporateAccountBindingImpl.this.rfcInput);
                CorporateAccountViewModel corporateAccountViewModel = FragmentEditCorporateAccountBindingImpl.this.mViewModel;
                if (corporateAccountViewModel != null) {
                    corporateAccountViewModel.setRfc(textString);
                }
            }
        };
        this.mDirtyFlags = -1L;
        this.contactInput.setTag(null);
        this.designationInput.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[0];
        this.mboundView0 = scrollView;
        scrollView.setTag(null);
        this.phoneInput.setTag(null);
        this.rfcInput.setTag(null);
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
        setViewModel((CorporateAccountViewModel) obj);
        return true;
    }

    @Override // com.easytrip.user.databinding.FragmentEditCorporateAccountBinding
    public void setViewModel(CorporateAccountViewModel corporateAccountViewModel) {
        this.mViewModel = corporateAccountViewModel;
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
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        CorporateAccountViewModel corporateAccountViewModel = this.mViewModel;
        long j2 = 3 & j;
        if (j2 == 0 || corporateAccountViewModel == null) {
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
        } else {
            str2 = corporateAccountViewModel.getContact();
            str3 = corporateAccountViewModel.getRfc();
            str4 = corporateAccountViewModel.getPhone();
            str = corporateAccountViewModel.getDesignation();
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.contactInput, str2);
            TextViewBindingAdapter.setText(this.designationInput, str);
            TextViewBindingAdapter.setText(this.phoneInput, str4);
            TextViewBindingAdapter.setText(this.rfcInput, str3);
        }
        if ((j & 2) != 0) {
            TextViewBindingAdapter.setTextWatcher(this.contactInput, null, null, null, this.contactInputandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.designationInput, null, null, null, this.designationInputandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.phoneInput, null, null, null, this.phoneInputandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.rfcInput, null, null, null, this.rfcInputandroidTextAttrChanged);
        }
    }
}
