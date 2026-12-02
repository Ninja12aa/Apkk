package com.easytrip.user.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.easytrip.user.R;
import com.easytrip.user.cases.limitBalance.LimitBalanceViewModel;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public class FragmentLimitConsumptionBindingImpl extends FragmentLimitConsumptionBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private InverseBindingListener maxSpendingInputandroidTextAttrChanged;
    private final ConstraintLayout mboundView0;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.txt_alias_tag_value, 2);
        sparseIntArray.put(R.id.txt_tag_pan_value, 3);
        sparseIntArray.put(R.id.max_spending_input_layout, 4);
        sparseIntArray.put(R.id.txt_desactive_limite_balence_label, 5);
        sparseIntArray.put(R.id.spending_period_input_layout, 6);
        sparseIntArray.put(R.id.spending_period_autocomplete_textview, 7);
        sparseIntArray.put(R.id.txt_label_required_fields, 8);
        sparseIntArray.put(R.id.btn_continue, 9);
        sparseIntArray.put(R.id.loader, 10);
    }

    public FragmentLimitConsumptionBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 11, sIncludes, sViewsWithIds));
    }

    private FragmentLimitConsumptionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[9], (ProgressBar) objArr[10], (TextInputEditText) objArr[1], (TextInputLayout) objArr[4], (AutoCompleteTextView) objArr[7], (TextInputLayout) objArr[6], (TextView) objArr[2], (TextView) objArr[5], (TextView) objArr[8], (TextView) objArr[3]);
        this.maxSpendingInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentLimitConsumptionBindingImpl.1
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentLimitConsumptionBindingImpl.this.maxSpendingInput);
                LimitBalanceViewModel limitBalanceViewModel = FragmentLimitConsumptionBindingImpl.this.mViewModel;
                if (limitBalanceViewModel != null) {
                    limitBalanceViewModel.setMaxSpending(textString);
                }
            }
        };
        this.mDirtyFlags = -1L;
        this.maxSpendingInput.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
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
        setViewModel((LimitBalanceViewModel) obj);
        return true;
    }

    @Override // com.easytrip.user.databinding.FragmentLimitConsumptionBinding
    public void setViewModel(LimitBalanceViewModel limitBalanceViewModel) {
        this.mViewModel = limitBalanceViewModel;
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
        LimitBalanceViewModel limitBalanceViewModel = this.mViewModel;
        long j2 = 3 & j;
        String maxSpending = (j2 == 0 || limitBalanceViewModel == null) ? null : limitBalanceViewModel.getMaxSpending();
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.maxSpendingInput, maxSpending);
        }
        if ((j & 2) != 0) {
            TextViewBindingAdapter.setTextWatcher(this.maxSpendingInput, null, null, null, this.maxSpendingInputandroidTextAttrChanged);
        }
    }
}
