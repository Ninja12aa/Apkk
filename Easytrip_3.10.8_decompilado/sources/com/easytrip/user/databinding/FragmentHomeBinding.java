package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.easytrip.user.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import me.relex.circleindicator.CircleIndicator3;

/* loaded from: classes3.dex */
public abstract class FragmentHomeBinding extends ViewDataBinding {
    public final MaterialButton activateInitialBalanceButton;
    public final MaterialCardView activateInitialBalanceCard;
    public final ConstraintLayout activateInitialBalanceContainer;
    public final TextView activateInitialLabelSubtitle;
    public final TextView activateInitialLabelTitle;
    public final LinearLayout activeTagsKpi;
    public final MaterialCardView activeTagsKpiCard;
    public final TextView activeTagsLabel;
    public final TextView activeTagsValue;
    public final LinearLayout averageBalaceKpi;
    public final MaterialCardView averageBalaceKpiCard;
    public final TextView averageBalaceLabel;
    public final TextView averageBalaceValue;
    public final TextView cardLabel;
    public final CircleIndicator3 circleIndicator;
    public final ConstraintLayout clContainerNextStep;
    public final ConstraintLayout clContainerNotice;
    public final TextView crossesLabel;
    public final TextView crossesValue;
    public final MaterialCardView currentlyCreditKpiCard;
    public final TextView currentlyCreditLabel;
    public final TextView currentlyCreditValue;
    public final HorizontalScrollView horizontalScroll;
    public final ImageView imgNextStep;
    public final LinearLayout innerLay;
    public final MaterialCardView latestCrossesKpiCard;
    public final TextView latestCrossesLabel;
    public final TextView latestCrossesValue;
    public final TextView latestMonthLabel;
    public final TextView latestRechargeDateValue;
    public final MaterialCardView latestRechargeKpiCard;
    public final TextView latestRechargeLabel;
    public final TextView latestRechargeValue;
    public final RelativeLayout linearRecycler;
    public final NestedScrollView nestedScroll;
    public final MaterialButton nextStepButton;
    public final TextView nextStepLabelSubtitle;
    public final TextView nextStepLabelTitle;
    public final RecyclerView rvLatest;
    public final SwipeRefreshLayout swipeRefreshLayout;
    public final TextView tvNotice;
    public final TextView txtLabelTitle;
    public final ViewPager2 viewpager;

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentHomeBinding(Object obj, View view, int i, MaterialButton materialButton, MaterialCardView materialCardView, ConstraintLayout constraintLayout, TextView textView, TextView textView2, LinearLayout linearLayout, MaterialCardView materialCardView2, TextView textView3, TextView textView4, LinearLayout linearLayout2, MaterialCardView materialCardView3, TextView textView5, TextView textView6, TextView textView7, CircleIndicator3 circleIndicator3, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, TextView textView8, TextView textView9, MaterialCardView materialCardView4, TextView textView10, TextView textView11, HorizontalScrollView horizontalScrollView, ImageView imageView, LinearLayout linearLayout3, MaterialCardView materialCardView5, TextView textView12, TextView textView13, TextView textView14, TextView textView15, MaterialCardView materialCardView6, TextView textView16, TextView textView17, RelativeLayout relativeLayout, NestedScrollView nestedScrollView, MaterialButton materialButton2, TextView textView18, TextView textView19, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, TextView textView20, TextView textView21, ViewPager2 viewPager2) {
        super(obj, view, i);
        this.activateInitialBalanceButton = materialButton;
        this.activateInitialBalanceCard = materialCardView;
        this.activateInitialBalanceContainer = constraintLayout;
        this.activateInitialLabelSubtitle = textView;
        this.activateInitialLabelTitle = textView2;
        this.activeTagsKpi = linearLayout;
        this.activeTagsKpiCard = materialCardView2;
        this.activeTagsLabel = textView3;
        this.activeTagsValue = textView4;
        this.averageBalaceKpi = linearLayout2;
        this.averageBalaceKpiCard = materialCardView3;
        this.averageBalaceLabel = textView5;
        this.averageBalaceValue = textView6;
        this.cardLabel = textView7;
        this.circleIndicator = circleIndicator3;
        this.clContainerNextStep = constraintLayout2;
        this.clContainerNotice = constraintLayout3;
        this.crossesLabel = textView8;
        this.crossesValue = textView9;
        this.currentlyCreditKpiCard = materialCardView4;
        this.currentlyCreditLabel = textView10;
        this.currentlyCreditValue = textView11;
        this.horizontalScroll = horizontalScrollView;
        this.imgNextStep = imageView;
        this.innerLay = linearLayout3;
        this.latestCrossesKpiCard = materialCardView5;
        this.latestCrossesLabel = textView12;
        this.latestCrossesValue = textView13;
        this.latestMonthLabel = textView14;
        this.latestRechargeDateValue = textView15;
        this.latestRechargeKpiCard = materialCardView6;
        this.latestRechargeLabel = textView16;
        this.latestRechargeValue = textView17;
        this.linearRecycler = relativeLayout;
        this.nestedScroll = nestedScrollView;
        this.nextStepButton = materialButton2;
        this.nextStepLabelSubtitle = textView18;
        this.nextStepLabelTitle = textView19;
        this.rvLatest = recyclerView;
        this.swipeRefreshLayout = swipeRefreshLayout;
        this.tvNotice = textView20;
        this.txtLabelTitle = textView21;
        this.viewpager = viewPager2;
    }

    public static FragmentHomeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentHomeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentHomeBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_home, viewGroup, z, obj);
    }

    public static FragmentHomeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentHomeBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentHomeBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_home, null, false, obj);
    }

    public static FragmentHomeBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentHomeBinding bind(View view, Object obj) {
        return (FragmentHomeBinding) bind(obj, view, R.layout.fragment_home);
    }
}
