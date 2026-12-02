package com.easytrip.user.ui.fragments.home;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.easytrip.user.R;
import com.easytrip.user.cases.account.AccountViewModel;
import com.easytrip.user.cases.account.AccountViewModelFactory;
import com.easytrip.user.cases.dashboard.DashboardViewModel;
import com.easytrip.user.cases.dashboard.DashboardViewModelFactory;
import com.easytrip.user.core.Constants;
import com.easytrip.user.core.data.ReviewAppManager;
import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.core.models.ActionKPI;
import com.easytrip.user.core.models.Balance;
import com.easytrip.user.core.models.Banner;
import com.easytrip.user.core.models.DashboardData;
import com.easytrip.user.core.models.DashboardResponse;
import com.easytrip.user.core.models.Latest;
import com.easytrip.user.core.models.LatestRecharge;
import com.easytrip.user.core.models.LatestRechargeFormatted;
import com.easytrip.user.core.models.LatestTrips;
import com.easytrip.user.core.util.EasytripUtils;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentHomeBinding;
import com.easytrip.user.ui.adapter.LatestTripsListAdapter;
import com.easytrip.user.ui.adapter.viewPagerAdapter.BannerAdapter;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.easytrip.user.ui.utils.InAppReview;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.analytics.ktx.ParametersBuilder;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import me.relex.circleindicator.CircleIndicator3;

