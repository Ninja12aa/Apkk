package com.easytrip.user.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.easytrip.user.R;
import com.easytrip.user.cases.speiRecharges.SpeiRechargeViewModel;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public class FragmentSpeiRechargeBindingImpl extends FragmentSpeiRechargeBinding {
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
        sparseIntArray.put(R.id.clContainerMontoOptionsOne, 2);
        sparseIntArray.put(R.id.glOneMont, 3);
        sparseIntArray.put(R.id.glTwoMont, 4);
        sparseIntArray.put(R.id.glThreeMont, 5);
        sparseIntArray.put(R.id.btn_100, 6);
        sparseIntArray.put(R.id.btn_200, 7);
        sparseIntArray.put(R.id.btn_300, 8);
        sparseIntArray.put(R.id.btn_500, 9);
        sparseIntArray.put(R.id.clContainerMontoOptionsTwo, 10);
        sparseIntArray.put(R.id.btn_600, 11);
        sparseIntArray.put(R.id.btn_800, 12);
        sparseIntArray.put(R.id.btn_1000, 13);
        sparseIntArray.put(R.id.recharge_input_layout, 14);
        sparseIntArray.put(R.id.switch_easytrip, 15);
        sparseIntArray.put(R.id.accept_terms_condition_label, 16);
        sparseIntArray.put(R.id.btn_continue, 17);
        sparseIntArray.put(R.id.loader, 18);
        sparseIntArray.put(R.id.btn_back, 19);
        sparseIntArray.put(R.id.tv_check_spei, 20);
    }

    public FragmentSpeiRechargeBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 21, sIncludes, sViewsWithIds));
    }

    private FragmentSpeiRechargeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[16], (Button) objArr[6], (Button) objArr[13], (Button) objArr[7], (Button) objArr[8], (Button) objArr[9], (Button) objArr[11], (Button) objArr[12], (Button) objArr[19], (Button) objArr[17], (ConstraintLayout) objArr[2], (ConstraintLayout) objArr[10], (Guideline) objArr[3], (Guideline) objArr[5], (Guideline) objArr[4], (ProgressBar) objArr[18], (TextInputEditText) objArr[1], (TextInputLayout) objArr[14], (SwitchMaterial) objArr[15], (TextView) objArr[20]);
        this.rechargeInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentSpeiRechargeBindingImpl.1
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentSpeiRechargeBindingImpl.this.rechargeInput);
                SpeiRechargeViewModel speiRechargeViewModel = FragmentSpeiRechargeBindingImpl.this.mViewModel;
                if (speiRechargeViewModel != null) {
                    speiRechargeViewModel.setAmount(textString);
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
        setViewModel((SpeiRechargeViewModel) obj);
        return true;
    }

    @Override // com.easytrip.user.databinding.FragmentSpeiRechargeBinding
    public void setViewModel(SpeiRechargeViewModel speiRechargeViewModel) {
        this.mViewModel = speiRechargeViewModel;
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
        SpeiRechargeViewModel speiRechargeViewModel = this.mViewModel;
        long j2 = 3 & j;
        String amount = (j2 == 0 || speiRechargeViewModel == null) ? null : speiRechargeViewModel.getAmount();
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.rechargeInput, amount);
        }
        if ((j & 2) != 0) {
            TextViewBindingAdapter.setTextWatcher(this.rechargeInput, null, null, null, this.rechargeInputandroidTextAttrChanged);
        }
    }
}
