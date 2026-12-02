package com.easytrip.user.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;

/* loaded from: classes3.dex */
public class FragmentTermsAndContidionsUpdatedBindingImpl extends FragmentTermsAndContidionsUpdatedBinding {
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
        sparseIntArray.put(R.id.txtTitleTermsAndConditions, 1);
        sparseIntArray.put(R.id.txtPleaseAcceptTermsAndConditions, 2);
        sparseIntArray.put(R.id.clContainerTermsAndConditions, 3);
        sparseIntArray.put(R.id.glOneTermsAndConditions, 4);
        sparseIntArray.put(R.id.cbAcceptTermsAndConditions, 5);
        sparseIntArray.put(R.id.tvTermsAndConditionsUserIndividual, 6);
        sparseIntArray.put(R.id.btn_continue, 7);
        sparseIntArray.put(R.id.loader, 8);
        sparseIntArray.put(R.id.tvLogout, 9);
    }

    public FragmentTermsAndContidionsUpdatedBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 10, sIncludes, sViewsWithIds));
    }

    private FragmentTermsAndContidionsUpdatedBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[7], (AppCompatCheckBox) objArr[5], (ConstraintLayout) objArr[0], (ConstraintLayout) objArr[3], (Guideline) objArr[4], (ProgressBar) objArr[8], (TextView) objArr[9], (TextView) objArr[6], (TextView) objArr[2], (TextView) objArr[1]);
        this.mDirtyFlags = -1L;
        this.clContainerParent.setTag(null);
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
