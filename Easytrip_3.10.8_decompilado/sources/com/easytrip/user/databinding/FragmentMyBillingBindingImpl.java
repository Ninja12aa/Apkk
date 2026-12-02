package com.easytrip.user.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.AutoCompleteTextView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.easytrip.user.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public class FragmentMyBillingBindingImpl extends FragmentMyBillingBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final FrameLayout mboundView0;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.swipeRefreshLayout, 1);
        sparseIntArray.put(R.id.nested_scroll, 2);
        sparseIntArray.put(R.id.cl_container_notice, 3);
        sparseIntArray.put(R.id.tv_notice, 4);
        sparseIntArray.put(R.id.card_current_balance, 5);
        sparseIntArray.put(R.id.currently_credit_label, 6);
        sparseIntArray.put(R.id.currently_credit_value, 7);
        sparseIntArray.put(R.id.btn_go_billing_data, 8);
        sparseIntArray.put(R.id.card_billing_config, 9);
        sparseIntArray.put(R.id.img_config_automatic_billing, 10);
        sparseIntArray.put(R.id.tv_config_automatic_billing, 11);
        sparseIntArray.put(R.id.operations_status_input_layout, 12);
        sparseIntArray.put(R.id.operations_status_autocomplete_textview, 13);
        sparseIntArray.put(R.id.tvNotRecharges, 14);
        sparseIntArray.put(R.id.relative_recycler, 15);
        sparseIntArray.put(R.id.rvPurchasesRecharges, 16);
    }

    public FragmentMyBillingBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 17, sIncludes, sViewsWithIds));
    }

    private FragmentMyBillingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (MaterialButton) objArr[8], (MaterialCardView) objArr[9], (MaterialCardView) objArr[5], (ConstraintLayout) objArr[3], (TextView) objArr[6], (TextView) objArr[7], (ImageView) objArr[10], (NestedScrollView) objArr[2], (AutoCompleteTextView) objArr[13], (TextInputLayout) objArr[12], (RelativeLayout) objArr[15], (RecyclerView) objArr[16], (SwipeRefreshLayout) objArr[1], (TextView) objArr[11], (TextView) objArr[14], (TextView) objArr[4]);
        this.mDirtyFlags = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.mboundView0 = frameLayout;
        frameLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 1L;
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
    protected void executeBindings() {
        synchronized (this) {
            this.mDirtyFlags = 0L;
        }
    }
}
