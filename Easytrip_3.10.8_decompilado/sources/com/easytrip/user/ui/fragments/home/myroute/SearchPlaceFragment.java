package com.easytrip.user.ui.fragments.home.myroute;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.fragment.FragmentKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.easytrip.user.R;
import com.easytrip.user.cases.myroute.calculateroute.CalculateRouteStoreRequestViewModel;
import com.easytrip.user.cases.myroute.calculateroute.CalculateRouteStoreRequestViewModelFactory;
import com.easytrip.user.cases.myroute.searchplace.SearchPlaceViewModel;
import com.easytrip.user.cases.myroute.searchplace.SearchPlaceViewModelFactory;
import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.core.models.myroute.searchplace.ItemsDataObject;
import com.easytrip.user.core.models.myroute.searchplace.PositionObject;
import com.easytrip.user.core.models.myroute.searchplace.SearchPlaceData;
import com.easytrip.user.core.models.myroute.searchplace.SearchPlaceResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentSearchPlaceBinding;
import com.easytrip.user.ui.adapter.SearchPlacesAdapter;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.easytrip.user.ui.fragments.home.myroute.listener.IListenerSearchPlacesAdapter;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.analytics.ktx.ParametersBuilder;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: SearchPlaceFragment.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u0014H\u0002J\u0010\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0012\u0010\u0018\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J$\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u001a\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u001c2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0010\u0010#\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0016\u0010$\u001a\u00020\u00142\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00170&H\u0002J\u0010\u0010'\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myroute/SearchPlaceFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "Lcom/easytrip/user/ui/fragments/home/myroute/listener/IListenerSearchPlacesAdapter;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentSearchPlaceBinding;", "calculateRouteStoreRequestViewModel", "Lcom/easytrip/user/cases/myroute/calculateroute/CalculateRouteStoreRequestViewModel;", "getCalculateRouteStoreRequestViewModel", "()Lcom/easytrip/user/cases/myroute/calculateroute/CalculateRouteStoreRequestViewModel;", "calculateRouteStoreRequestViewModel$delegate", "Lkotlin/Lazy;", "searchPlaceViewModel", "Lcom/easytrip/user/cases/myroute/searchplace/SearchPlaceViewModel;", "getSearchPlaceViewModel", "()Lcom/easytrip/user/cases/myroute/searchplace/SearchPlaceViewModel;", "searchPlaceViewModel$delegate", "searchType", "", "beginLoadingBehavior", "", "endLoadingBehavior", "itemSelected", "Lcom/easytrip/user/core/models/myroute/searchplace/ItemsDataObject;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "setDataInViewModelCalculateRoute", "showDataInfragment", "listItems", "", "validationDirectionOrigenOrdestiny", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class SearchPlaceFragment extends BaseFragment implements IListenerSearchPlacesAdapter {
    private FragmentSearchPlaceBinding _binding;

    /* renamed from: calculateRouteStoreRequestViewModel$delegate, reason: from kotlin metadata */
    private final Lazy calculateRouteStoreRequestViewModel;

    /* renamed from: searchPlaceViewModel$delegate, reason: from kotlin metadata */
    private final Lazy searchPlaceViewModel;
    private String searchType;

    private final SearchPlaceViewModel getSearchPlaceViewModel() {
        return (SearchPlaceViewModel) this.searchPlaceViewModel.getValue();
    }

    private final CalculateRouteStoreRequestViewModel getCalculateRouteStoreRequestViewModel() {
        return (CalculateRouteStoreRequestViewModel) this.calculateRouteStoreRequestViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(requireContext());
        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
        ParametersBuilder parametersBuilder = new ParametersBuilder();
        parametersBuilder.param(FirebaseAnalytics.Param.SCREEN_NAME, "Search Place");
        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, parametersBuilder.getZza());
        this.searchType = (String) requireArguments().get("searchType");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_search_place, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentSearchPlaceBinding fragmentSearchPlaceBinding = (FragmentSearchPlaceBinding) inflate;
        this._binding = fragmentSearchPlaceBinding;
        FragmentSearchPlaceBinding fragmentSearchPlaceBinding2 = null;
        if (fragmentSearchPlaceBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSearchPlaceBinding = null;
        }
        fragmentSearchPlaceBinding.setLifecycleOwner(this);
        FragmentSearchPlaceBinding fragmentSearchPlaceBinding3 = this._binding;
        if (fragmentSearchPlaceBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSearchPlaceBinding3 = null;
        }
        fragmentSearchPlaceBinding3.setViewModel(getSearchPlaceViewModel());
        FragmentSearchPlaceBinding fragmentSearchPlaceBinding4 = this._binding;
        if (fragmentSearchPlaceBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentSearchPlaceBinding2 = fragmentSearchPlaceBinding4;
        }
        View root = fragmentSearchPlaceBinding2.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        String str = this.searchType;
        if (str == null) {
            str = "";
        }
        validationDirectionOrigenOrdestiny(str);
        FragmentSearchPlaceBinding fragmentSearchPlaceBinding = this._binding;
        FragmentSearchPlaceBinding fragmentSearchPlaceBinding2 = null;
        if (fragmentSearchPlaceBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSearchPlaceBinding = null;
        }
        fragmentSearchPlaceBinding.rvSearchPlacesResult.setLayoutManager(new LinearLayoutManager(requireContext()));
        FragmentSearchPlaceBinding fragmentSearchPlaceBinding3 = this._binding;
        if (fragmentSearchPlaceBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentSearchPlaceBinding2 = fragmentSearchPlaceBinding3;
        }
        fragmentSearchPlaceBinding2.tietSelectDirection.setText("");
        getSearchPlaceViewModel().getSearchPlaceResource().observe(getViewLifecycleOwner(), new SearchPlaceFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends SearchPlaceResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myroute.SearchPlaceFragment$onViewCreated$1

            /* compiled from: SearchPlaceFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends SearchPlaceResponse>> event) {
                invoke2((Event<Resource<SearchPlaceResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<SearchPlaceResponse>> event) {
                SearchPlaceData data;
                List<ItemsDataObject> items;
                Resource<SearchPlaceResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    SearchPlaceFragment searchPlaceFragment = SearchPlaceFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        searchPlaceFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        searchPlaceFragment.endLoadingBehavior();
                        searchPlaceFragment.showError(searchPlaceFragment.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3) {
                            return;
                        }
                        searchPlaceFragment.endLoadingBehavior();
                        SearchPlaceResponse data2 = contentIfNotHandled.getData();
                        if (data2 == null || (data = data2.getData()) == null || (items = data.getItems()) == null) {
                            return;
                        }
                        searchPlaceFragment.showDataInfragment(items);
                    }
                }
            }
        }));
    }

    private final void validationDirectionOrigenOrdestiny(String searchType) {
        FragmentSearchPlaceBinding fragmentSearchPlaceBinding = null;
        if (Intrinsics.areEqual(searchType, getString(R.string.direccionOrigen))) {
            FragmentSearchPlaceBinding fragmentSearchPlaceBinding2 = this._binding;
            if (fragmentSearchPlaceBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentSearchPlaceBinding = fragmentSearchPlaceBinding2;
            }
            fragmentSearchPlaceBinding.tietSelectDirection.setHint(getString(R.string.selectOrigen));
            return;
        }
        if (Intrinsics.areEqual(searchType, getString(R.string.direccionDestino))) {
            FragmentSearchPlaceBinding fragmentSearchPlaceBinding3 = this._binding;
            if (fragmentSearchPlaceBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentSearchPlaceBinding = fragmentSearchPlaceBinding3;
            }
            fragmentSearchPlaceBinding.tietSelectDirection.setHint(getString(R.string.selectDestino));
            return;
        }
        FragmentSearchPlaceBinding fragmentSearchPlaceBinding4 = this._binding;
        if (fragmentSearchPlaceBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentSearchPlaceBinding = fragmentSearchPlaceBinding4;
        }
        fragmentSearchPlaceBinding.tietSelectDirection.setHint("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showDataInfragment(List<ItemsDataObject> listItems) {
        FragmentSearchPlaceBinding fragmentSearchPlaceBinding = this._binding;
        if (fragmentSearchPlaceBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSearchPlaceBinding = null;
        }
        RecyclerView recyclerView = fragmentSearchPlaceBinding.rvSearchPlacesResult;
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        recyclerView.setAdapter(new SearchPlacesAdapter(listItems, requireContext, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentSearchPlaceBinding fragmentSearchPlaceBinding = this._binding;
        if (fragmentSearchPlaceBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSearchPlaceBinding = null;
        }
        fragmentSearchPlaceBinding.loader.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentSearchPlaceBinding fragmentSearchPlaceBinding = this._binding;
        if (fragmentSearchPlaceBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSearchPlaceBinding = null;
        }
        fragmentSearchPlaceBinding.loader.setVisibility(0);
    }

    @Override // com.easytrip.user.ui.fragments.home.myroute.listener.IListenerSearchPlacesAdapter
    public void itemSelected(ItemsDataObject itemSelected) {
        Intrinsics.checkNotNullParameter(itemSelected, "itemSelected");
        setDataInViewModelCalculateRoute(itemSelected);
        FragmentKt.findNavController(this).popBackStack();
    }

    private final void setDataInViewModelCalculateRoute(ItemsDataObject itemSelected) {
        if (Intrinsics.areEqual(this.searchType, getString(R.string.direccionOrigen))) {
            CalculateRouteStoreRequestViewModel calculateRouteStoreRequestViewModel = getCalculateRouteStoreRequestViewModel();
            String title = itemSelected.getTitle();
            calculateRouteStoreRequestViewModel.setTitleSearchPlaceStart(title != null ? title : "");
            CalculateRouteStoreRequestViewModel calculateRouteStoreRequestViewModel2 = getCalculateRouteStoreRequestViewModel();
            PositionObject position = itemSelected.getPosition();
            calculateRouteStoreRequestViewModel2.setStartX(String.valueOf(position != null ? position.getLat() : null));
            CalculateRouteStoreRequestViewModel calculateRouteStoreRequestViewModel3 = getCalculateRouteStoreRequestViewModel();
            PositionObject position2 = itemSelected.getPosition();
            calculateRouteStoreRequestViewModel3.setStartY(String.valueOf(position2 != null ? position2.getLng() : null));
            return;
        }
        if (Intrinsics.areEqual(this.searchType, getString(R.string.direccionDestino))) {
            CalculateRouteStoreRequestViewModel calculateRouteStoreRequestViewModel4 = getCalculateRouteStoreRequestViewModel();
            String title2 = itemSelected.getTitle();
            calculateRouteStoreRequestViewModel4.setTitleSearchPlaceEnd(title2 != null ? title2 : "");
            CalculateRouteStoreRequestViewModel calculateRouteStoreRequestViewModel5 = getCalculateRouteStoreRequestViewModel();
            PositionObject position3 = itemSelected.getPosition();
            calculateRouteStoreRequestViewModel5.setEndX(String.valueOf(position3 != null ? position3.getLat() : null));
            CalculateRouteStoreRequestViewModel calculateRouteStoreRequestViewModel6 = getCalculateRouteStoreRequestViewModel();
            PositionObject position4 = itemSelected.getPosition();
            calculateRouteStoreRequestViewModel6.setEndY(String.valueOf(position4 != null ? position4.getLng() : null));
        }
    }

    public SearchPlaceFragment() {
        final SearchPlaceFragment searchPlaceFragment = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myroute.SearchPlaceFragment$searchPlaceViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = SearchPlaceFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new SearchPlaceViewModelFactory(new TokenManager(requireContext));
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myroute.SearchPlaceFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myroute.SearchPlaceFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        final Function0 function03 = null;
        this.searchPlaceViewModel = FragmentViewModelLazyKt.createViewModelLazy(searchPlaceFragment, Reflection.getOrCreateKotlinClass(SearchPlaceViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myroute.SearchPlaceFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myroute.SearchPlaceFragment$special$$inlined$viewModels$default$4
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
        }, function0);
        this.calculateRouteStoreRequestViewModel = FragmentViewModelLazyKt.createViewModelLazy(searchPlaceFragment, Reflection.getOrCreateKotlinClass(CalculateRouteStoreRequestViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myroute.SearchPlaceFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return Fragment.this.requireActivity().getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myroute.SearchPlaceFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function04 = Function0.this;
                return (function04 == null || (creationExtras = (CreationExtras) function04.invoke()) == null) ? searchPlaceFragment.requireActivity().getDefaultViewModelCreationExtras() : creationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myroute.SearchPlaceFragment$calculateRouteStoreRequestViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = SearchPlaceFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new CalculateRouteStoreRequestViewModelFactory(new TokenManager(requireContext));
            }
        });
    }
}
