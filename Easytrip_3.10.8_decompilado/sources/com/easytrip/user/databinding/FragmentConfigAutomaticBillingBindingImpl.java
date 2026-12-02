package com.easytrip.user.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.AutoCompleteTextView;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public class FragmentConfigAutomaticBillingBindingImpl extends FragmentConfigAutomaticBillingBinding {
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
        sparseIntArray.put(R.id.scroll, 1);
        sparseIntArray.put(R.id.clMainContainer, 2);
        sparseIntArray.put(R.id.txt_title_label, 3);
        sparseIntArray.put(R.id.txt_subtitle_label, 4);
        sparseIntArray.put(R.id.txt_subtitle_value, 5);
        sparseIntArray.put(R.id.rfc_input_layout, 6);
        sparseIntArray.put(R.id.rfc_autocomplete_textview, 7);
        sparseIntArray.put(R.id.periods_input_layout, 8);
        sparseIntArray.put(R.id.perdios_autocomplete_textview, 9);
        sparseIntArray.put(R.id.btn_continue, 10);
        sparseIntArray.put(R.id.btn_desactive, 11);
        sparseIntArray.put(R.id.loader, 12);
        sparseIntArray.put(R.id.btn_add_rfc, 13);
    }

    public FragmentConfigAutomaticBillingBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 14, sIncludes, sViewsWithIds));
    }

    private FragmentConfigAutomaticBillingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[13], (MaterialButton) objArr[10], (MaterialButton) objArr[11], (ConstraintLayout) objArr[2], (ProgressBar) objArr[12], (AutoCompleteTextView) objArr[9], (TextInputLayout) objArr[8], (AutoCompleteTextView) objArr[7], (TextInputLayout) objArr[6], (ScrollView) objArr[1], (TextView) objArr[4], (TextView) objArr[5], (TextView) objArr[3]);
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
