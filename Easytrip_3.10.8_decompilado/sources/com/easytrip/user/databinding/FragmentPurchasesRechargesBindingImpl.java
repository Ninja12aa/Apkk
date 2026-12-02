package com.easytrip.user.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.easytrip.user.R;
import com.google.android.material.card.MaterialCardView;

/* loaded from: classes3.dex */
public class FragmentPurchasesRechargesBindingImpl extends FragmentPurchasesRechargesBinding {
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
        sparseIntArray.put(R.id.card_current_balance, 4);
        sparseIntArray.put(R.id.currently_credit_label, 5);
        sparseIntArray.put(R.id.currently_credit_value, 6);
        sparseIntArray.put(R.id.btn_filter_purchases_recharges, 7);
        sparseIntArray.put(R.id.tvNotRecharges, 8);
        sparseIntArray.put(R.id.relative_recycler, 9);
        sparseIntArray.put(R.id.rvPurchasesRecharges, 10);
    }

    public FragmentPurchasesRechargesBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 11, sIncludes, sViewsWithIds));
    }

    private FragmentPurchasesRechargesBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[7], (MaterialCardView) objArr[4], (ConstraintLayout) objArr[2], (TextView) objArr[5], (TextView) objArr[6], (NestedScrollView) objArr[1], (RelativeLayout) objArr[9], (RecyclerView) objArr[10], (SwipeRefreshLayout) objArr[0], (TextView) objArr[8], (TextView) objArr[3]);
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
