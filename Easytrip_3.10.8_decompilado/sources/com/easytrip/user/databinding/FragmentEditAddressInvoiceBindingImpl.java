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
import com.easytrip.user.cases.addressesInvoices.update.UpdateAddressInvoiceViewModel;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public class FragmentEditAddressInvoiceBindingImpl extends FragmentEditAddressInvoiceBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private InverseBindingListener addressInputandroidTextAttrChanged;
    private InverseBindingListener businessNameInputandroidTextAttrChanged;
    private InverseBindingListener cityInputandroidTextAttrChanged;
    private long mDirtyFlags;
    private final ScrollView mboundView0;
    private InverseBindingListener referenceInputandroidTextAttrChanged;
    private InverseBindingListener rfcInputandroidTextAttrChanged;
    private InverseBindingListener suburbInputandroidTextAttrChanged;
    private InverseBindingListener zipCodeInputandroidTextAttrChanged;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.business_name_input_layout, 8);
        sparseIntArray.put(R.id.rfc_input_layout, 9);
        sparseIntArray.put(R.id.help_rfc, 10);
        sparseIntArray.put(R.id.fiscal_regimes_input_layout, 11);
        sparseIntArray.put(R.id.fiscal_regimes_autocomplete_textview, 12);
        sparseIntArray.put(R.id.cfdi_input_layout, 13);
        sparseIntArray.put(R.id.cfdis_autocomplete_textview, 14);
        sparseIntArray.put(R.id.address_input_layout, 15);
        sparseIntArray.put(R.id.reference_input_layout, 16);
        sparseIntArray.put(R.id.zip_code_input_layout, 17);
        sparseIntArray.put(R.id.states_input_layout, 18);
        sparseIntArray.put(R.id.states_autocomplete_textview, 19);
        sparseIntArray.put(R.id.city_input_layout, 20);
        sparseIntArray.put(R.id.suburb_input_layout, 21);
        sparseIntArray.put(R.id.txt_label_required_fields, 22);
        sparseIntArray.put(R.id.btn_continue, 23);
        sparseIntArray.put(R.id.loader, 24);
        sparseIntArray.put(R.id.btn_back, 25);
    }

    public FragmentEditAddressInvoiceBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 26, sIncludes, sViewsWithIds));
    }

    private FragmentEditAddressInvoiceBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextInputEditText) objArr[3], (TextInputLayout) objArr[15], (Button) objArr[25], (Button) objArr[23], (TextInputEditText) objArr[1], (TextInputLayout) objArr[8], (TextInputLayout) objArr[13], (AutoCompleteTextView) objArr[14], (TextInputEditText) objArr[6], (TextInputLayout) objArr[20], (AutoCompleteTextView) objArr[12], (TextInputLayout) objArr[11], (ImageView) objArr[10], (ProgressBar) objArr[24], (TextInputEditText) objArr[4], (TextInputLayout) objArr[16], (TextInputEditText) objArr[2], (TextInputLayout) objArr[9], (AutoCompleteTextView) objArr[19], (TextInputLayout) objArr[18], (TextInputEditText) objArr[7], (TextInputLayout) objArr[21], (TextView) objArr[22], (TextInputEditText) objArr[5], (TextInputLayout) objArr[17]);
        this.addressInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentEditAddressInvoiceBindingImpl.1
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentEditAddressInvoiceBindingImpl.this.addressInput);
                UpdateAddressInvoiceViewModel updateAddressInvoiceViewModel = FragmentEditAddressInvoiceBindingImpl.this.mViewModel;
                if (updateAddressInvoiceViewModel != null) {
                    updateAddressInvoiceViewModel.setAddress(textString);
                }
            }
        };
        this.businessNameInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentEditAddressInvoiceBindingImpl.2
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentEditAddressInvoiceBindingImpl.this.businessNameInput);
                UpdateAddressInvoiceViewModel updateAddressInvoiceViewModel = FragmentEditAddressInvoiceBindingImpl.this.mViewModel;
                if (updateAddressInvoiceViewModel != null) {
                    updateAddressInvoiceViewModel.setBusinessName(textString);
                }
            }
        };
        this.cityInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentEditAddressInvoiceBindingImpl.3
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentEditAddressInvoiceBindingImpl.this.cityInput);
                UpdateAddressInvoiceViewModel updateAddressInvoiceViewModel = FragmentEditAddressInvoiceBindingImpl.this.mViewModel;
                if (updateAddressInvoiceViewModel != null) {
                    updateAddressInvoiceViewModel.setCity(textString);
                }
            }
        };
        this.referenceInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentEditAddressInvoiceBindingImpl.4
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentEditAddressInvoiceBindingImpl.this.referenceInput);
                UpdateAddressInvoiceViewModel updateAddressInvoiceViewModel = FragmentEditAddressInvoiceBindingImpl.this.mViewModel;
                if (updateAddressInvoiceViewModel != null) {
                    updateAddressInvoiceViewModel.setReferences(textString);
                }
            }
        };
        this.rfcInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentEditAddressInvoiceBindingImpl.5
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentEditAddressInvoiceBindingImpl.this.rfcInput);
                UpdateAddressInvoiceViewModel updateAddressInvoiceViewModel = FragmentEditAddressInvoiceBindingImpl.this.mViewModel;
                if (updateAddressInvoiceViewModel != null) {
                    updateAddressInvoiceViewModel.setNewRfc(textString);
                }
            }
        };
        this.suburbInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentEditAddressInvoiceBindingImpl.6
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentEditAddressInvoiceBindingImpl.this.suburbInput);
                UpdateAddressInvoiceViewModel updateAddressInvoiceViewModel = FragmentEditAddressInvoiceBindingImpl.this.mViewModel;
                if (updateAddressInvoiceViewModel != null) {
                    updateAddressInvoiceViewModel.setSuburb(textString);
                }
            }
        };
        this.zipCodeInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentEditAddressInvoiceBindingImpl.7
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentEditAddressInvoiceBindingImpl.this.zipCodeInput);
                UpdateAddressInvoiceViewModel updateAddressInvoiceViewModel = FragmentEditAddressInvoiceBindingImpl.this.mViewModel;
                if (updateAddressInvoiceViewModel != null) {
                    updateAddressInvoiceViewModel.setPostcode(textString);
                }
            }
        };
        this.mDirtyFlags = -1L;
        this.addressInput.setTag(null);
        this.businessNameInput.setTag(null);
        this.cityInput.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[0];
        this.mboundView0 = scrollView;
        scrollView.setTag(null);
        this.referenceInput.setTag(null);
        this.rfcInput.setTag(null);
        this.suburbInput.setTag(null);
        this.zipCodeInput.setTag(null);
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
        setViewModel((UpdateAddressInvoiceViewModel) obj);
        return true;
    }

    @Override // com.easytrip.user.databinding.FragmentEditAddressInvoiceBinding
    public void setViewModel(UpdateAddressInvoiceViewModel updateAddressInvoiceViewModel) {
        this.mViewModel = updateAddressInvoiceViewModel;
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
        String str6;
        String str7;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        UpdateAddressInvoiceViewModel updateAddressInvoiceViewModel = this.mViewModel;
        long j2 = 3 & j;
        if (j2 == 0 || updateAddressInvoiceViewModel == null) {
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            str6 = null;
            str7 = null;
        } else {
            str2 = updateAddressInvoiceViewModel.getBusinessName();
            str3 = updateAddressInvoiceViewModel.getPostcode();
            str4 = updateAddressInvoiceViewModel.getNewRfc();
            str5 = updateAddressInvoiceViewModel.getCity();
            str6 = updateAddressInvoiceViewModel.getReferences();
            str7 = updateAddressInvoiceViewModel.getAddress();
            str = updateAddressInvoiceViewModel.getSuburb();
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.addressInput, str7);
            TextViewBindingAdapter.setText(this.businessNameInput, str2);
            TextViewBindingAdapter.setText(this.cityInput, str5);
            TextViewBindingAdapter.setText(this.referenceInput, str6);
            TextViewBindingAdapter.setText(this.rfcInput, str4);
            TextViewBindingAdapter.setText(this.suburbInput, str);
            TextViewBindingAdapter.setText(this.zipCodeInput, str3);
        }
        if ((j & 2) != 0) {
            TextViewBindingAdapter.setTextWatcher(this.addressInput, null, null, null, this.addressInputandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.businessNameInput, null, null, null, this.businessNameInputandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.cityInput, null, null, null, this.cityInputandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.referenceInput, null, null, null, this.referenceInputandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.rfcInput, null, null, null, this.rfcInputandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.suburbInput, null, null, null, this.suburbInputandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.zipCodeInput, null, null, null, this.zipCodeInputandroidTextAttrChanged);
        }
    }
}
