package com.easytrip.user.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.easytrip.user.R;
import com.easytrip.user.cases.oxxoRecharges.OxxoRechargeViewModel;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public class FragmentOxxoRechargeBindingImpl extends FragmentOxxoRechargeBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;
    private InverseBindingListener rechargeInputandroidTextAttrChanged;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.recharge_input_layout, 2);
        sparseIntArray.put(R.id.accept_terms_condition_label, 3);
        sparseIntArray.put(R.id.btn_continue, 4);
        sparseIntArray.put(R.id.loader, 5);
        sparseIntArray.put(R.id.btn_back, 6);
    }

    public FragmentOxxoRechargeBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 7, sIncludes, sViewsWithIds));
    }

    private FragmentOxxoRechargeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[3], (Button) objArr[6], (Button) objArr[4], (ProgressBar) objArr[5], (TextInputEditText) objArr[1], (TextInputLayout) objArr[2]);
        this.rechargeInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentOxxoRechargeBindingImpl.1
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentOxxoRechargeBindingImpl.this.rechargeInput);
                OxxoRechargeViewModel oxxoRechargeViewModel = FragmentOxxoRechargeBindingImpl.this.mViewModel;
                if (oxxoRechargeViewModel != null) {
                    oxxoRechargeViewModel.setAmount(textString);
                }
            }
        };
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.rechargeInput.setTag(null);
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
        setViewModel((OxxoRechargeViewModel) obj);
        return true;
    }

    @Override // com.easytrip.user.databinding.FragmentOxxoRechargeBinding
    public void setViewModel(OxxoRechargeViewModel oxxoRechargeViewModel) {
        this.mViewModel = oxxoRechargeViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(1);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        OxxoRechargeViewModel oxxoRechargeViewModel = this.mViewModel;
        long j2 = 3 & j;
        String amount = (j2 == 0 || oxxoRechargeViewModel == null) ? null : oxxoRechargeViewModel.getAmount();
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.rechargeInput, amount);
        }
        if ((j & 2) != 0) {
            TextViewBindingAdapter.setTextWatcher(this.rechargeInput, null, null, null, this.rechargeInputandroidTextAttrChanged);
        }
    }
}
