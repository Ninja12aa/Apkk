package com.easytrip.user.databinding;

import android.util.SparseIntArray;
import android.view.View;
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

/* loaded from: classes3.dex */
public class FragmentMyHistoryBillingBindingImpl extends FragmentMyHistoryBillingBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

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
        sparseIntArray.put(R.id.nested_scroll, 1);
        sparseIntArray.put(R.id.cl_container_notice, 2);
        sparseIntArray.put(R.id.tv_notice, 3);
        sparseIntArray.put(R.id.btn_filter_billing, 4);
        sparseIntArray.put(R.id.btn_go_billing_data, 5);
        sparseIntArray.put(R.id.card_billing_config, 6);
        sparseIntArray.put(R.id.currently_credit_label, 7);
        sparseIntArray.put(R.id.currently_credit_value, 8);
        sparseIntArray.put(R.id.txt_message_billing, 9);
        sparseIntArray.put(R.id.txt_no_billing_invoices, 10);
        sparseIntArray.put(R.id.relative_recycler, 11);
        sparseIntArray.put(R.id.rv_billing_invoices, 12);
    }

    public FragmentMyHistoryBillingBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 13, sIncludes, sViewsWithIds));
    }

    private FragmentMyHistoryBillingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (MaterialButton) objArr[4], (MaterialButton) objArr[5], (MaterialCardView) objArr[6], (ConstraintLayout) objArr[2], (ImageView) objArr[7], (TextView) objArr[8], (NestedScrollView) objArr[1], (RelativeLayout) objArr[11], (RecyclerView) objArr[12], (SwipeRefreshLayout) objArr[0], (TextView) objArr[3], (TextView) objArr[9], (TextView) objArr[10]);
        this.mDirtyFlags = -1L;
        this.swipeRefreshLayout.setTag(null);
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
