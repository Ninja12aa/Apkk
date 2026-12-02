package com.easytrip.user.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.easytrip.user.R;
import com.easytrip.user.cases.newCard.NewCardViewModel;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public class FragmentAddNewCardBindingImpl extends FragmentAddNewCardBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private InverseBindingListener addressInputandroidTextAttrChanged;
    private InverseBindingListener cityInputandroidTextAttrChanged;
    private InverseBindingListener cvcCodeInputandroidTextAttrChanged;
    private InverseBindingListener etMonthValueandroidTextAttrChanged;
    private InverseBindingListener etYearValueandroidTextAttrChanged;
    private long mDirtyFlags;
    private final ScrollView mboundView0;
    private InverseBindingListener nameInputandroidTextAttrChanged;
    private InverseBindingListener numberInputandroidTextAttrChanged;
    private InverseBindingListener stateInputandroidTextAttrChanged;
    private InverseBindingListener zipCodeInputandroidTextAttrChanged;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.name_input_layout, 10);
        sparseIntArray.put(R.id.number_input_layout, 11);
        sparseIntArray.put(R.id.clContainerMonthYear, 12);
        sparseIntArray.put(R.id.tvDivisorTA, 13);
        sparseIntArray.put(R.id.help_year_month, 14);
        sparseIntArray.put(R.id.help_cvc, 15);
        sparseIntArray.put(R.id.cvc_code_input_layout, 16);
        sparseIntArray.put(R.id.address_input_layout, 17);
        sparseIntArray.put(R.id.city_input_layout, 18);
        sparseIntArray.put(R.id.state_input_layout, 19);
        sparseIntArray.put(R.id.zip_code_input_layout, 20);
        sparseIntArray.put(R.id.countries_input_layout, 21);
        sparseIntArray.put(R.id.countries_autocomplete_textview, 22);
        sparseIntArray.put(R.id.switch_easytrip, 23);
        sparseIntArray.put(R.id.accept_terms_condition_label, 24);
        sparseIntArray.put(R.id.btn_continue, 25);
        sparseIntArray.put(R.id.loader, 26);
    }

    public FragmentAddNewCardBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 27, sIncludes, sViewsWithIds));
    }

    private FragmentAddNewCardBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[24], (TextInputEditText) objArr[6], (TextInputLayout) objArr[17], (Button) objArr[25], (TextInputEditText) objArr[7], (TextInputLayout) objArr[18], (ConstraintLayout) objArr[12], (AutoCompleteTextView) objArr[22], (TextInputLayout) objArr[21], (TextInputEditText) objArr[5], (TextInputLayout) objArr[16], (EditText) objArr[3], (EditText) objArr[4], (ImageView) objArr[15], (ImageView) objArr[14], (ProgressBar) objArr[26], (TextInputEditText) objArr[1], (TextInputLayout) objArr[10], (TextInputEditText) objArr[2], (TextInputLayout) objArr[11], (TextInputEditText) objArr[8], (TextInputLayout) objArr[19], (SwitchMaterial) objArr[23], (TextView) objArr[13], (TextInputEditText) objArr[9], (TextInputLayout) objArr[20]);
        this.addressInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentAddNewCardBindingImpl.1
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentAddNewCardBindingImpl.this.addressInput);
                NewCardViewModel newCardViewModel = FragmentAddNewCardBindingImpl.this.mViewModel;
                if (newCardViewModel != null) {
                    newCardViewModel.setAddress(textString);
                }
            }
        };
        this.cityInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentAddNewCardBindingImpl.2
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentAddNewCardBindingImpl.this.cityInput);
                NewCardViewModel newCardViewModel = FragmentAddNewCardBindingImpl.this.mViewModel;
                if (newCardViewModel != null) {
                    newCardViewModel.setCity(textString);
                }
            }
        };
        this.cvcCodeInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentAddNewCardBindingImpl.3
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentAddNewCardBindingImpl.this.cvcCodeInput);
                NewCardViewModel newCardViewModel = FragmentAddNewCardBindingImpl.this.mViewModel;
                if (newCardViewModel != null) {
                    newCardViewModel.setCvc(textString);
                }
            }
        };
        this.etMonthValueandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentAddNewCardBindingImpl.4
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentAddNewCardBindingImpl.this.etMonthValue);
                NewCardViewModel newCardViewModel = FragmentAddNewCardBindingImpl.this.mViewModel;
                if (newCardViewModel != null) {
                    newCardViewModel.setExpMonth(textString);
                }
            }
        };
        this.etYearValueandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentAddNewCardBindingImpl.5
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentAddNewCardBindingImpl.this.etYearValue);
                NewCardViewModel newCardViewModel = FragmentAddNewCardBindingImpl.this.mViewModel;
                if (newCardViewModel != null) {
                    newCardViewModel.setExpYear(textString);
                }
            }
        };
        this.nameInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentAddNewCardBindingImpl.6
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentAddNewCardBindingImpl.this.nameInput);
                NewCardViewModel newCardViewModel = FragmentAddNewCardBindingImpl.this.mViewModel;
                if (newCardViewModel != null) {
                    newCardViewModel.setName(textString);
                }
            }
        };
        this.numberInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentAddNewCardBindingImpl.7
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentAddNewCardBindingImpl.this.numberInput);
                NewCardViewModel newCardViewModel = FragmentAddNewCardBindingImpl.this.mViewModel;
                if (newCardViewModel != null) {
                    newCardViewModel.setNumber(textString);
                }
            }
        };
        this.stateInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentAddNewCardBindingImpl.8
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentAddNewCardBindingImpl.this.stateInput);
                NewCardViewModel newCardViewModel = FragmentAddNewCardBindingImpl.this.mViewModel;
                if (newCardViewModel != null) {
                    newCardViewModel.setState(textString);
                }
            }
        };
        this.zipCodeInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentAddNewCardBindingImpl.9
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentAddNewCardBindingImpl.this.zipCodeInput);
                NewCardViewModel newCardViewModel = FragmentAddNewCardBindingImpl.this.mViewModel;
                if (newCardViewModel != null) {
                    newCardViewModel.setZipCode(textString);
                }
            }
        };
        this.mDirtyFlags = -1L;
        this.addressInput.setTag(null);
        this.cityInput.setTag(null);
        this.cvcCodeInput.setTag(null);
        this.etMonthValue.setTag(null);
        this.etYearValue.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[0];
        this.mboundView0 = scrollView;
        scrollView.setTag(null);
        this.nameInput.setTag(null);
        this.numberInput.setTag(null);
        this.stateInput.setTag(null);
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
        setViewModel((NewCardViewModel) obj);
        return true;
    }

    @Override // com.easytrip.user.databinding.FragmentAddNewCardBinding
    public void setViewModel(NewCardViewModel newCardViewModel) {
        this.mViewModel = newCardViewModel;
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
        String str8;
        String str9;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        NewCardViewModel newCardViewModel = this.mViewModel;
        long j2 = 3 & j;
        if (j2 == 0 || newCardViewModel == null) {
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            str6 = null;
            str7 = null;
            str8 = null;
            str9 = null;
        } else {
            str2 = newCardViewModel.getState();
            str3 = newCardViewModel.getAddress();
            str4 = newCardViewModel.getNumber();
            str5 = newCardViewModel.getZipCode();
            str6 = newCardViewModel.getExpMonth();
            str7 = newCardViewModel.getCity();
            str8 = newCardViewModel.getName();
            str9 = newCardViewModel.getExpYear();
            str = newCardViewModel.getCvc();
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.addressInput, str3);
            TextViewBindingAdapter.setText(this.cityInput, str7);
            TextViewBindingAdapter.setText(this.cvcCodeInput, str);
            TextViewBindingAdapter.setText(this.etMonthValue, str6);
            TextViewBindingAdapter.setText(this.etYearValue, str9);
            TextViewBindingAdapter.setText(this.nameInput, str8);
            TextViewBindingAdapter.setText(this.numberInput, str4);
            TextViewBindingAdapter.setText(this.stateInput, str2);
            TextViewBindingAdapter.setText(this.zipCodeInput, str5);
        }
        if ((j & 2) != 0) {
            TextViewBindingAdapter.setTextWatcher(this.addressInput, null, null, null, this.addressInputandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.cityInput, null, null, null, this.cityInputandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.cvcCodeInput, null, null, null, this.cvcCodeInputandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.etMonthValue, null, null, null, this.etMonthValueandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.etYearValue, null, null, null, this.etYearValueandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.nameInput, null, null, null, this.nameInputandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.numberInput, null, null, null, this.numberInputandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.stateInput, null, null, null, this.stateInputandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.zipCodeInput, null, null, null, this.zipCodeInputandroidTextAttrChanged);
        }
    }
}
