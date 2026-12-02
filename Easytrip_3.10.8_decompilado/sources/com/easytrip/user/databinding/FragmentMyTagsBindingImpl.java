package com.easytrip.user.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.easytrip.user.R;
import com.google.android.material.card.MaterialCardView;

/* loaded from: classes3.dex */
public class FragmentMyTagsBindingImpl extends FragmentMyTagsBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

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
        sparseIntArray.put(R.id.linear_current_balance, 1);
        sparseIntArray.put(R.id.card_current_balance, 2);
        sparseIntArray.put(R.id.currently_credit_label, 3);
        sparseIntArray.put(R.id.currently_credit_value, 4);
        sparseIntArray.put(R.id.btn_tag_calcomanie, 5);
        sparseIntArray.put(R.id.img_active_tag_calcomanie, 6);
        sparseIntArray.put(R.id.txt_active_tag_calcomanie, 7);
        sparseIntArray.put(R.id.btn_active_tag_portatil, 8);
        sparseIntArray.put(R.id.img_active_tag_portatil, 9);
        sparseIntArray.put(R.id.txt_active_tag_portatil, 10);
        sparseIntArray.put(R.id.btn_active_new_tag, 11);
        sparseIntArray.put(R.id.img_active_new_tag, 12);
        sparseIntArray.put(R.id.txt_active_new_tag, 13);
        sparseIntArray.put(R.id.btn_filter_my_tags, 14);
        sparseIntArray.put(R.id.txt_label_title, 15);
        sparseIntArray.put(R.id.swipeRefreshLayout, 16);
        sparseIntArray.put(R.id.rv_tags, 17);
        sparseIntArray.put(R.id.clContainerLoader, 18);
        sparseIntArray.put(R.id.loader, 19);
    }

    public FragmentMyTagsBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 20, sIncludes, sViewsWithIds));
    }

    private FragmentMyTagsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (MaterialCardView) objArr[11], (MaterialCardView) objArr[8], (Button) objArr[14], (MaterialCardView) objArr[5], (MaterialCardView) objArr[2], (ConstraintLayout) objArr[18], (TextView) objArr[3], (TextView) objArr[4], (ImageView) objArr[12], (ImageView) objArr[6], (ImageView) objArr[9], (LinearLayout) objArr[1], (ProgressBar) objArr[19], (RecyclerView) objArr[17], (SwipeRefreshLayout) objArr[16], (TextView) objArr[13], (TextView) objArr[7], (TextView) objArr[10], (TextView) objArr[15]);
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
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
