package com.easytrip.user.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.google.android.material.card.MaterialCardView;

/* loaded from: classes3.dex */
public class ItemMyTripsBindingImpl extends ItemMyTripsBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final RelativeLayout mboundView0;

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
        sparseIntArray.put(R.id.mcvItemTrip, 1);
        sparseIntArray.put(R.id.clParentView, 2);
        sparseIntArray.put(R.id.ivMyTrips, 3);
        sparseIntArray.put(R.id.tvStatusTag, 4);
        sparseIntArray.put(R.id.tvFolioAclaration, 5);
        sparseIntArray.put(R.id.tvModelVehicle, 6);
        sparseIntArray.put(R.id.tvDateMyTrip, 7);
        sparseIntArray.put(R.id.tvAmountMyTrips, 8);
        sparseIntArray.put(R.id.cnContainerButtons, 9);
        sparseIntArray.put(R.id.glOneAclaration, 10);
        sparseIntArray.put(R.id.tvDetalleMyTrip, 11);
        sparseIntArray.put(R.id.tvAclaracionMyTrips, 12);
    }

    public ItemMyTripsBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 13, sIncludes, sViewsWithIds));
    }

    private ItemMyTripsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ConstraintLayout) objArr[2], (ConstraintLayout) objArr[9], (Guideline) objArr[10], (ImageView) objArr[3], (MaterialCardView) objArr[1], (TextView) objArr[12], (TextView) objArr[8], (TextView) objArr[7], (TextView) objArr[11], (TextView) objArr[5], (TextView) objArr[6], (TextView) objArr[4]);
        this.mDirtyFlags = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.mboundView0 = relativeLayout;
        relativeLayout.setTag(null);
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
