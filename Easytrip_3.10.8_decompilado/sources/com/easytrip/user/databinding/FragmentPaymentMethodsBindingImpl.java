package com.easytrip.user.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.easytrip.user.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

/* loaded from: classes3.dex */
public class FragmentPaymentMethodsBindingImpl extends FragmentPaymentMethodsBinding {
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
        sparseIntArray.put(R.id.txt_title, 1);
        sparseIntArray.put(R.id.clContainerAutomaticRecharge, 2);
        sparseIntArray.put(R.id.recharge_config_info_card, 3);
        sparseIntArray.put(R.id.icon_recharge_config_info, 4);
        sparseIntArray.put(R.id.txt_recharge_config_info_label_title, 5);
        sparseIntArray.put(R.id.tooltip_recharge_config_info, 6);
        sparseIntArray.put(R.id.txt_recharge_config_info_label_subtitle, 7);
        sparseIntArray.put(R.id.recharge_config_button, 8);
        sparseIntArray.put(R.id.recharge_edit_config_card, 9);
        sparseIntArray.put(R.id.icon_recharge_edit_config, 10);
        sparseIntArray.put(R.id.txt_recharge_edit_config_label_title, 11);
        sparseIntArray.put(R.id.recharge_edit_config_button_menu, 12);
        sparseIntArray.put(R.id.txt_recharge_type_label, 13);
        sparseIntArray.put(R.id.txt_recharge_type_value, 14);
        sparseIntArray.put(R.id.txt_recharge_period_label, 15);
        sparseIntArray.put(R.id.txt_recharge_period_value, 16);
        sparseIntArray.put(R.id.txt_recharge_day_label, 17);
        sparseIntArray.put(R.id.txt_recharge_day_value, 18);
        sparseIntArray.put(R.id.txt_min_balance_label, 19);
        sparseIntArray.put(R.id.txt_min_balance_value, 20);
        sparseIntArray.put(R.id.txt_amount_label, 21);
        sparseIntArray.put(R.id.txt_amount_value, 22);
        sparseIntArray.put(R.id.txt_payment_metod_label, 23);
        sparseIntArray.put(R.id.txt_payment_metod_value, 24);
        sparseIntArray.put(R.id.clContainerNewMethodsPayment, 25);
        sparseIntArray.put(R.id.glOneRecharge, 26);
        sparseIntArray.put(R.id.credit_card_card, 27);
        sparseIntArray.put(R.id.ivCreditCard, 28);
        sparseIntArray.put(R.id.spei_card, 29);
        sparseIntArray.put(R.id.ivSpei, 30);
        sparseIntArray.put(R.id.clContainerNewTwoMethodsPayment, 31);
        sparseIntArray.put(R.id.glTwoRecharge, 32);
        sparseIntArray.put(R.id.paypal_card, 33);
        sparseIntArray.put(R.id.ivPaypalCard, 34);
        sparseIntArray.put(R.id.txt_label_extern_recharges, 35);
        sparseIntArray.put(R.id.clContainerPaymentsExternos, 36);
        sparseIntArray.put(R.id.glOneRechargeExterno, 37);
        sparseIntArray.put(R.id.oxxo_card, 38);
        sparseIntArray.put(R.id.ivOxxo, 39);
        sparseIntArray.put(R.id.spin_card, 40);
        sparseIntArray.put(R.id.ivSpin, 41);
        sparseIntArray.put(R.id.clContainerPaymentsExternosDos, 42);
        sparseIntArray.put(R.id.glOneRechargeExternoDos, 43);
        sparseIntArray.put(R.id.sixCard, 44);
        sparseIntArray.put(R.id.ivSix, 45);
        sparseIntArray.put(R.id.go_mart, 46);
        sparseIntArray.put(R.id.ivGoMart, 47);
        sparseIntArray.put(R.id.clContainerPaymentsExternosTres, 48);
        sparseIntArray.put(R.id.glOneRechargeExternoTres, 49);
        sparseIntArray.put(R.id.unoDosTresCard, 50);
        sparseIntArray.put(R.id.ivUnoDosTres, 51);
        sparseIntArray.put(R.id.sys_tienda, 52);
        sparseIntArray.put(R.id.ivSysTienda, 53);
    }

    public FragmentPaymentMethodsBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 54, sIncludes, sViewsWithIds));
    }

    private FragmentPaymentMethodsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ConstraintLayout) objArr[2], (ConstraintLayout) objArr[25], (ConstraintLayout) objArr[31], (ConstraintLayout) objArr[36], (ConstraintLayout) objArr[42], (ConstraintLayout) objArr[48], (ConstraintLayout) objArr[27], (Guideline) objArr[26], (Guideline) objArr[37], (Guideline) objArr[43], (Guideline) objArr[49], (Guideline) objArr[32], (ConstraintLayout) objArr[46], (ImageView) objArr[4], (ImageView) objArr[10], (ImageView) objArr[28], (ImageView) objArr[47], (ImageView) objArr[39], (ImageView) objArr[34], (ImageView) objArr[45], (ImageView) objArr[30], (ImageView) objArr[41], (ImageView) objArr[53], (ImageView) objArr[51], (ConstraintLayout) objArr[38], (ConstraintLayout) objArr[33], (MaterialButton) objArr[8], (MaterialCardView) objArr[3], (ImageView) objArr[12], (MaterialCardView) objArr[9], (ConstraintLayout) objArr[44], (ConstraintLayout) objArr[29], (ConstraintLayout) objArr[40], (SwipeRefreshLayout) objArr[0], (ConstraintLayout) objArr[52], (ImageView) objArr[6], (TextView) objArr[21], (TextView) objArr[22], (TextView) objArr[35], (TextView) objArr[19], (TextView) objArr[20], (TextView) objArr[23], (TextView) objArr[24], (TextView) objArr[7], (TextView) objArr[5], (TextView) objArr[17], (TextView) objArr[18], (TextView) objArr[11], (TextView) objArr[15], (TextView) objArr[16], (TextView) objArr[13], (TextView) objArr[14], (TextView) objArr[1], (ConstraintLayout) objArr[50]);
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
