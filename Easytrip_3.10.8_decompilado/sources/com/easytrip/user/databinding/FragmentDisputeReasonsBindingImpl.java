package com.easytrip.user.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public class FragmentDisputeReasonsBindingImpl extends FragmentDisputeReasonsBinding {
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
        sparseIntArray.put(R.id.ivCloseDialog, 1);
        sparseIntArray.put(R.id.clContainerMain, 2);
        sparseIntArray.put(R.id.txt_label_dispute_reasons, 3);
        sparseIntArray.put(R.id.dispute_reasons_input_layout, 4);
        sparseIntArray.put(R.id.dispute_reasons_autocomplete_textview, 5);
        sparseIntArray.put(R.id.btn_continue, 6);
        sparseIntArray.put(R.id.loader, 7);
        sparseIntArray.put(R.id.clContainerSuccessData, 8);
        sparseIntArray.put(R.id.ivSuccess, 9);
        sparseIntArray.put(R.id.txt_label_completed, 10);
        sparseIntArray.put(R.id.txt_label_success_data, 11);
        sparseIntArray.put(R.id.btn_close_success, 12);
        sparseIntArray.put(R.id.clContainerErrorData, 13);
        sparseIntArray.put(R.id.ivError, 14);
        sparseIntArray.put(R.id.txt_label_completed_error, 15);
        sparseIntArray.put(R.id.txt_label_error_data, 16);
        sparseIntArray.put(R.id.btn_close_error, 17);
    }

    public FragmentDisputeReasonsBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 18, sIncludes, sViewsWithIds));
    }

    private FragmentDisputeReasonsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[17], (Button) objArr[12], (Button) objArr[6], (ConstraintLayout) objArr[13], (ConstraintLayout) objArr[2], (ConstraintLayout) objArr[8], (AutoCompleteTextView) objArr[5], (TextInputLayout) objArr[4], (ImageView) objArr[1], (ImageView) objArr[14], (ImageView) objArr[9], (ProgressBar) objArr[7], (TextView) objArr[10], (TextView) objArr[15], (TextView) objArr[3], (TextView) objArr[16], (TextView) objArr[11]);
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
