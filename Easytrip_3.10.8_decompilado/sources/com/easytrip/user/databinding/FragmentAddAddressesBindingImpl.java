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
import com.easytrip.user.cases.addresses.create.CreateAddressViewModel;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public class FragmentAddAddressesBindingImpl extends FragmentAddAddressesBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private InverseBindingListener addressInputandroidTextAttrChanged;
    private InverseBindingListener aliasInputandroidTextAttrChanged;
    private InverseBindingListener cityInputandroidTextAttrChanged;
    private long mDirtyFlags;
    private final ScrollView mboundView0;
    private InverseBindingListener referenceInputandroidTextAttrChanged;
    private InverseBindingListener suburbInputandroidTextAttrChanged;
    private InverseBindingListener zipCodeInputandroidTextAttrChanged;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.alias_input_layout, 7);
        sparseIntArray.put(R.id.help_alias, 8);
        sparseIntArray.put(R.id.address_input_layout, 9);
        sparseIntArray.put(R.id.reference_input_layout, 10);
        sparseIntArray.put(R.id.zip_code_input_layout, 11);
        sparseIntArray.put(R.id.states_input_layout, 12);
        sparseIntArray.put(R.id.states_autocomplete_textview, 13);
        sparseIntArray.put(R.id.city_input_layout, 14);
        sparseIntArray.put(R.id.suburb_input_layout, 15);
        sparseIntArray.put(R.id.txt_label_required_fields, 16);
        sparseIntArray.put(R.id.btn_continue, 17);
        sparseIntArray.put(R.id.loader, 18);
        sparseIntArray.put(R.id.btn_back, 19);
    }

    public FragmentAddAddressesBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 20, sIncludes, sViewsWithIds));
    }

    private FragmentAddAddressesBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextInputEditText) objArr[2], (TextInputLayout) objArr[9], (TextInputEditText) objArr[1], (TextInputLayout) objArr[7], (Button) objArr[19], (Button) objArr[17], (TextInputEditText) objArr[5], (TextInputLayout) objArr[14], (ImageView) objArr[8], (ProgressBar) objArr[18], (TextInputEditText) objArr[3], (TextInputLayout) objArr[10], (AutoCompleteTextView) objArr[13], (TextInputLayout) objArr[12], (TextInputEditText) objArr[6], (TextInputLayout) objArr[15], (TextView) objArr[16], (TextInputEditText) objArr[4], (TextInputLayout) objArr[11]);
        this.addressInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentAddAddressesBindingImpl.1
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentAddAddressesBindingImpl.this.addressInput);
                CreateAddressViewModel createAddressViewModel = FragmentAddAddressesBindingImpl.this.mViewModel;
                if (createAddressViewModel != null) {
                    createAddressViewModel.setAddress(textString);
                }
            }
        };
        this.aliasInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentAddAddressesBindingImpl.2
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentAddAddressesBindingImpl.this.aliasInput);
                CreateAddressViewModel createAddressViewModel = FragmentAddAddressesBindingImpl.this.mViewModel;
                if (createAddressViewModel != null) {
                    createAddressViewModel.setAlias(textString);
                }
            }
        };
        this.cityInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentAddAddressesBindingImpl.3
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentAddAddressesBindingImpl.this.cityInput);
                CreateAddressViewModel createAddressViewModel = FragmentAddAddressesBindingImpl.this.mViewModel;
                if (createAddressViewModel != null) {
                    createAddressViewModel.setCity(textString);
                }
            }
        };
        this.referenceInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentAddAddressesBindingImpl.4
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentAddAddressesBindingImpl.this.referenceInput);
                CreateAddressViewModel createAddressViewModel = FragmentAddAddressesBindingImpl.this.mViewModel;
                if (createAddressViewModel != null) {
                    createAddressViewModel.setReferences(textString);
                }
            }
        };
        this.suburbInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentAddAddressesBindingImpl.5
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentAddAddressesBindingImpl.this.suburbInput);
                CreateAddressViewModel createAddressViewModel = FragmentAddAddressesBindingImpl.this.mViewModel;
                if (createAddressViewModel != null) {
                    createAddressViewModel.setSuburb(textString);
                }
            }
        };
        this.zipCodeInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentAddAddressesBindingImpl.6
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentAddAddressesBindingImpl.this.zipCodeInput);
                CreateAddressViewModel createAddressViewModel = FragmentAddAddressesBindingImpl.this.mViewModel;
                if (createAddressViewModel != null) {
                    createAddressViewModel.setPostcode(textString);
                }
            }
        };
        this.mDirtyFlags = -1L;
        this.addressInput.setTag(null);
        this.aliasInput.setTag(null);
        this.cityInput.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[0];
        this.mboundView0 = scrollView;
        scrollView.setTag(null);
        this.referenceInput.setTag(null);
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
        setViewModel((CreateAddressViewModel) obj);
        return true;
    }

    @Override // com.easytrip.user.databinding.FragmentAddAddressesBinding
    public void setViewModel(CreateAddressViewModel createAddressViewModel) {
        this.mViewModel = createAddressViewModel;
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
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        CreateAddressViewModel createAddressViewModel = this.mViewModel;
        long j2 = 3 & j;
        if (j2 == 0 || createAddressViewModel == null) {
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            str6 = null;
        } else {
            str2 = createAddressViewModel.getPostcode();
            str3 = createAddressViewModel.getAlias();
            str4 = createAddressViewModel.getCity();
            str5 = createAddressViewModel.getReferences();
            str6 = createAddressViewModel.getAddress();
            str = createAddressViewModel.getSuburb();
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.addressInput, str6);
            TextViewBindingAdapter.setText(this.aliasInput, str3);
            TextViewBindingAdapter.setText(this.cityInput, str4);
            TextViewBindingAdapter.setText(this.referenceInput, str5);
            TextViewBindingAdapter.setText(this.suburbInput, str);
            TextViewBindingAdapter.setText(this.zipCodeInput, str2);
        }
        if ((j & 2) != 0) {
            TextViewBindingAdapter.setTextWatcher(this.addressInput, null, null, null, this.addressInputandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.aliasInput, null, null, null, this.aliasInputandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.cityInput, null, null, null, this.cityInputandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.referenceInput, null, null, null, this.referenceInputandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.suburbInput, null, null, null, this.suburbInputandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.zipCodeInput, null, null, null, this.zipCodeInputandroidTextAttrChanged);
        }
    }
}
