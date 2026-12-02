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
import com.easytrip.user.cases.automaticRecharge.AutomaticRechargeViewModel;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public class FragmentAutomaticRechargeConfigBindingImpl extends FragmentAutomaticRechargeConfigBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private InverseBindingListener amountInputandroidTextAttrChanged;
    private long mDirtyFlags;
    private final ScrollView mboundView0;
    private InverseBindingListener minRechargeInputandroidTextAttrChanged;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.recharge_period_input_layout, 3);
        sparseIntArray.put(R.id.recharge_period_autocomplete_textview, 4);
        sparseIntArray.put(R.id.recharge_weekly_period_input_layout, 5);
        sparseIntArray.put(R.id.recharge_weekly_period_autocomplete_textview, 6);
        sparseIntArray.put(R.id.min_recharge_input_layout, 7);
        sparseIntArray.put(R.id.amount_input_layout, 8);
        sparseIntArray.put(R.id.txt_label_required_fields, 9);
        sparseIntArray.put(R.id.btn_continue, 10);
        sparseIntArray.put(R.id.loader, 11);
        sparseIntArray.put(R.id.btn_back, 12);
    }

    public FragmentAutomaticRechargeConfigBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 13, sIncludes, sViewsWithIds));
    }

    private FragmentAutomaticRechargeConfigBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextInputEditText) objArr[2], (TextInputLayout) objArr[8], (Button) objArr[12], (Button) objArr[10], (ProgressBar) objArr[11], (TextInputEditText) objArr[1], (TextInputLayout) objArr[7], (AutoCompleteTextView) objArr[4], (TextInputLayout) objArr[3], (AutoCompleteTextView) objArr[6], (TextInputLayout) objArr[5], (TextView) objArr[9]);
        this.amountInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentAutomaticRechargeConfigBindingImpl.1
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentAutomaticRechargeConfigBindingImpl.this.amountInput);
                AutomaticRechargeViewModel automaticRechargeViewModel = FragmentAutomaticRechargeConfigBindingImpl.this.mViewModel;
                if (automaticRechargeViewModel != null) {
                    automaticRechargeViewModel.setAmount(textString);
                }
            }
        };
        this.minRechargeInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentAutomaticRechargeConfigBindingImpl.2
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentAutomaticRechargeConfigBindingImpl.this.minRechargeInput);
                AutomaticRechargeViewModel automaticRechargeViewModel = FragmentAutomaticRechargeConfigBindingImpl.this.mViewModel;
                if (automaticRechargeViewModel != null) {
                    automaticRechargeViewModel.setMinBalance(textString);
                }
            }
        };
        this.mDirtyFlags = -1L;
        this.amountInput.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[0];
        this.mboundView0 = scrollView;
        scrollView.setTag(null);
        this.minRechargeInput.setTag(null);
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
        setViewModel((AutomaticRechargeViewModel) obj);
        return true;
    }

    @Override // com.easytrip.user.databinding.FragmentAutomaticRechargeConfigBinding
    public void setViewModel(AutomaticRechargeViewModel automaticRechargeViewModel) {
        this.mViewModel = automaticRechargeViewModel;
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
        AutomaticRechargeViewModel automaticRechargeViewModel = this.mViewModel;
        long j2 = 3 & j;
        if (j2 == 0 || automaticRechargeViewModel == null) {
            str = null;
            str2 = null;
        } else {
            str2 = automaticRechargeViewModel.getMinBalance();
            str = automaticRechargeViewModel.getAmount();
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.amountInput, str);
            TextViewBindingAdapter.setText(this.minRechargeInput, str2);
        }
        if ((j & 2) != 0) {
            TextViewBindingAdapter.setTextWatcher(this.amountInput, null, null, null, this.amountInputandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.minRechargeInput, null, null, null, this.minRechargeInputandroidTextAttrChanged);
        }
    }
}
