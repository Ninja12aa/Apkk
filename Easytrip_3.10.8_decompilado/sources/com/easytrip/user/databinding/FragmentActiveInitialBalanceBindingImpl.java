package com.easytrip.user.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.easytrip.user.R;
import com.easytrip.user.cases.activeInitialBalance.ActiveInitialBalanceViewModel;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public class FragmentActiveInitialBalanceBindingImpl extends FragmentActiveInitialBalanceBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private InverseBindingListener accountInputandroidTextAttrChanged;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;
    private InverseBindingListener orderNumberInputandroidTextAttrChanged;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.account_input_layout, 3);
        sparseIntArray.put(R.id.order_number_input_layout, 4);
        sparseIntArray.put(R.id.tooltip_order_number, 5);
        sparseIntArray.put(R.id.btn_continue, 6);
        sparseIntArray.put(R.id.loader, 7);
    }

    public FragmentActiveInitialBalanceBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 8, sIncludes, sViewsWithIds));
    }

    private FragmentActiveInitialBalanceBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextInputEditText) objArr[1], (TextInputLayout) objArr[3], (Button) objArr[6], (ProgressBar) objArr[7], (TextInputEditText) objArr[2], (TextInputLayout) objArr[4], (ImageView) objArr[5]);
        this.accountInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentActiveInitialBalanceBindingImpl.1
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentActiveInitialBalanceBindingImpl.this.accountInput);
                ActiveInitialBalanceViewModel activeInitialBalanceViewModel = FragmentActiveInitialBalanceBindingImpl.this.mViewModel;
                if (activeInitialBalanceViewModel != null) {
                    activeInitialBalanceViewModel.setShopifyEmail(textString);
                }
            }
        };
        this.orderNumberInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentActiveInitialBalanceBindingImpl.2
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentActiveInitialBalanceBindingImpl.this.orderNumberInput);
                ActiveInitialBalanceViewModel activeInitialBalanceViewModel = FragmentActiveInitialBalanceBindingImpl.this.mViewModel;
                if (activeInitialBalanceViewModel != null) {
                    activeInitialBalanceViewModel.setShopifyOrder(textString);
                }
            }
        };
        this.mDirtyFlags = -1L;
        this.accountInput.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.orderNumberInput.setTag(null);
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
        setViewModel((ActiveInitialBalanceViewModel) obj);
        return true;
    }

    @Override // com.easytrip.user.databinding.FragmentActiveInitialBalanceBinding
    public void setViewModel(ActiveInitialBalanceViewModel activeInitialBalanceViewModel) {
        this.mViewModel = activeInitialBalanceViewModel;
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
        ActiveInitialBalanceViewModel activeInitialBalanceViewModel = this.mViewModel;
        long j2 = 3 & j;
        if (j2 == 0 || activeInitialBalanceViewModel == null) {
            str = null;
            str2 = null;
        } else {
            str2 = activeInitialBalanceViewModel.getShopifyOrder();
            str = activeInitialBalanceViewModel.getShopifyEmail();
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.accountInput, str);
            TextViewBindingAdapter.setText(this.orderNumberInput, str2);
        }
        if ((j & 2) != 0) {
            TextViewBindingAdapter.setTextWatcher(this.accountInput, null, null, null, this.accountInputandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.orderNumberInput, null, null, null, this.orderNumberInputandroidTextAttrChanged);
        }
    }
}
