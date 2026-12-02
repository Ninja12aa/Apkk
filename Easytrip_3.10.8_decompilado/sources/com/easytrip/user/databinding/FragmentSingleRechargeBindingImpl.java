package com.easytrip.user.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.easytrip.user.R;
import com.easytrip.user.cases.rechargeCard.RechargeCardIntentViewModel;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public class FragmentSingleRechargeBindingImpl extends FragmentSingleRechargeBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ScrollView mboundView0;
    private InverseBindingListener rechargeInputCvvandroidTextAttrChanged;
    private InverseBindingListener rechargeInputandroidTextAttrChanged;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.card_card_material, 3);
        sparseIntArray.put(R.id.image_card_type, 4);
        sparseIntArray.put(R.id.type_card, 5);
        sparseIntArray.put(R.id.expired_date, 6);
        sparseIntArray.put(R.id.last_digits, 7);
        sparseIntArray.put(R.id.clContainerMontoOptionsOne, 8);
        sparseIntArray.put(R.id.glTwoMont, 9);
        sparseIntArray.put(R.id.glThreeMont, 10);
        sparseIntArray.put(R.id.btn_200, 11);
        sparseIntArray.put(R.id.btn_400, 12);
        sparseIntArray.put(R.id.btn_600, 13);
        sparseIntArray.put(R.id.clContainerMontoOptionsTwo, 14);
        sparseIntArray.put(R.id.glThreeSecond, 15);
        sparseIntArray.put(R.id.btn_800, 16);
        sparseIntArray.put(R.id.btn_1000, 17);
        sparseIntArray.put(R.id.recharge_input_layout, 18);
        sparseIntArray.put(R.id.switch_cvv_dinamico, 19);
        sparseIntArray.put(R.id.cvv_label, 20);
        sparseIntArray.put(R.id.recharge_input_layout_cvv, 21);
        sparseIntArray.put(R.id.switch_easytrip, 22);
        sparseIntArray.put(R.id.accept_terms_condition_label, 23);
        sparseIntArray.put(R.id.label_important_recharge, 24);
        sparseIntArray.put(R.id.btn_continue, 25);
        sparseIntArray.put(R.id.loader, 26);
        sparseIntArray.put(R.id.btn_back, 27);
    }

    public FragmentSingleRechargeBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 28, sIncludes, sViewsWithIds));
    }

    private FragmentSingleRechargeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[23], (Button) objArr[17], (Button) objArr[11], (Button) objArr[12], (Button) objArr[13], (Button) objArr[16], (Button) objArr[27], (Button) objArr[25], (MaterialCardView) objArr[3], (ConstraintLayout) objArr[8], (ConstraintLayout) objArr[14], (TextView) objArr[20], (TextView) objArr[6], (Guideline) objArr[10], (Guideline) objArr[15], (Guideline) objArr[9], (ImageView) objArr[4], (TextView) objArr[24], (TextView) objArr[7], (ProgressBar) objArr[26], (TextInputEditText) objArr[1], (TextInputEditText) objArr[2], (TextInputLayout) objArr[18], (TextInputLayout) objArr[21], (SwitchMaterial) objArr[19], (SwitchMaterial) objArr[22], (TextView) objArr[5]);
        this.rechargeInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentSingleRechargeBindingImpl.1
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentSingleRechargeBindingImpl.this.rechargeInput);
                RechargeCardIntentViewModel rechargeCardIntentViewModel = FragmentSingleRechargeBindingImpl.this.mViewModel;
                if (rechargeCardIntentViewModel != null) {
                    rechargeCardIntentViewModel.setAmount(textString);
                }
            }
        };
        this.rechargeInputCvvandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentSingleRechargeBindingImpl.2
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentSingleRechargeBindingImpl.this.rechargeInputCvv);
                RechargeCardIntentViewModel rechargeCardIntentViewModel = FragmentSingleRechargeBindingImpl.this.mViewModel;
                if (rechargeCardIntentViewModel != null) {
                    rechargeCardIntentViewModel.setCvc(textString);
                }
            }
        };
        this.mDirtyFlags = -1L;
        ScrollView scrollView = (ScrollView) objArr[0];
        this.mboundView0 = scrollView;
        scrollView.setTag(null);
        this.rechargeInput.setTag(null);
        this.rechargeInputCvv.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 2L;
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
    public boolean setVariable(int i, Object obj) {
        if (1 != i) {
            return false;
        }
        setViewModel((RechargeCardIntentViewModel) obj);
        return true;
    }

    @Override // com.easytrip.user.databinding.FragmentSingleRechargeBinding
    public void setViewModel(RechargeCardIntentViewModel rechargeCardIntentViewModel) {
        this.mViewModel = rechargeCardIntentViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(1);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        String str;
        String str2;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        RechargeCardIntentViewModel rechargeCardIntentViewModel = this.mViewModel;
        long j2 = 3 & j;
        if (j2 == 0 || rechargeCardIntentViewModel == null) {
            str = null;
            str2 = null;
        } else {
            str2 = rechargeCardIntentViewModel.getAmount();
            str = rechargeCardIntentViewModel.getCvc();
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.rechargeInput, str2);
            TextViewBindingAdapter.setText(this.rechargeInputCvv, str);
        }
        if ((j & 2) != 0) {
            TextViewBindingAdapter.setTextWatcher(this.rechargeInput, null, null, null, this.rechargeInputandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.rechargeInputCvv, null, null, null, this.rechargeInputCvvandroidTextAttrChanged);
        }
    }
}
