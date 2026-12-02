package com.easytrip.user.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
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
import com.easytrip.user.cases.paypalRecharges.PaypalRechargeViewModel;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public class FragmentPaypalBindingImpl extends FragmentPaypalBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final NestedScrollView mboundView0;
    private InverseBindingListener rechargeInputandroidTextAttrChanged;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.tv_label_select_amount, 2);
        sparseIntArray.put(R.id.clContainerMontoOptionsOne, 3);
        sparseIntArray.put(R.id.glTwoMont, 4);
        sparseIntArray.put(R.id.glThreeMont, 5);
        sparseIntArray.put(R.id.btn_200, 6);
        sparseIntArray.put(R.id.btn_400, 7);
        sparseIntArray.put(R.id.btn_600, 8);
        sparseIntArray.put(R.id.clContainerMontoOptionsTwo, 9);
        sparseIntArray.put(R.id.glThreeSecond, 10);
        sparseIntArray.put(R.id.btn_800, 11);
        sparseIntArray.put(R.id.btn_1000, 12);
        sparseIntArray.put(R.id.recharge_input_layout, 13);
        sparseIntArray.put(R.id.switch_easytrip, 14);
        sparseIntArray.put(R.id.accept_terms_condition_label, 15);
        sparseIntArray.put(R.id.view, 16);
        sparseIntArray.put(R.id.label_important_recharge, 17);
        sparseIntArray.put(R.id.btn_continue, 18);
        sparseIntArray.put(R.id.loader, 19);
        sparseIntArray.put(R.id.btn_back, 20);
        sparseIntArray.put(R.id.label_desvincular_paypal, 21);
    }

    public FragmentPaypalBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 22, sIncludes, sViewsWithIds));
    }

    private FragmentPaypalBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[15], (Button) objArr[12], (Button) objArr[6], (Button) objArr[7], (Button) objArr[8], (Button) objArr[11], (Button) objArr[20], (Button) objArr[18], (ConstraintLayout) objArr[3], (ConstraintLayout) objArr[9], (Guideline) objArr[5], (Guideline) objArr[10], (Guideline) objArr[4], (TextView) objArr[21], (TextView) objArr[17], (ProgressBar) objArr[19], (TextInputEditText) objArr[1], (TextInputLayout) objArr[13], (SwitchMaterial) objArr[14], (TextView) objArr[2], (View) objArr[16]);
        this.rechargeInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentPaypalBindingImpl.1
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentPaypalBindingImpl.this.rechargeInput);
                PaypalRechargeViewModel paypalRechargeViewModel = FragmentPaypalBindingImpl.this.mViewModel;
                if (paypalRechargeViewModel != null) {
                    paypalRechargeViewModel.setAmount(textString);
                }
            }
        };
        this.mDirtyFlags = -1L;
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.mboundView0 = nestedScrollView;
        nestedScrollView.setTag(null);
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
        setViewModel((PaypalRechargeViewModel) obj);
        return true;
    }

    @Override // com.easytrip.user.databinding.FragmentPaypalBinding
    public void setViewModel(PaypalRechargeViewModel paypalRechargeViewModel) {
        this.mViewModel = paypalRechargeViewModel;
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
        PaypalRechargeViewModel paypalRechargeViewModel = this.mViewModel;
        long j2 = 3 & j;
        String amount = (j2 == 0 || paypalRechargeViewModel == null) ? null : paypalRechargeViewModel.getAmount();
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.rechargeInput, amount);
        }
        if ((j & 2) != 0) {
            TextViewBindingAdapter.setTextWatcher(this.rechargeInput, null, null, null, this.rechargeInputandroidTextAttrChanged);
        }
    }
}
