package com.easytrip.user.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.google.android.material.card.MaterialCardView;

/* loaded from: classes3.dex */
public class FragmentSingleMyTripsBindingImpl extends FragmentSingleMyTripsBinding {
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
        sparseIntArray.put(R.id.mcvContainerData, 1);
        sparseIntArray.put(R.id.clParentView, 2);
        sparseIntArray.put(R.id.clContainerNameTripCanceled, 3);
        sparseIntArray.put(R.id.glOneSingleTrip, 4);
        sparseIntArray.put(R.id.ivTripName, 5);
        sparseIntArray.put(R.id.tvNameTrip, 6);
        sparseIntArray.put(R.id.clContainerCruze, 7);
        sparseIntArray.put(R.id.glTwoSingleTrip, 8);
        sparseIntArray.put(R.id.ivCruze, 9);
        sparseIntArray.put(R.id.tvNameCruze, 10);
        sparseIntArray.put(R.id.tvDescriptionCruze, 11);
        sparseIntArray.put(R.id.clContainerCategory, 12);
        sparseIntArray.put(R.id.glCategorySingleTrip, 13);
        sparseIntArray.put(R.id.ivCategory, 14);
        sparseIntArray.put(R.id.tvNameCategory, 15);
        sparseIntArray.put(R.id.tvDescriptionCategory, 16);
        sparseIntArray.put(R.id.clContainerDate, 17);
        sparseIntArray.put(R.id.glThreeSingleTrip, 18);
        sparseIntArray.put(R.id.ivDate, 19);
        sparseIntArray.put(R.id.tvNameDate, 20);
        sparseIntArray.put(R.id.tvDescriptionDate, 21);
        sparseIntArray.put(R.id.clContainerAmount, 22);
        sparseIntArray.put(R.id.glFourSingleTrip, 23);
        sparseIntArray.put(R.id.ivAmount, 24);
        sparseIntArray.put(R.id.tvNameAmount, 25);
        sparseIntArray.put(R.id.tvDescriptionAmount, 26);
        sparseIntArray.put(R.id.tvDontRecognizeTrip, 27);
    }

    public FragmentSingleMyTripsBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 28, sIncludes, sViewsWithIds));
    }

    private FragmentSingleMyTripsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ConstraintLayout) objArr[22], (ConstraintLayout) objArr[12], (ConstraintLayout) objArr[7], (ConstraintLayout) objArr[17], (ConstraintLayout) objArr[3], (ConstraintLayout) objArr[2], (Guideline) objArr[13], (Guideline) objArr[23], (Guideline) objArr[4], (Guideline) objArr[18], (Guideline) objArr[8], (ImageView) objArr[24], (ImageView) objArr[14], (ImageView) objArr[9], (ImageView) objArr[19], (ImageView) objArr[5], (MaterialCardView) objArr[1], (TextView) objArr[26], (TextView) objArr[16], (TextView) objArr[11], (TextView) objArr[21], (Button) objArr[27], (TextView) objArr[25], (TextView) objArr[15], (TextView) objArr[10], (TextView) objArr[20], (TextView) objArr[6]);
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
