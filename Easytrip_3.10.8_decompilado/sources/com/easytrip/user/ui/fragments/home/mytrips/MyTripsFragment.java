package com.easytrip.user.ui.fragments.home.mytrips;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.easytrip.user.R;
import com.easytrip.user.cases.mytrips.MyTripsViewModel;
import com.easytrip.user.cases.mytrips.MyTripsViewModelFactory;
import com.easytrip.user.core.Constants;
import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.core.models.mytrips.AccountPassage;
import com.easytrip.user.core.models.mytrips.MyTripsData;
import com.easytrip.user.core.models.mytrips.MyTripsResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentMyTripsBinding;
import com.easytrip.user.ui.adapter.MyTripsListAdapter;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.easytrip.user.ui.fragments.home.interfaces.IListenerDisputeReasons;
import com.easytrip.user.ui.fragments.home.interfaces.IListenerMyTripsAdapter;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.analytics.ktx.ParametersBuilder;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: MyTripsFragment.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u0014H\u0002J\b\u0010\u0016\u001a\u00020\u0014H\u0002J\u0010\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0012\u0010\u001a\u001a\u00020\u00142\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J$\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u001a\u0010#\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u001e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010%\u001a\u00020\u0014H\u0016J\b\u0010&\u001a\u00020\u0014H\u0002J\u0010\u0010'\u001a\u00020\u00142\u0006\u0010(\u001a\u00020\fH\u0002J\u0010\u0010)\u001a\u00020\u00142\u0006\u0010(\u001a\u00020\fH\u0016J\u0010\u0010*\u001a\u00020\u00142\u0006\u0010(\u001a\u00020\fH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006+"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/mytrips/MyTripsFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "Lcom/easytrip/user/ui/fragments/home/interfaces/IListenerMyTripsAdapter;", "Lcom/easytrip/user/ui/fragments/home/interfaces/IListenerDisputeReasons;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentMyTripsBinding;", "currentPage", "", "lastPage", "listMyTripsAux", "", "Lcom/easytrip/user/core/models/mytrips/AccountPassage;", "myTripsViewModel", "Lcom/easytrip/user/cases/mytrips/MyTripsViewModel;", "getMyTripsViewModel", "()Lcom/easytrip/user/cases/mytrips/MyTripsViewModel;", "myTripsViewModel$delegate", "Lkotlin/Lazy;", "beginLoadingBehavior", "", "endLoadingBehavior", "getMyTripsOfService", "initView", "myTripsData", "Lcom/easytrip/user/core/models/mytrips/MyTripsData;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "reloadScreenMyTrips", "setInitialQueryMyTrips", "showAlertForDisputeReasons", "accountPassage", "tripSelected", "tripSelectedDisputeReason", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class MyTripsFragment extends BaseFragment implements IListenerMyTripsAdapter, IListenerDisputeReasons {
    private FragmentMyTripsBinding _binding;
    private int lastPage;

    /* renamed from: myTripsViewModel$delegate, reason: from kotlin metadata */
    private final Lazy myTripsViewModel;
    private int currentPage = 1;
    private List<AccountPassage> listMyTripsAux = new ArrayList();

    private final MyTripsViewModel getMyTripsViewModel() {
        return (MyTripsViewModel) this.myTripsViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(requireContext());
        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
        ParametersBuilder parametersBuilder = new ParametersBuilder();
        parametersBuilder.param(FirebaseAnalytics.Param.SCREEN_NAME, "Viajes");
        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, parametersBuilder.getZza());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_my_trips, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentMyTripsBinding fragmentMyTripsBinding = (FragmentMyTripsBinding) inflate;
        this._binding = fragmentMyTripsBinding;
        if (fragmentMyTripsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTripsBinding = null;
        }
        View root = fragmentMyTripsBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setInitialQueryMyTrips();
        FragmentMyTripsBinding fragmentMyTripsBinding = this._binding;
        FragmentMyTripsBinding fragmentMyTripsBinding2 = null;
        if (fragmentMyTripsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTripsBinding = null;
        }
        fragmentMyTripsBinding.rvMyTrips.setLayoutManager(new LinearLayoutManager(requireContext()));
        FragmentMyTripsBinding fragmentMyTripsBinding3 = this._binding;
        if (fragmentMyTripsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTripsBinding3 = null;
        }
        fragmentMyTripsBinding3.swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.easytrip.user.ui.fragments.home.mytrips.MyTripsFragment$$ExternalSyntheticLambda0
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                MyTripsFragment.onViewCreated$lambda$1(MyTripsFragment.this);
            }
        });
        getMyTripsOfService();
        getMyTripsViewModel().getMyTripsResource().observe(getViewLifecycleOwner(), new MyTripsFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends MyTripsResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.mytrips.MyTripsFragment$onViewCreated$2

            /* compiled from: MyTripsFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends MyTripsResponse>> event) {
                invoke2((Event<Resource<MyTripsResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<MyTripsResponse>> event) {
                int i;
                MyTripsData data;
                Resource<MyTripsResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    MyTripsFragment myTripsFragment = MyTripsFragment.this;
                    int i2 = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i2 == 1) {
                        i = myTripsFragment.currentPage;
                        if (i <= 1) {
                            myTripsFragment.beginLoadingBehavior();
                            return;
                        }
                        return;
                    }
                    if (i2 == 2) {
                        myTripsFragment.endLoadingBehavior();
                        myTripsFragment.showError(myTripsFragment.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i2 != 3) {
                            return;
                        }
                        myTripsFragment.endLoadingBehavior();
                        MyTripsResponse data2 = contentIfNotHandled.getData();
                        if (data2 == null || (data = data2.getData()) == null) {
                            return;
                        }
                        myTripsFragment.initView(data);
                    }
                }
            }
        }));
        FragmentMyTripsBinding fragmentMyTripsBinding4 = this._binding;
        if (fragmentMyTripsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentMyTripsBinding2 = fragmentMyTripsBinding4;
        }
        fragmentMyTripsBinding2.nsvMyTrips.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: com.easytrip.user.ui.fragments.home.mytrips.MyTripsFragment$$ExternalSyntheticLambda1
            @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
            public final void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
                MyTripsFragment.onViewCreated$lambda$2(MyTripsFragment.this, nestedScrollView, i, i2, i3, i4);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(MyTripsFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.currentPage = 1;
        this$0.listMyTripsAux = new ArrayList();
        this$0.getMyTripsViewModel().getMyTrips("1");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2(MyTripsFragment this$0, NestedScrollView v, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(v, "v");
        if (i2 != v.getChildAt(0).getMeasuredHeight() - v.getMeasuredHeight() || this$0.currentPage == this$0.lastPage) {
            return;
        }
        FragmentMyTripsBinding fragmentMyTripsBinding = this$0._binding;
        if (fragmentMyTripsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTripsBinding = null;
        }
        fragmentMyTripsBinding.loader.setVisibility(0);
        this$0.currentPage++;
        this$0.getMyTripsViewModel().getMyTrips(String.valueOf(this$0.currentPage));
    }

    private final void getMyTripsOfService() {
        this.currentPage = 1;
        this.listMyTripsAux = new ArrayList();
        getMyTripsViewModel().getMyTrips("1");
    }

    @Override // com.easytrip.user.ui.fragments.home.interfaces.IListenerDisputeReasons
    public void reloadScreenMyTrips() {
        getMyTripsOfService();
    }

    private final void setInitialQueryMyTrips() {
        Calendar calendar = Calendar.getInstance();
        if (getMyTripsViewModel().getFrom() == null) {
            getMyTripsViewModel().setFrom(new Date(calendar.getTimeInMillis() - 2592000000L).getTime());
            getMyTripsViewModel().setLastMonthActive(true);
        }
        if (getMyTripsViewModel().getTo() == null) {
            getMyTripsViewModel().setTo(calendar.getTimeInMillis());
            getMyTripsViewModel().setLastMonthActive(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentMyTripsBinding fragmentMyTripsBinding = this._binding;
        FragmentMyTripsBinding fragmentMyTripsBinding2 = null;
        if (fragmentMyTripsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTripsBinding = null;
        }
        fragmentMyTripsBinding.swipeRefreshLayout.setRefreshing(true);
        FragmentMyTripsBinding fragmentMyTripsBinding3 = this._binding;
        if (fragmentMyTripsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTripsBinding3 = null;
        }
        fragmentMyTripsBinding3.btnFilterTrip.setVisibility(4);
        FragmentMyTripsBinding fragmentMyTripsBinding4 = this._binding;
        if (fragmentMyTripsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTripsBinding4 = null;
        }
        fragmentMyTripsBinding4.btnFilterTrip.setEnabled(false);
        FragmentMyTripsBinding fragmentMyTripsBinding5 = this._binding;
        if (fragmentMyTripsBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTripsBinding5 = null;
        }
        fragmentMyTripsBinding5.tvNotTrips.setVisibility(8);
        FragmentMyTripsBinding fragmentMyTripsBinding6 = this._binding;
        if (fragmentMyTripsBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentMyTripsBinding2 = fragmentMyTripsBinding6;
        }
        fragmentMyTripsBinding2.rvMyTrips.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentMyTripsBinding fragmentMyTripsBinding = this._binding;
        FragmentMyTripsBinding fragmentMyTripsBinding2 = null;
        if (fragmentMyTripsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTripsBinding = null;
        }
        fragmentMyTripsBinding.swipeRefreshLayout.setRefreshing(false);
        FragmentMyTripsBinding fragmentMyTripsBinding3 = this._binding;
        if (fragmentMyTripsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTripsBinding3 = null;
        }
        fragmentMyTripsBinding3.btnFilterTrip.setVisibility(0);
        FragmentMyTripsBinding fragmentMyTripsBinding4 = this._binding;
        if (fragmentMyTripsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTripsBinding4 = null;
        }
        fragmentMyTripsBinding4.btnFilterTrip.setEnabled(true);
        FragmentMyTripsBinding fragmentMyTripsBinding5 = this._binding;
        if (fragmentMyTripsBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTripsBinding5 = null;
        }
        fragmentMyTripsBinding5.tvNotTrips.setVisibility(8);
        FragmentMyTripsBinding fragmentMyTripsBinding6 = this._binding;
        if (fragmentMyTripsBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentMyTripsBinding2 = fragmentMyTripsBinding6;
        }
        fragmentMyTripsBinding2.rvMyTrips.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initView(MyTripsData myTripsData) {
        FragmentMyTripsBinding fragmentMyTripsBinding = this._binding;
        FragmentMyTripsBinding fragmentMyTripsBinding2 = null;
        if (fragmentMyTripsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTripsBinding = null;
        }
        fragmentMyTripsBinding.swipeRefreshLayout.setRefreshing(false);
        this.currentPage = myTripsData.getAccountPassageList().getCurrentPage();
        Integer lastPage = myTripsData.getAccountPassageList().getLastPage();
        this.lastPage = lastPage != null ? lastPage.intValue() : 1;
        FragmentMyTripsBinding fragmentMyTripsBinding3 = this._binding;
        if (fragmentMyTripsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTripsBinding3 = null;
        }
        fragmentMyTripsBinding3.btnFilterTrip.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.mytrips.MyTripsFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyTripsFragment.initView$lambda$3(MyTripsFragment.this, view);
            }
        });
        List<AccountPassage> data = myTripsData.getAccountPassageList().getData();
        if (data != null && !data.isEmpty()) {
            FragmentMyTripsBinding fragmentMyTripsBinding4 = this._binding;
            if (fragmentMyTripsBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentMyTripsBinding4 = null;
            }
            fragmentMyTripsBinding4.loader.setVisibility(4);
            FragmentMyTripsBinding fragmentMyTripsBinding5 = this._binding;
            if (fragmentMyTripsBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentMyTripsBinding5 = null;
            }
            fragmentMyTripsBinding5.rvMyTrips.setVisibility(0);
            Iterator<AccountPassage> it = myTripsData.getAccountPassageList().getData().iterator();
            while (it.hasNext()) {
                this.listMyTripsAux.add(it.next());
            }
            FragmentMyTripsBinding fragmentMyTripsBinding6 = this._binding;
            if (fragmentMyTripsBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentMyTripsBinding2 = fragmentMyTripsBinding6;
            }
            RecyclerView recyclerView = fragmentMyTripsBinding2.rvMyTrips;
            List<AccountPassage> list = this.listMyTripsAux;
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            recyclerView.setAdapter(new MyTripsListAdapter(list, requireContext, this));
            return;
        }
        if (getMyTripsViewModel().getLastMonthActive()) {
            FragmentMyTripsBinding fragmentMyTripsBinding7 = this._binding;
            if (fragmentMyTripsBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentMyTripsBinding7 = null;
            }
            fragmentMyTripsBinding7.tvNotTrips.setText(getString(R.string.noViajesRegistrados));
            FragmentMyTripsBinding fragmentMyTripsBinding8 = this._binding;
            if (fragmentMyTripsBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentMyTripsBinding2 = fragmentMyTripsBinding8;
            }
            fragmentMyTripsBinding2.tvNotTrips.setVisibility(0);
            return;
        }
        FragmentMyTripsBinding fragmentMyTripsBinding9 = this._binding;
        if (fragmentMyTripsBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTripsBinding9 = null;
        }
        fragmentMyTripsBinding9.tvNotTrips.setText(getString(R.string.no_trips_registered_period_selected));
        FragmentMyTripsBinding fragmentMyTripsBinding10 = this._binding;
        if (fragmentMyTripsBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentMyTripsBinding2 = fragmentMyTripsBinding10;
        }
        fragmentMyTripsBinding2.tvNotTrips.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$3(MyTripsFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(MyTripsFragmentDirections.INSTANCE.actionNavTripsToFilterTripFragment());
    }

    @Override // com.easytrip.user.ui.fragments.home.interfaces.IListenerMyTripsAdapter
    public void tripSelected(AccountPassage accountPassage) {
        Intrinsics.checkNotNullParameter(accountPassage, "accountPassage");
        safeNav(MyTripsFragmentDirections.INSTANCE.actionNavTripsToSingleMyTripsFragment(accountPassage));
    }

    @Override // com.easytrip.user.ui.fragments.home.interfaces.IListenerMyTripsAdapter
    public void tripSelectedDisputeReason(AccountPassage accountPassage) {
        Intrinsics.checkNotNullParameter(accountPassage, "accountPassage");
        showAlertForDisputeReasons(accountPassage);
    }

    private final void showAlertForDisputeReasons(AccountPassage accountPassage) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(Constants.OBJECT_MY_TRIP, accountPassage);
        DisputeReasonsFragment disputeReasonsFragment = new DisputeReasonsFragment(this);
        disputeReasonsFragment.setArguments(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            disputeReasonsFragment.show(activity.getSupportFragmentManager(), "disputeReasonsFragmentDialog");
        }
    }

    public MyTripsFragment() {
        final MyTripsFragment myTripsFragment = this;
        final Function0 function0 = null;
        this.myTripsViewModel = FragmentViewModelLazyKt.createViewModelLazy(myTripsFragment, Reflection.getOrCreateKotlinClass(MyTripsViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.mytrips.MyTripsFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return Fragment.this.requireActivity().getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.mytrips.MyTripsFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function02 = Function0.this;
                return (function02 == null || (creationExtras = (CreationExtras) function02.invoke()) == null) ? myTripsFragment.requireActivity().getDefaultViewModelCreationExtras() : creationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.mytrips.MyTripsFragment$myTripsViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = MyTripsFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new MyTripsViewModelFactory(new TokenManager(requireContext));
            }
        });
    }
}