/* compiled from: HomeFragment.kt */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0016H\u0002J\u0010\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0016\u0010\u001b\u001a\u00020\u00162\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002J\u0012\u0010\u001f\u001a\u00020\u00162\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J&\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u001a\u0010(\u001a\u00020\u00162\u0006\u0010)\u001a\u00020#2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u0018\u0010*\u001a\u00020\u00162\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0012\u0010\u0013¨\u0006."}, d2 = {"Lcom/easytrip/user/ui/fragments/home/HomeFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentHomeBinding;", "accountViewModel", "Lcom/easytrip/user/cases/account/AccountViewModel;", "getAccountViewModel", "()Lcom/easytrip/user/cases/account/AccountViewModel;", "accountViewModel$delegate", "Lkotlin/Lazy;", "dashboardViewModel", "Lcom/easytrip/user/cases/dashboard/DashboardViewModel;", "getDashboardViewModel", "()Lcom/easytrip/user/cases/dashboard/DashboardViewModel;", "dashboardViewModel$delegate", "latestListAdapter", "Lcom/easytrip/user/ui/adapter/LatestTripsListAdapter;", "getLatestListAdapter", "()Lcom/easytrip/user/ui/adapter/LatestTripsListAdapter;", "latestListAdapter$delegate", "beginLoadingBehavior", "", "endLoadingBehavior", "initView", "dashboardData", "Lcom/easytrip/user/core/models/DashboardData;", "initViewPagerWelcome", "banners", "", "Lcom/easytrip/user/core/models/Banner;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "validationForActionNextStep", "action", "", "url", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class HomeFragment extends BaseFragment {
    private FragmentHomeBinding _binding;

    /* renamed from: accountViewModel$delegate, reason: from kotlin metadata */
    private final Lazy accountViewModel;

    /* renamed from: dashboardViewModel$delegate, reason: from kotlin metadata */
    private final Lazy dashboardViewModel;

    /* renamed from: latestListAdapter$delegate, reason: from kotlin metadata */
    private final Lazy latestListAdapter;

    private final AccountViewModel getAccountViewModel() {
        return (AccountViewModel) this.accountViewModel.getValue();
    }

    private final DashboardViewModel getDashboardViewModel() {
        return (DashboardViewModel) this.dashboardViewModel.getValue();
    }

    private final LatestTripsListAdapter getLatestListAdapter() {
        return (LatestTripsListAdapter) this.latestListAdapter.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(requireContext());
        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
        ParametersBuilder parametersBuilder = new ParametersBuilder();
        parametersBuilder.param(FirebaseAnalytics.Param.SCREEN_NAME, "Dashboard");
        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, parametersBuilder.getZza());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_home, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentHomeBinding fragmentHomeBinding = (FragmentHomeBinding) inflate;
        this._binding = fragmentHomeBinding;
        if (fragmentHomeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentHomeBinding = null;
        }
        return fragmentHomeBinding.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        new TokenManager(requireContext).saveStringDataInPreferences(Constants.KEY_VALUE_FILTER_MY_TAGS, "");
        FragmentHomeBinding fragmentHomeBinding = this._binding;
        if (fragmentHomeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentHomeBinding = null;
        }
        fragmentHomeBinding.swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.easytrip.user.ui.fragments.home.HomeFragment$$ExternalSyntheticLambda0
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                HomeFragment.onViewCreated$lambda$1(HomeFragment.this);
            }
        });
        getAccountViewModel().getAccount();
        getDashboardViewModel().getDashboard();
        getDashboardViewModel().getDashboardResource().observe(getViewLifecycleOwner(), new HomeFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends DashboardResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.HomeFragment$onViewCreated$2

            /* compiled from: HomeFragment.kt */
            @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
            /* loaded from: classes3.dex */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[Status.values().length];
                    try {
                        iArr[Status.LOADING.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[Status.ERROR.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[Status.SUCCESS.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends DashboardResponse>> event) {
                invoke2((Event<Resource<DashboardResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<DashboardResponse>> event) {
                DashboardData data;
                Resource<DashboardResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    HomeFragment homeFragment = HomeFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        homeFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        homeFragment.endLoadingBehavior();
                        homeFragment.showError(homeFragment.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3) {
                            return;
                        }
                        homeFragment.endLoadingBehavior();
                        DashboardResponse data2 = contentIfNotHandled.getData();
                        if (data2 == null || (data = data2.getData()) == null) {
                            return;
                        }
                        homeFragment.initView(data);
                    }
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(HomeFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getAccountViewModel().getAccount();
        this$0.getDashboardViewModel().getDashboard();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initView(DashboardData dashboardData) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        List<Latest> latest;
        Latest latest2;
        List<Latest> latest3;
        Latest latest4;
        LatestRechargeFormatted formatted;
        LatestRechargeFormatted formatted2;
        LatestRechargeFormatted formatted3;
        LatestRechargeFormatted formatted4;
        LatestRechargeFormatted formatted5;
        LatestRechargeFormatted formatted6;
        FragmentHomeBinding fragmentHomeBinding = null;
        if (dashboardData.getNextStep() != null) {
            FragmentHomeBinding fragmentHomeBinding2 = this._binding;
            if (fragmentHomeBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentHomeBinding2 = null;
            }
            fragmentHomeBinding2.clContainerNextStep.setVisibility(0);
            FragmentHomeBinding fragmentHomeBinding3 = this._binding;
            if (fragmentHomeBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentHomeBinding3 = null;
            }
            fragmentHomeBinding3.nextStepLabelTitle.setText(dashboardData.getNextStep().getTitle());
            FragmentHomeBinding fragmentHomeBinding4 = this._binding;
            if (fragmentHomeBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentHomeBinding4 = null;
            }
            fragmentHomeBinding4.nextStepLabelSubtitle.setText(dashboardData.getNextStep().getContent());
            FragmentHomeBinding fragmentHomeBinding5 = this._binding;
            if (fragmentHomeBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentHomeBinding5 = null;
            }
            fragmentHomeBinding5.nextStepButton.setText(dashboardData.getNextStep().getBtnLabel());
            validationForActionNextStep(dashboardData.getNextStep().getAction(), dashboardData.getNextStep().getUrl());
        } else {
            FragmentHomeBinding fragmentHomeBinding6 = this._binding;
            if (fragmentHomeBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentHomeBinding6 = null;
            }
            fragmentHomeBinding6.clContainerNextStep.setVisibility(8);
        }
        String notice = dashboardData.getNotice();
        if (notice != null && notice.length() != 0) {
            FragmentHomeBinding fragmentHomeBinding7 = this._binding;
            if (fragmentHomeBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentHomeBinding7 = null;
            }
            fragmentHomeBinding7.clContainerNotice.setVisibility(0);
            FragmentHomeBinding fragmentHomeBinding8 = this._binding;
            if (fragmentHomeBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentHomeBinding8 = null;
            }
            fragmentHomeBinding8.tvNotice.setText(dashboardData.getNotice());
        } else {
            FragmentHomeBinding fragmentHomeBinding9 = this._binding;
            if (fragmentHomeBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentHomeBinding9 = null;
            }
            fragmentHomeBinding9.clContainerNotice.setVisibility(8);
        }
        List<Banner> banners = dashboardData.getBanners();
        if (banners != null && !banners.isEmpty()) {
            initViewPagerWelcome(dashboardData.getBanners());
        } else {
            FragmentHomeBinding fragmentHomeBinding10 = this._binding;
            if (fragmentHomeBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentHomeBinding10 = null;
            }
            fragmentHomeBinding10.viewpager.setVisibility(8);
            FragmentHomeBinding fragmentHomeBinding11 = this._binding;
            if (fragmentHomeBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentHomeBinding11 = null;
            }
            fragmentHomeBinding11.circleIndicator.setVisibility(8);
        }
        FragmentHomeBinding fragmentHomeBinding12 = this._binding;
        if (fragmentHomeBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentHomeBinding12 = null;
        }
        fragmentHomeBinding12.currentlyCreditKpiCard.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.HomeFragment$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeFragment.initView$lambda$2(HomeFragment.this, view);
            }
        });
        FragmentHomeBinding fragmentHomeBinding13 = this._binding;
        if (fragmentHomeBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentHomeBinding13 = null;
        }
        TextView textView = fragmentHomeBinding13.currentlyCreditValue;
        Balance balance = dashboardData.getBalance();
        String formatted7 = balance != null ? balance.getFormatted() : null;
        if (formatted7 != null && formatted7.length() != 0) {
            Balance balance2 = dashboardData.getBalance();
            str = balance2 != null ? balance2.getFormatted() : null;
        }
        textView.setText(str);
        FragmentHomeBinding fragmentHomeBinding14 = this._binding;
        if (fragmentHomeBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentHomeBinding14 = null;
        }
        fragmentHomeBinding14.latestRechargeKpiCard.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.HomeFragment$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeFragment.initView$lambda$3(HomeFragment.this, view);
            }
        });
        FragmentHomeBinding fragmentHomeBinding15 = this._binding;
        if (fragmentHomeBinding15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentHomeBinding15 = null;
        }
        TextView textView2 = fragmentHomeBinding15.latestRechargeValue;
        LatestRecharge latestRecharge = dashboardData.getLatestRecharge();
        String amount = (latestRecharge == null || (formatted6 = latestRecharge.getFormatted()) == null) ? null : formatted6.getAmount();
        if (amount != null && amount.length() != 0) {
            LatestRecharge latestRecharge2 = dashboardData.getLatestRecharge();
            str2 = (latestRecharge2 == null || (formatted5 = latestRecharge2.getFormatted()) == null) ? null : formatted5.getAmount();
        }
        textView2.setText(str2);
        FragmentHomeBinding fragmentHomeBinding16 = this._binding;
        if (fragmentHomeBinding16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentHomeBinding16 = null;
        }
        TextView textView3 = fragmentHomeBinding16.latestRechargeDateValue;
        LatestRecharge latestRecharge3 = dashboardData.getLatestRecharge();
        String operationTime = (latestRecharge3 == null || (formatted4 = latestRecharge3.getFormatted()) == null) ? null : formatted4.getOperationTime();
        if (operationTime != null && operationTime.length() != 0) {
            LatestRecharge latestRecharge4 = dashboardData.getLatestRecharge();
            str3 = (latestRecharge4 == null || (formatted3 = latestRecharge4.getFormatted()) == null) ? null : formatted3.getOperationTime();
        }
        textView3.setText(str3);
        FragmentHomeBinding fragmentHomeBinding17 = this._binding;
        if (fragmentHomeBinding17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentHomeBinding17 = null;
        }
        TextView textView4 = fragmentHomeBinding17.cardLabel;
        LatestRecharge latestRecharge5 = dashboardData.getLatestRecharge();
        String paymentType = (latestRecharge5 == null || (formatted2 = latestRecharge5.getFormatted()) == null) ? null : formatted2.getPaymentType();
        if (paymentType != null && paymentType.length() != 0) {
            LatestRecharge latestRecharge6 = dashboardData.getLatestRecharge();
            str4 = (latestRecharge6 == null || (formatted = latestRecharge6.getFormatted()) == null) ? null : formatted.getPaymentType();
        }
        textView4.setText(str4);
        FragmentHomeBinding fragmentHomeBinding18 = this._binding;
        if (fragmentHomeBinding18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentHomeBinding18 = null;
        }
        fragmentHomeBinding18.latestCrossesKpiCard.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.HomeFragment$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeFragment.initView$lambda$4(HomeFragment.this, view);
            }
        });
        FragmentHomeBinding fragmentHomeBinding19 = this._binding;
        if (fragmentHomeBinding19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentHomeBinding19 = null;
        }
        TextView textView5 = fragmentHomeBinding19.crossesValue;
        LatestTrips latestTrips = dashboardData.getLatestTrips();
        if (latestTrips == null || (str5 = Integer.valueOf(latestTrips.getTotal()).toString()) == null) {
            str5 = AppEventsConstants.EVENT_PARAM_VALUE_NO;
        }
        textView5.setText(str5);
        FragmentHomeBinding fragmentHomeBinding20 = this._binding;
        if (fragmentHomeBinding20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentHomeBinding20 = null;
        }
        TextView textView6 = fragmentHomeBinding20.latestCrossesValue;
        LatestTrips latestTrips2 = dashboardData.getLatestTrips();
        List<Latest> latest5 = latestTrips2 != null ? latestTrips2.getLatest() : null;
        if (latest5 != null && !latest5.isEmpty()) {
            LatestTrips latestTrips3 = dashboardData.getLatestTrips();
            String plaza = (latestTrips3 == null || (latest3 = latestTrips3.getLatest()) == null || (latest4 = (Latest) CollectionsKt.last((List) latest3)) == null) ? null : latest4.getPlaza();
            LatestTrips latestTrips4 = dashboardData.getLatestTrips();
            str6 = plaza + " - " + ((latestTrips4 == null || (latest = latestTrips4.getLatest()) == null || (latest2 = (Latest) CollectionsKt.last((List) latest)) == null) ? null : latest2.getVia());
        }
        textView6.setText(str6);
        if (dashboardData.getActiveTags() != null) {
            FragmentHomeBinding fragmentHomeBinding21 = this._binding;
            if (fragmentHomeBinding21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentHomeBinding21 = null;
            }
            fragmentHomeBinding21.activeTagsKpi.setVisibility(0);
            FragmentHomeBinding fragmentHomeBinding22 = this._binding;
            if (fragmentHomeBinding22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentHomeBinding22 = null;
            }
            fragmentHomeBinding22.averageBalaceKpi.setVisibility(0);
            FragmentHomeBinding fragmentHomeBinding23 = this._binding;
            if (fragmentHomeBinding23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentHomeBinding23 = null;
            }
            fragmentHomeBinding23.activeTagsValue.setText(dashboardData.getActiveTags().toString());
            FragmentHomeBinding fragmentHomeBinding24 = this._binding;
            if (fragmentHomeBinding24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentHomeBinding24 = null;
            }
            TextView textView7 = fragmentHomeBinding24.averageBalaceValue;
            String consumption = dashboardData.getConsumption().getFormatted().getConsumption();
            textView7.setText(consumption != null ? consumption : "---");
            FragmentHomeBinding fragmentHomeBinding25 = this._binding;
            if (fragmentHomeBinding25 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentHomeBinding25 = null;
            }
            fragmentHomeBinding25.activeTagsKpiCard.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.HomeFragment$$ExternalSyntheticLambda10
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomeFragment.initView$lambda$5(HomeFragment.this, view);
                }
            });
            FragmentHomeBinding fragmentHomeBinding26 = this._binding;
            if (fragmentHomeBinding26 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentHomeBinding26 = null;
            }
            fragmentHomeBinding26.averageBalaceKpiCard.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.HomeFragment$$ExternalSyntheticLambda11
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomeFragment.initView$lambda$6(HomeFragment.this, view);
                }
            });
        } else {
            FragmentHomeBinding fragmentHomeBinding27 = this._binding;
            if (fragmentHomeBinding27 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentHomeBinding27 = null;
            }
            fragmentHomeBinding27.activeTagsKpi.setVisibility(8);
            FragmentHomeBinding fragmentHomeBinding28 = this._binding;
            if (fragmentHomeBinding28 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentHomeBinding28 = null;
            }
            fragmentHomeBinding28.averageBalaceKpi.setVisibility(8);
        }
        LatestTrips latestTrips5 = dashboardData.getLatestTrips();
        List<Latest> latest6 = latestTrips5 != null ? latestTrips5.getLatest() : null;
        if (latest6 != null && !latest6.isEmpty()) {
            FragmentHomeBinding fragmentHomeBinding29 = this._binding;
            if (fragmentHomeBinding29 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentHomeBinding29 = null;
            }
            fragmentHomeBinding29.txtLabelTitle.setTextAlignment(5);
            FragmentHomeBinding fragmentHomeBinding30 = this._binding;
            if (fragmentHomeBinding30 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentHomeBinding30 = null;
            }
            fragmentHomeBinding30.rvLatest.setAdapter(getLatestListAdapter());
            LatestTripsListAdapter latestListAdapter = getLatestListAdapter();
            LatestTrips latestTrips6 = dashboardData.getLatestTrips();
            List<Latest> latest7 = latestTrips6 != null ? latestTrips6.getLatest() : null;
            Intrinsics.checkNotNull(latest7, "null cannot be cast to non-null type kotlin.collections.MutableList<com.easytrip.user.core.models.Latest>");
            latestListAdapter.submitList(TypeIntrinsics.asMutableList(latest7));
        } else {
            FragmentHomeBinding fragmentHomeBinding31 = this._binding;
            if (fragmentHomeBinding31 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentHomeBinding31 = null;
            }
            fragmentHomeBinding31.txtLabelTitle.setText(getString(R.string.message_no_trips_registered_dashboard, new SimpleDateFormat("MMMM", new Locale("es")).format(new Date())));
            FragmentHomeBinding fragmentHomeBinding32 = this._binding;
            if (fragmentHomeBinding32 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentHomeBinding32 = null;
            }
            fragmentHomeBinding32.txtLabelTitle.setTextAlignment(4);
        }
        FragmentHomeBinding fragmentHomeBinding33 = this._binding;
        if (fragmentHomeBinding33 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentHomeBinding = fragmentHomeBinding33;
        }
        fragmentHomeBinding.activateInitialBalanceButton.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.HomeFragment$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeFragment.initView$lambda$7(HomeFragment.this, view);
            }
        });
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        if (new ReviewAppManager(requireContext).getCounterReviewApp() >= 6) {
            InAppReview inAppReview = new InAppReview();
            FragmentActivity requireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
            inAppReview.askUserForReview(requireActivity);
        }
        if (dashboardData.getTagCount() == 0) {
            Context requireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext2, "requireContext(...)");
            if (new TokenManager(requireContext2).getDataIntOfPreferencesByKey(Constants.CURRENT_WEEK_OF_YEAR_ACTIVATE_TAG) != EasytripUtils.INSTANCE.getCurrentWeekOfYear()) {
                Context requireContext3 = requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext3, "requireContext(...)");
                new TokenManager(requireContext3).persistCurrentWeekOfYearActivateTag(EasytripUtils.INSTANCE.getCurrentWeekOfYear());
                String string = getString(R.string.aviso);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = getString(R.string.message_activate_tag);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                showAlertCustomize(string, string2, R.string.activar_ahora, R.string.no_por_ahora, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.HomeFragment$initView$7
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        HomeFragment.this.safeNav(HomeFragmentDirections.INSTANCE.actionGlobalToActiveNewTagFragment());
                    }
                });
            }
        }
        if (dashboardData.getTagCount() > 0) {
            Balance balance3 = dashboardData.getBalance();
            Intrinsics.checkNotNull(balance3);
            if (balance3.getAmount() == 0) {
                Context requireContext4 = requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext4, "requireContext(...)");
                if (new TokenManager(requireContext4).getDataIntOfPreferencesByKey(Constants.CURRENT_WEEK_OF_YEAR_RECHARGE) != EasytripUtils.INSTANCE.getCurrentWeekOfYear()) {
                    Context requireContext5 = requireContext();
                    Intrinsics.checkNotNullExpressionValue(requireContext5, "requireContext(...)");
                    new TokenManager(requireContext5).persistCurrentWeekOfYearRecharge(EasytripUtils.INSTANCE.getCurrentWeekOfYear());
                    String string3 = getString(R.string.aviso);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    String string4 = getString(R.string.message_recharge_tag);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    showAlertCustomize(string3, string4, R.string.recargar, R.string.no_por_ahora, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.HomeFragment$initView$8
                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            HomeFragment.this.safeNav(HomeFragmentDirections.INSTANCE.actionGlobalNavToPaymentMethodsFragment());
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$2(HomeFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(HomeFragmentDirections.INSTANCE.actionNavHomeToNavTags());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$3(HomeFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(HomeFragmentDirections.INSTANCE.actionNavHomeToNavPurchasesRecharges());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$4(HomeFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(HomeFragmentDirections.INSTANCE.actionNavHomeToNavTrips());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$5(HomeFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(HomeFragmentDirections.INSTANCE.actionNavHomeToNavTags());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$6(HomeFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(HomeFragmentDirections.INSTANCE.actionNavHomeToNavTags());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$7(HomeFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(HomeFragmentDirections.INSTANCE.actionNavHomeToActiveInitialBalanceFragment());
    }

    private final void validationForActionNextStep(String action, final String url) {
        FragmentHomeBinding fragmentHomeBinding = null;
        if (Intrinsics.areEqual(action, getString(R.string.next_steps_account))) {
            FragmentHomeBinding fragmentHomeBinding2 = this._binding;
            if (fragmentHomeBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentHomeBinding = fragmentHomeBinding2;
            }
            fragmentHomeBinding.nextStepButton.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.HomeFragment$$ExternalSyntheticLambda13
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomeFragment.validationForActionNextStep$lambda$8(HomeFragment.this, view);
                }
            });
            return;
        }
        if (Intrinsics.areEqual(action, getString(R.string.next_steps_tags))) {
            FragmentHomeBinding fragmentHomeBinding3 = this._binding;
            if (fragmentHomeBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentHomeBinding = fragmentHomeBinding3;
            }
            fragmentHomeBinding.nextStepButton.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.HomeFragment$$ExternalSyntheticLambda14
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomeFragment.validationForActionNextStep$lambda$9(HomeFragment.this, view);
                }
            });
            return;
        }
        if (Intrinsics.areEqual(action, getString(R.string.next_steps_tags_activate))) {
            FragmentHomeBinding fragmentHomeBinding4 = this._binding;
            if (fragmentHomeBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentHomeBinding = fragmentHomeBinding4;
            }
            fragmentHomeBinding.nextStepButton.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.HomeFragment$$ExternalSyntheticLambda15
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomeFragment.validationForActionNextStep$lambda$10(HomeFragment.this, view);
                }
            });
            return;
        }
        if (Intrinsics.areEqual(action, getString(R.string.next_steps_trips))) {
            FragmentHomeBinding fragmentHomeBinding5 = this._binding;
            if (fragmentHomeBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentHomeBinding = fragmentHomeBinding5;
            }
            fragmentHomeBinding.nextStepButton.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.HomeFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomeFragment.validationForActionNextStep$lambda$11(HomeFragment.this, view);
                }
            });
            return;
        }
        if (Intrinsics.areEqual(action, getString(R.string.next_steps_recharges))) {
            FragmentHomeBinding fragmentHomeBinding6 = this._binding;
            if (fragmentHomeBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentHomeBinding = fragmentHomeBinding6;
            }
            fragmentHomeBinding.nextStepButton.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.HomeFragment$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomeFragment.validationForActionNextStep$lambda$12(HomeFragment.this, view);
                }
            });
            return;
        }
        if (Intrinsics.areEqual(action, getString(R.string.next_steps_customer_service))) {
            FragmentHomeBinding fragmentHomeBinding7 = this._binding;
            if (fragmentHomeBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentHomeBinding = fragmentHomeBinding7;
            }
            fragmentHomeBinding.nextStepButton.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.HomeFragment$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomeFragment.validationForActionNextStep$lambda$13(HomeFragment.this, view);
                }
            });
            return;
        }
        if (Intrinsics.areEqual(action, getString(R.string.next_steps_recharge))) {
            FragmentHomeBinding fragmentHomeBinding8 = this._binding;
            if (fragmentHomeBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentHomeBinding = fragmentHomeBinding8;
            }
            fragmentHomeBinding.nextStepButton.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.HomeFragment$$ExternalSyntheticLambda4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomeFragment.validationForActionNextStep$lambda$14(HomeFragment.this, view);
                }
            });
            return;
        }
        if (Intrinsics.areEqual(action, getString(R.string.next_steps_online_store))) {
            FragmentHomeBinding fragmentHomeBinding9 = this._binding;
            if (fragmentHomeBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentHomeBinding = fragmentHomeBinding9;
            }
            fragmentHomeBinding.nextStepButton.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.HomeFragment$$ExternalSyntheticLambda5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomeFragment.validationForActionNextStep$lambda$15(HomeFragment.this, view);
                }
            });
            return;
        }
        if (Intrinsics.areEqual(action, getString(R.string.next_steps_url))) {
            FragmentHomeBinding fragmentHomeBinding10 = this._binding;
            if (fragmentHomeBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentHomeBinding = fragmentHomeBinding10;
            }
            fragmentHomeBinding.nextStepButton.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.HomeFragment$$ExternalSyntheticLambda6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomeFragment.validationForActionNextStep$lambda$17(HomeFragment.this, url, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void validationForActionNextStep$lambda$8(HomeFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(HomeFragmentDirections.INSTANCE.actionNavHomeToNavAccount());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void validationForActionNextStep$lambda$9(HomeFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(HomeFragmentDirections.INSTANCE.actionNavHomeToNavTags());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void validationForActionNextStep$lambda$10(HomeFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(HomeFragmentDirections.INSTANCE.actionGlobalToActiveNewTagFragment());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void validationForActionNextStep$lambda$11(HomeFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(HomeFragmentDirections.INSTANCE.actionNavHomeToNavTrips());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void validationForActionNextStep$lambda$12(HomeFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(HomeFragmentDirections.INSTANCE.actionNavHomeToNavPurchasesRecharges());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void validationForActionNextStep$lambda$13(HomeFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(HomeFragmentDirections.INSTANCE.actionNavHomeToNavCustomerService());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void validationForActionNextStep$lambda$14(HomeFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(HomeFragmentDirections.INSTANCE.actionGlobalNavToPaymentMethodsFragment());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void validationForActionNextStep$lambda$15(final HomeFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String string = this$0.getString(R.string.alert_easytrip_go_store_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = this$0.getString(R.string.alert_easytrip_go_store_message);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this$0.showConfirmTitleDialogStore(string, string2, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.HomeFragment$validationForActionNextStep$8$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                try {
                    HomeFragment.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(Constants.STORE_URL)));
                    FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(HomeFragment.this.requireContext());
                    Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
                    ParametersBuilder parametersBuilder = new ParametersBuilder();
                    parametersBuilder.param("purchase_tag_redirect", "Se envío a comprar un Tag a Shopify");
                    firebaseAnalytics.logEvent("purchase_tag_redirect", parametersBuilder.getZza());
                } catch (Exception unused) {
                    HomeFragment homeFragment = HomeFragment.this;
                    String string3 = homeFragment.getString(R.string.error_request);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    homeFragment.showError(string3);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void validationForActionNextStep$lambda$17(HomeFragment this$0, String url, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(url, "$url");
        try {
            this$0.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
            FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(this$0.requireContext());
            Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
            ParametersBuilder parametersBuilder = new ParametersBuilder();
            parametersBuilder.param("navigate_web", "Se envío a la web");
            firebaseAnalytics.logEvent("navigate_web", parametersBuilder.getZza());
        } catch (Exception unused) {
            String string = this$0.getString(R.string.error_request);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this$0.showError(string);
        }
    }

    private final void initViewPagerWelcome(List<Banner> banners) {
        BannerAdapter bannerAdapter = new BannerAdapter(banners);
        FragmentHomeBinding fragmentHomeBinding = this._binding;
        FragmentHomeBinding fragmentHomeBinding2 = null;
        if (fragmentHomeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentHomeBinding = null;
        }
        fragmentHomeBinding.viewpager.setAdapter(bannerAdapter);
        bannerAdapter.setOnItemClickListener(new Function1<Banner, Unit>() { // from class: com.easytrip.user.ui.fragments.home.HomeFragment$initViewPagerWelcome$1

            /* compiled from: HomeFragment.kt */
            @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
            /* loaded from: classes3.dex */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[ActionKPI.values().length];
                    try {
                        iArr[ActionKPI.MiCuenta.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[ActionKPI.MisTags.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[ActionKPI.MisTagsActivate.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[ActionKPI.MisViajes.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr[ActionKPI.ComprasYRecargas.ordinal()] = 5;
                    } catch (NoSuchFieldError unused5) {
                    }
                    try {
                        iArr[ActionKPI.AtencionAClientes.ordinal()] = 6;
                    } catch (NoSuchFieldError unused6) {
                    }
                    try {
                        iArr[ActionKPI.Recargar.ordinal()] = 7;
                    } catch (NoSuchFieldError unused7) {
                    }
                    try {
                        iArr[ActionKPI.TiendaEnLinea.ordinal()] = 8;
                    } catch (NoSuchFieldError unused8) {
                    }
                    try {
                        iArr[ActionKPI.openURL.ordinal()] = 9;
                    } catch (NoSuchFieldError unused9) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Banner banner) {
                invoke2(banner);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Banner banner) {
                Intrinsics.checkNotNullParameter(banner, "banner");
                ActionKPI action = banner.getAction();
                switch (action == null ? -1 : WhenMappings.$EnumSwitchMapping$0[action.ordinal()]) {
                    case 1:
                        HomeFragment.this.safeNav(HomeFragmentDirections.INSTANCE.actionNavHomeToNavAccount());
                        return;
                    case 2:
                        HomeFragment.this.safeNav(HomeFragmentDirections.INSTANCE.actionNavHomeToNavTags());
                        return;
                    case 3:
                        HomeFragment.this.safeNav(HomeFragmentDirections.INSTANCE.actionGlobalToActiveNewTagFragment());
                        return;
                    case 4:
                        HomeFragment.this.safeNav(HomeFragmentDirections.INSTANCE.actionNavHomeToNavTrips());
                        return;
                    case 5:
                        HomeFragment.this.safeNav(HomeFragmentDirections.INSTANCE.actionNavHomeToNavPurchasesRecharges());
                        return;
                    case 6:
                        HomeFragment.this.safeNav(HomeFragmentDirections.INSTANCE.actionNavHomeToNavCustomerService());
                        return;
                    case 7:
                        HomeFragment.this.safeNav(HomeFragmentDirections.INSTANCE.actionGlobalNavToPaymentMethodsFragment());
                        return;
                    case 8:
                        HomeFragment homeFragment = HomeFragment.this;
                        String string = homeFragment.getString(R.string.alert_easytrip_go_store_title);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        String string2 = HomeFragment.this.getString(R.string.alert_easytrip_go_store_message);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        final HomeFragment homeFragment2 = HomeFragment.this;
                        homeFragment.showConfirmTitleDialogStore(string, string2, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.HomeFragment$initViewPagerWelcome$1.1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                try {
                                    HomeFragment.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(Constants.STORE_URL)));
                                    FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(HomeFragment.this.requireContext());
                                    Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
                                    ParametersBuilder parametersBuilder = new ParametersBuilder();
                                    parametersBuilder.param("purchase_tag_redirect", "Se envío a comprar un Tag a Shopify");
                                    firebaseAnalytics.logEvent("purchase_tag_redirect", parametersBuilder.getZza());
                                } catch (Exception unused) {
                                    HomeFragment homeFragment3 = HomeFragment.this;
                                    String string3 = homeFragment3.getString(R.string.error_request);
                                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                    homeFragment3.showError(string3);
                                }
                            }
                        });
                        return;
                    case 9:
                        try {
                            HomeFragment.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(banner.getUrl())));
                            FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(HomeFragment.this.requireContext());
                            Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
                            ParametersBuilder parametersBuilder = new ParametersBuilder();
                            parametersBuilder.param("navigate_web", "Se envío a la web");
                            firebaseAnalytics.logEvent("navigate_web", parametersBuilder.getZza());
                            return;
                        } catch (Exception unused) {
                            HomeFragment homeFragment3 = HomeFragment.this;
                            String string3 = homeFragment3.getString(R.string.error_request);
                            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                            homeFragment3.showError(string3);
                            return;
                        }
                    default:
                        return;
                }
            }
        });
        FragmentHomeBinding fragmentHomeBinding3 = this._binding;
        if (fragmentHomeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentHomeBinding3 = null;
        }
        fragmentHomeBinding3.viewpager.setOrientation(0);
        FragmentHomeBinding fragmentHomeBinding4 = this._binding;
        if (fragmentHomeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentHomeBinding4 = null;
        }
        CircleIndicator3 circleIndicator3 = fragmentHomeBinding4.circleIndicator;
        FragmentHomeBinding fragmentHomeBinding5 = this._binding;
        if (fragmentHomeBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentHomeBinding2 = fragmentHomeBinding5;
        }
        circleIndicator3.setViewPager(fragmentHomeBinding2.viewpager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentHomeBinding fragmentHomeBinding = this._binding;
        FragmentHomeBinding fragmentHomeBinding2 = null;
        if (fragmentHomeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentHomeBinding = null;
        }
        fragmentHomeBinding.swipeRefreshLayout.setRefreshing(true);
        FragmentHomeBinding fragmentHomeBinding3 = this._binding;
        if (fragmentHomeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentHomeBinding3 = null;
        }
        fragmentHomeBinding3.rvLatest.setEnabled(false);
        FragmentHomeBinding fragmentHomeBinding4 = this._binding;
        if (fragmentHomeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentHomeBinding4 = null;
        }
        fragmentHomeBinding4.rvLatest.setVisibility(8);
        FragmentHomeBinding fragmentHomeBinding5 = this._binding;
        if (fragmentHomeBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentHomeBinding5 = null;
        }
        fragmentHomeBinding5.txtLabelTitle.setVisibility(4);
        FragmentHomeBinding fragmentHomeBinding6 = this._binding;
        if (fragmentHomeBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentHomeBinding6 = null;
        }
        fragmentHomeBinding6.activateInitialBalanceCard.setVisibility(8);
        FragmentHomeBinding fragmentHomeBinding7 = this._binding;
        if (fragmentHomeBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentHomeBinding7 = null;
        }
        fragmentHomeBinding7.horizontalScroll.setVisibility(8);
        FragmentHomeBinding fragmentHomeBinding8 = this._binding;
        if (fragmentHomeBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentHomeBinding8 = null;
        }
        fragmentHomeBinding8.viewpager.setVisibility(8);
        FragmentHomeBinding fragmentHomeBinding9 = this._binding;
        if (fragmentHomeBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentHomeBinding9 = null;
        }
        fragmentHomeBinding9.circleIndicator.setVisibility(8);
        FragmentHomeBinding fragmentHomeBinding10 = this._binding;
        if (fragmentHomeBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentHomeBinding10 = null;
        }
        fragmentHomeBinding10.txtLabelTitle.setVisibility(8);
        FragmentHomeBinding fragmentHomeBinding11 = this._binding;
        if (fragmentHomeBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentHomeBinding11 = null;
        }
        fragmentHomeBinding11.clContainerNotice.setVisibility(8);
        FragmentHomeBinding fragmentHomeBinding12 = this._binding;
        if (fragmentHomeBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentHomeBinding2 = fragmentHomeBinding12;
        }
        fragmentHomeBinding2.clContainerNextStep.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentHomeBinding fragmentHomeBinding = this._binding;
        FragmentHomeBinding fragmentHomeBinding2 = null;
        if (fragmentHomeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentHomeBinding = null;
        }
        fragmentHomeBinding.swipeRefreshLayout.setRefreshing(false);
        FragmentHomeBinding fragmentHomeBinding3 = this._binding;
        if (fragmentHomeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentHomeBinding3 = null;
        }
        fragmentHomeBinding3.rvLatest.setEnabled(true);
        FragmentHomeBinding fragmentHomeBinding4 = this._binding;
        if (fragmentHomeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentHomeBinding4 = null;
        }
        fragmentHomeBinding4.rvLatest.setVisibility(0);
        FragmentHomeBinding fragmentHomeBinding5 = this._binding;
        if (fragmentHomeBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentHomeBinding5 = null;
        }
        fragmentHomeBinding5.txtLabelTitle.setVisibility(0);
        FragmentHomeBinding fragmentHomeBinding6 = this._binding;
        if (fragmentHomeBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentHomeBinding6 = null;
        }
        fragmentHomeBinding6.activateInitialBalanceCard.setVisibility(0);
        FragmentHomeBinding fragmentHomeBinding7 = this._binding;
        if (fragmentHomeBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentHomeBinding7 = null;
        }
        fragmentHomeBinding7.horizontalScroll.setVisibility(0);
        FragmentHomeBinding fragmentHomeBinding8 = this._binding;
        if (fragmentHomeBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentHomeBinding8 = null;
        }
        fragmentHomeBinding8.viewpager.setVisibility(0);
        FragmentHomeBinding fragmentHomeBinding9 = this._binding;
        if (fragmentHomeBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentHomeBinding9 = null;
        }
        fragmentHomeBinding9.circleIndicator.setVisibility(0);
        FragmentHomeBinding fragmentHomeBinding10 = this._binding;
        if (fragmentHomeBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentHomeBinding10 = null;
        }
        fragmentHomeBinding10.txtLabelTitle.setVisibility(0);
        FragmentHomeBinding fragmentHomeBinding11 = this._binding;
        if (fragmentHomeBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentHomeBinding2 = fragmentHomeBinding11;
        }
        fragmentHomeBinding2.clContainerNotice.setVisibility(0);
    }

    public HomeFragment() {
        final HomeFragment homeFragment = this;
        final Function0 function0 = null;
        this.accountViewModel = FragmentViewModelLazyKt.createViewModelLazy(homeFragment, Reflection.getOrCreateKotlinClass(AccountViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.HomeFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return Fragment.this.requireActivity().getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.HomeFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function02 = Function0.this;
                return (function02 == null || (creationExtras = (CreationExtras) function02.invoke()) == null) ? homeFragment.requireActivity().getDefaultViewModelCreationExtras() : creationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.HomeFragment$accountViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = HomeFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new AccountViewModelFactory(new TokenManager(requireContext));
            }
        });
        Function0<ViewModelProvider.Factory> function02 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.HomeFragment$dashboardViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = HomeFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new DashboardViewModelFactory(new TokenManager(requireContext));
            }
        };
        final Function0<Fragment> function03 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.HomeFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.HomeFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.dashboardViewModel = FragmentViewModelLazyKt.createViewModelLazy(homeFragment, Reflection.getOrCreateKotlinClass(DashboardViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.HomeFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                ViewModelStoreOwner m3794viewModels$lambda1;
                m3794viewModels$lambda1 = FragmentViewModelLazyKt.m3794viewModels$lambda1(Lazy.this);
                return m3794viewModels$lambda1.getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.HomeFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                ViewModelStoreOwner m3794viewModels$lambda1;
                CreationExtras creationExtras;
                Function0 function04 = Function0.this;
                if (function04 != null && (creationExtras = (CreationExtras) function04.invoke()) != null) {
                    return creationExtras;
                }
                m3794viewModels$lambda1 = FragmentViewModelLazyKt.m3794viewModels$lambda1(lazy);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = m3794viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) m3794viewModels$lambda1 : null;
                return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            }
        }, function02);
        this.latestListAdapter = LazyKt.lazy(new Function0<LatestTripsListAdapter>() { // from class: com.easytrip.user.ui.fragments.home.HomeFragment$latestListAdapter$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final LatestTripsListAdapter invoke() {
                Context requireContext = HomeFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new LatestTripsListAdapter(requireContext);
            }
        });
    }
}
