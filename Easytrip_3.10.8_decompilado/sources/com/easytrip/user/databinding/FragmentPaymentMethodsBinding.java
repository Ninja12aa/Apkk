package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.easytrip.user.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

/* loaded from: classes3.dex */
public abstract class FragmentPaymentMethodsBinding extends ViewDataBinding {
    public final ConstraintLayout clContainerAutomaticRecharge;
    public final ConstraintLayout clContainerNewMethodsPayment;
    public final ConstraintLayout clContainerNewTwoMethodsPayment;
    public final ConstraintLayout clContainerPaymentsExternos;
    public final ConstraintLayout clContainerPaymentsExternosDos;
    public final ConstraintLayout clContainerPaymentsExternosTres;
    public final ConstraintLayout creditCardCard;
    public final Guideline glOneRecharge;
    public final Guideline glOneRechargeExterno;
    public final Guideline glOneRechargeExternoDos;
    public final Guideline glOneRechargeExternoTres;
    public final Guideline glTwoRecharge;
    public final ConstraintLayout goMart;
    public final ImageView iconRechargeConfigInfo;
    public final ImageView iconRechargeEditConfig;
    public final ImageView ivCreditCard;
    public final ImageView ivGoMart;
    public final ImageView ivOxxo;
    public final ImageView ivPaypalCard;
    public final ImageView ivSix;
    public final ImageView ivSpei;
    public final ImageView ivSpin;
    public final ImageView ivSysTienda;
    public final ImageView ivUnoDosTres;
    public final ConstraintLayout oxxoCard;
    public final ConstraintLayout paypalCard;
    public final MaterialButton rechargeConfigButton;
    public final MaterialCardView rechargeConfigInfoCard;
    public final ImageView rechargeEditConfigButtonMenu;
    public final MaterialCardView rechargeEditConfigCard;
    public final ConstraintLayout sixCard;
    public final ConstraintLayout speiCard;
    public final ConstraintLayout spinCard;
    public final SwipeRefreshLayout swipeRefreshLayout;
    public final ConstraintLayout sysTienda;
    public final ImageView tooltipRechargeConfigInfo;
    public final TextView txtAmountLabel;
    public final TextView txtAmountValue;
    public final TextView txtLabelExternRecharges;
    public final TextView txtMinBalanceLabel;
    public final TextView txtMinBalanceValue;
    public final TextView txtPaymentMetodLabel;
    public final TextView txtPaymentMetodValue;
    public final TextView txtRechargeConfigInfoLabelSubtitle;
    public final TextView txtRechargeConfigInfoLabelTitle;
    public final TextView txtRechargeDayLabel;
    public final TextView txtRechargeDayValue;
    public final TextView txtRechargeEditConfigLabelTitle;
    public final TextView txtRechargePeriodLabel;
    public final TextView txtRechargePeriodValue;
    public final TextView txtRechargeTypeLabel;
    public final TextView txtRechargeTypeValue;
    public final TextView txtTitle;
    public final ConstraintLayout unoDosTresCard;

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentPaymentMethodsBinding(Object obj, View view, int i, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ConstraintLayout constraintLayout5, ConstraintLayout constraintLayout6, ConstraintLayout constraintLayout7, Guideline guideline, Guideline guideline2, Guideline guideline3, Guideline guideline4, Guideline guideline5, ConstraintLayout constraintLayout8, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, ImageView imageView7, ImageView imageView8, ImageView imageView9, ImageView imageView10, ImageView imageView11, ConstraintLayout constraintLayout9, ConstraintLayout constraintLayout10, MaterialButton materialButton, MaterialCardView materialCardView, ImageView imageView12, MaterialCardView materialCardView2, ConstraintLayout constraintLayout11, ConstraintLayout constraintLayout12, ConstraintLayout constraintLayout13, SwipeRefreshLayout swipeRefreshLayout, ConstraintLayout constraintLayout14, ImageView imageView13, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, TextView textView15, TextView textView16, TextView textView17, ConstraintLayout constraintLayout15) {
        super(obj, view, i);
        this.clContainerAutomaticRecharge = constraintLayout;
        this.clContainerNewMethodsPayment = constraintLayout2;
        this.clContainerNewTwoMethodsPayment = constraintLayout3;
        this.clContainerPaymentsExternos = constraintLayout4;
        this.clContainerPaymentsExternosDos = constraintLayout5;
        this.clContainerPaymentsExternosTres = constraintLayout6;
        this.creditCardCard = constraintLayout7;
        this.glOneRecharge = guideline;
        this.glOneRechargeExterno = guideline2;
        this.glOneRechargeExternoDos = guideline3;
        this.glOneRechargeExternoTres = guideline4;
        this.glTwoRecharge = guideline5;
        this.goMart = constraintLayout8;
        this.iconRechargeConfigInfo = imageView;
        this.iconRechargeEditConfig = imageView2;
        this.ivCreditCard = imageView3;
        this.ivGoMart = imageView4;
        this.ivOxxo = imageView5;
        this.ivPaypalCard = imageView6;
        this.ivSix = imageView7;
        this.ivSpei = imageView8;
        this.ivSpin = imageView9;
        this.ivSysTienda = imageView10;
        this.ivUnoDosTres = imageView11;
        this.oxxoCard = constraintLayout9;
        this.paypalCard = constraintLayout10;
        this.rechargeConfigButton = materialButton;
        this.rechargeConfigInfoCard = materialCardView;
        this.rechargeEditConfigButtonMenu = imageView12;
        this.rechargeEditConfigCard = materialCardView2;
        this.sixCard = constraintLayout11;
        this.speiCard = constraintLayout12;
        this.spinCard = constraintLayout13;
        this.swipeRefreshLayout = swipeRefreshLayout;
        this.sysTienda = constraintLayout14;
        this.tooltipRechargeConfigInfo = imageView13;
        this.txtAmountLabel = textView;
        this.txtAmountValue = textView2;
        this.txtLabelExternRecharges = textView3;
        this.txtMinBalanceLabel = textView4;
        this.txtMinBalanceValue = textView5;
        this.txtPaymentMetodLabel = textView6;
        this.txtPaymentMetodValue = textView7;
        this.txtRechargeConfigInfoLabelSubtitle = textView8;
        this.txtRechargeConfigInfoLabelTitle = textView9;
        this.txtRechargeDayLabel = textView10;
        this.txtRechargeDayValue = textView11;
        this.txtRechargeEditConfigLabelTitle = textView12;
        this.txtRechargePeriodLabel = textView13;
        this.txtRechargePeriodValue = textView14;
        this.txtRechargeTypeLabel = textView15;
        this.txtRechargeTypeValue = textView16;
        this.txtTitle = textView17;
        this.unoDosTresCard = constraintLayout15;
    }

    public static FragmentPaymentMethodsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentPaymentMethodsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentPaymentMethodsBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_payment_methods, viewGroup, z, obj);
    }

    public static FragmentPaymentMethodsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentPaymentMethodsBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentPaymentMethodsBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_payment_methods, null, false, obj);
    }

    public static FragmentPaymentMethodsBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentPaymentMethodsBinding bind(View view, Object obj) {
        return (FragmentPaymentMethodsBinding) bind(obj, view, R.layout.fragment_payment_methods);
    }
}
