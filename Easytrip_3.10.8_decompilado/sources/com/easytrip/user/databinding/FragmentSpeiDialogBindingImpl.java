package com.easytrip.user.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.google.android.material.card.MaterialCardView;

/* loaded from: classes3.dex */
public class FragmentSpeiDialogBindingImpl extends FragmentSpeiDialogBinding {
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
        sparseIntArray.put(R.id.clContainerToolbar, 1);
        sparseIntArray.put(R.id.textView, 2);
        sparseIntArray.put(R.id.btnClose, 3);
        sparseIntArray.put(R.id.content, 4);
        sparseIntArray.put(R.id.clContainerContent, 5);
        sparseIntArray.put(R.id.clContainerTotalCost, 6);
        sparseIntArray.put(R.id.txt_total_cost, 7);
        sparseIntArray.put(R.id.txt_total_cost_content, 8);
        sparseIntArray.put(R.id.txt_descrription_instruccions, 9);
        sparseIntArray.put(R.id.clContainerCLABE, 10);
        sparseIntArray.put(R.id.txt_CLABE, 11);
        sparseIntArray.put(R.id.txt_CLABE_content, 12);
        sparseIntArray.put(R.id.iv_CLABE_copy, 13);
        sparseIntArray.put(R.id.vOne, 14);
        sparseIntArray.put(R.id.clContainerBeneficiario, 15);
        sparseIntArray.put(R.id.txt_beneficiario, 16);
        sparseIntArray.put(R.id.txt_beneficiario_content, 17);
        sparseIntArray.put(R.id.iv_beneficiario_copy, 18);
        sparseIntArray.put(R.id.vTwo, 19);
        sparseIntArray.put(R.id.clContainerReferencia, 20);
        sparseIntArray.put(R.id.txt_referencia, 21);
        sparseIntArray.put(R.id.txt_referencia_content, 22);
        sparseIntArray.put(R.id.iv_reference_copy, 23);
        sparseIntArray.put(R.id.vThree, 24);
        sparseIntArray.put(R.id.clContainerNameBank, 25);
        sparseIntArray.put(R.id.txt_name_bank, 26);
        sparseIntArray.put(R.id.txt_name_bank_content, 27);
        sparseIntArray.put(R.id.card_instructions, 28);
        sparseIntArray.put(R.id.clContainerInstructions, 29);
        sparseIntArray.put(R.id.glInstructions, 30);
        sparseIntArray.put(R.id.iv_icon_spei_instruccions, 31);
        sparseIntArray.put(R.id.txt_label_instructions, 32);
    }

    public FragmentSpeiDialogBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 33, sIncludes, sViewsWithIds));
    }

    private FragmentSpeiDialogBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageButton) objArr[3], (MaterialCardView) objArr[28], (ConstraintLayout) objArr[15], (ConstraintLayout) objArr[10], (ConstraintLayout) objArr[5], (ConstraintLayout) objArr[29], (ConstraintLayout) objArr[25], (ConstraintLayout) objArr[20], (ConstraintLayout) objArr[1], (ConstraintLayout) objArr[6], (NestedScrollView) objArr[4], (Guideline) objArr[30], (ImageView) objArr[18], (ImageView) objArr[13], (ImageView) objArr[31], (ImageView) objArr[23], (ImageView) objArr[2], (TextView) objArr[16], (TextView) objArr[17], (TextView) objArr[11], (TextView) objArr[12], (TextView) objArr[9], (TextView) objArr[32], (TextView) objArr[26], (TextView) objArr[27], (TextView) objArr[21], (TextView) objArr[22], (TextView) objArr[7], (TextView) objArr[8], (View) objArr[14], (View) objArr[24], (View) objArr[19]);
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
