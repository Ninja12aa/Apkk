package com.easytrip.user.ui.fragments.home.myTags.activeNewTag;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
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
import com.easytrip.user.R;
import com.easytrip.user.cases.activeNewTag.ActiveNewTagFormState;
import com.easytrip.user.cases.activeNewTag.ActiveNewTagViewModel;
import com.easytrip.user.cases.activeNewTag.ActiveNewTagViewModelFactory;
import com.easytrip.user.cases.activeNewTag.CategoriesCarViewModel;
import com.easytrip.user.cases.activeNewTag.CategoriesCarViewModelFactory;
import com.easytrip.user.cases.carsModels.CarsModelsViewModel;
import com.easytrip.user.cases.carsModels.CarsModelsViewModelFactory;
import com.easytrip.user.core.data.ReviewAppManager;
import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.core.models.ActiveNewTagResponse;
import com.easytrip.user.core.models.CarModel;
import com.easytrip.user.core.models.tags.CategoriesCarResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentActiveNewTagBinding;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.tasks.OnCanceledListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.analytics.ktx.ParametersBuilder;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.codescanner.GmsBarcodeScanner;
import com.google.mlkit.vision.codescanner.GmsBarcodeScannerOptions;
import com.google.mlkit.vision.codescanner.GmsBarcodeScanning;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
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

/* compiled from: ActiveNewTagFragment.kt */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u001b\u001a\u00020\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u001cH\u0002J\u0016\u0010\u001e\u001a\u00020\u001c2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000e0 H\u0002J\u0016\u0010!\u001a\u00020\u001c2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0 H\u0002J\u001c\u0010$\u001a\u00020\u001c2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0&H\u0002J\b\u0010'\u001a\u00020\u001cH\u0002J\u0012\u0010(\u001a\u00020\u001c2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\u0012\u0010+\u001a\u00020\u001c2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J&\u0010.\u001a\u0004\u0018\u00010*2\u0006\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u0001022\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\b\u00103\u001a\u00020\u001cH\u0016J\u001a\u00104\u001a\u00020\u001c2\u0006\u00105\u001a\u00020*2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\b\u00106\u001a\u00020\u001cH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u000b\u001a\u0004\b\u0018\u0010\u0019¨\u00067"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myTags/activeNewTag/ActiveNewTagFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "Landroid/view/View$OnClickListener;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentActiveNewTagBinding;", "activeNewTagViewModel", "Lcom/easytrip/user/cases/activeNewTag/ActiveNewTagViewModel;", "getActiveNewTagViewModel", "()Lcom/easytrip/user/cases/activeNewTag/ActiveNewTagViewModel;", "activeNewTagViewModel$delegate", "Lkotlin/Lazy;", "arrayAdapterModels", "Landroid/widget/ArrayAdapter;", "", "auxFetchCarsModels", "", "cardsModelViewModel", "Lcom/easytrip/user/cases/carsModels/CarsModelsViewModel;", "getCardsModelViewModel", "()Lcom/easytrip/user/cases/carsModels/CarsModelsViewModel;", "cardsModelViewModel$delegate", "categoriesCarViewModel", "Lcom/easytrip/user/cases/activeNewTag/CategoriesCarViewModel;", "getCategoriesCarViewModel", "()Lcom/easytrip/user/cases/activeNewTag/CategoriesCarViewModel;", "categoriesCarViewModel$delegate", "beginLoadingBehavior", "", "endLoadingBehavior", "initModelSpinner", "models", "", "initSpinner", "carsModels", "Lcom/easytrip/user/core/models/CarModel;", "initSpinnerCategoriseCar", "categoriesCar", "", "initView", "onClick", "p0", "Landroid/view/View;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onResume", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "startCameraGoogle", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ActiveNewTagFragment extends BaseFragment implements View.OnClickListener {
    private FragmentActiveNewTagBinding _binding;

    /* renamed from: activeNewTagViewModel$delegate, reason: from kotlin metadata */
    private final Lazy activeNewTagViewModel;
    private ArrayAdapter<String> arrayAdapterModels;
    private int auxFetchCarsModels;

    /* renamed from: cardsModelViewModel$delegate, reason: from kotlin metadata */
    private final Lazy cardsModelViewModel;

    /* renamed from: categoriesCarViewModel$delegate, reason: from kotlin metadata */
    private final Lazy categoriesCarViewModel;

    private final ActiveNewTagViewModel getActiveNewTagViewModel() {
        return (ActiveNewTagViewModel) this.activeNewTagViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CarsModelsViewModel getCardsModelViewModel() {
        return (CarsModelsViewModel) this.cardsModelViewModel.getValue();
    }

    private final CategoriesCarViewModel getCategoriesCarViewModel() {
        return (CategoriesCarViewModel) this.categoriesCarViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(requireContext());
        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
        ParametersBuilder parametersBuilder = new ParametersBuilder();
        parametersBuilder.param(FirebaseAnalytics.Param.SCREEN_NAME, "Asignar nuevo tag");
        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, parametersBuilder.getZza());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_active_new_tag, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding = (FragmentActiveNewTagBinding) inflate;
        this._binding = fragmentActiveNewTagBinding;
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding2 = null;
        if (fragmentActiveNewTagBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentActiveNewTagBinding = null;
        }
        fragmentActiveNewTagBinding.setLifecycleOwner(this);
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding3 = this._binding;
        if (fragmentActiveNewTagBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentActiveNewTagBinding3 = null;
        }
        fragmentActiveNewTagBinding3.setViewModel(getActiveNewTagViewModel());
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding4 = this._binding;
        if (fragmentActiveNewTagBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentActiveNewTagBinding2 = fragmentActiveNewTagBinding4;
        }
        return fragmentActiveNewTagBinding2.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initView();
        getActiveNewTagViewModel().getActiveNewTagForm().observe(getViewLifecycleOwner(), new ActiveNewTagFragment$sam$androidx_lifecycle_Observer$0(new Function1<ActiveNewTagFormState, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.activeNewTag.ActiveNewTagFragment$onViewCreated$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ActiveNewTagFormState activeNewTagFormState) {
                invoke2(activeNewTagFormState);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ActiveNewTagFormState activeNewTagFormState) {
                FragmentActiveNewTagBinding fragmentActiveNewTagBinding;
                FragmentActiveNewTagBinding fragmentActiveNewTagBinding2;
                FragmentActiveNewTagBinding fragmentActiveNewTagBinding3;
                fragmentActiveNewTagBinding = ActiveNewTagFragment.this._binding;
                FragmentActiveNewTagBinding fragmentActiveNewTagBinding4 = null;
                if (fragmentActiveNewTagBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentActiveNewTagBinding = null;
                }
                fragmentActiveNewTagBinding.btnContinue.setEnabled(activeNewTagFormState.isDataValid());
                if (activeNewTagFormState.getTagPanError() != null) {
                    fragmentActiveNewTagBinding3 = ActiveNewTagFragment.this._binding;
                    if (fragmentActiveNewTagBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentActiveNewTagBinding4 = fragmentActiveNewTagBinding3;
                    }
                    fragmentActiveNewTagBinding4.tagPanInput.setError(ActiveNewTagFragment.this.getString(activeNewTagFormState.getTagPanError().intValue()));
                    return;
                }
                if (activeNewTagFormState.getVehicleAliasError() != null) {
                    fragmentActiveNewTagBinding2 = ActiveNewTagFragment.this._binding;
                    if (fragmentActiveNewTagBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentActiveNewTagBinding4 = fragmentActiveNewTagBinding2;
                    }
                    fragmentActiveNewTagBinding4.vehicleAliasInput.setError(ActiveNewTagFragment.this.getString(activeNewTagFormState.getVehicleAliasError().intValue()));
                }
            }
        }));
        getCategoriesCarViewModel().getCategoriesCarResource().observe(getViewLifecycleOwner(), new ActiveNewTagFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends CategoriesCarResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.activeNewTag.ActiveNewTagFragment$onViewCreated$2

            /* compiled from: ActiveNewTagFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends CategoriesCarResponse>> event) {
                invoke2((Event<Resource<CategoriesCarResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<CategoriesCarResponse>> event) {
                CategoriesCarResponse data;
                Map<String, String> data2;
                CarsModelsViewModel cardsModelViewModel;
                Resource<CategoriesCarResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    ActiveNewTagFragment activeNewTagFragment = ActiveNewTagFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        activeNewTagFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        activeNewTagFragment.endLoadingBehavior();
                        activeNewTagFragment.showError(activeNewTagFragment.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3 || (data = contentIfNotHandled.getData()) == null || (data2 = data.getData()) == null) {
                            return;
                        }
                        activeNewTagFragment.initSpinnerCategoriseCar(data2);
                        cardsModelViewModel = activeNewTagFragment.getCardsModelViewModel();
                        cardsModelViewModel.getCarsModels();
                    }
                }
            }
        }));
        getCardsModelViewModel().getCarsModelsResource().observe(getViewLifecycleOwner(), new ActiveNewTagFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends List<? extends CarModel>>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.activeNewTag.ActiveNewTagFragment$onViewCreated$3

            /* compiled from: ActiveNewTagFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends List<? extends CarModel>>> event) {
                invoke2((Event<? extends Resource<? extends List<CarModel>>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<? extends Resource<? extends List<CarModel>>> event) {
                Resource<? extends List<CarModel>> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    ActiveNewTagFragment activeNewTagFragment = ActiveNewTagFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        activeNewTagFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        activeNewTagFragment.endLoadingBehavior();
                        activeNewTagFragment.showError(activeNewTagFragment.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3) {
                            return;
                        }
                        activeNewTagFragment.endLoadingBehavior();
                        List<CarModel> data = contentIfNotHandled.getData();
                        if (data != null) {
                            activeNewTagFragment.initSpinner(data);
                        }
                    }
                }
            }
        }));
        getActiveNewTagViewModel().getActiveNewTagResource().observe(getViewLifecycleOwner(), new ActiveNewTagFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends ActiveNewTagResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.activeNewTag.ActiveNewTagFragment$onViewCreated$4

            /* compiled from: ActiveNewTagFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends ActiveNewTagResponse>> event) {
                invoke2((Event<Resource<ActiveNewTagResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<ActiveNewTagResponse>> event) {
                Resource<ActiveNewTagResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    ActiveNewTagFragment activeNewTagFragment = ActiveNewTagFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        activeNewTagFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        activeNewTagFragment.endLoadingBehavior();
                        activeNewTagFragment.showError(activeNewTagFragment.getErrorMessageFromResource(contentIfNotHandled));
                        return;
                    }
                    if (i != 3) {
                        return;
                    }
                    activeNewTagFragment.endLoadingBehavior();
                    ActiveNewTagResponse data = contentIfNotHandled.getData();
                    if (data != null) {
                        String message = data.getMessage();
                        if (message == null) {
                            message = activeNewTagFragment.getString(R.string.message_active_new_tag);
                            Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
                        }
                        activeNewTagFragment.showSuccess(message);
                        activeNewTagFragment.safeNav(ActiveNewTagFragmentDirections.INSTANCE.actionActiveNewTagFragmentToNavTags());
                        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(activeNewTagFragment.requireContext());
                        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
                        ParametersBuilder parametersBuilder = new ParametersBuilder();
                        parametersBuilder.param("tag_assigned", "Se Asignó Tag nuevo");
                        firebaseAnalytics.logEvent("tag_assigned", parametersBuilder.getZza());
                    }
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initSpinnerCategoriseCar(Map<String, String> categoriesCar) {
        ArrayAdapter arrayAdapter = new ArrayAdapter(requireContext(), R.layout.support_simple_spinner_dropdown_item, CollectionsKt.toList(categoriesCar.values()));
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding = this._binding;
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding2 = null;
        if (fragmentActiveNewTagBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentActiveNewTagBinding = null;
        }
        fragmentActiveNewTagBinding.categoryCarAutocompleteTextview.setAdapter(arrayAdapter);
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding3 = this._binding;
        if (fragmentActiveNewTagBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentActiveNewTagBinding2 = fragmentActiveNewTagBinding3;
        }
        fragmentActiveNewTagBinding2.categoryCarAutocompleteTextview.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.activeNewTag.ActiveNewTagFragment$$ExternalSyntheticLambda6
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                ActiveNewTagFragment.initSpinnerCategoriseCar$lambda$1(ActiveNewTagFragment.this, adapterView, view, i, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSpinnerCategoriseCar$lambda$1(ActiveNewTagFragment this$0, AdapterView adapterView, View view, int i, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getActiveNewTagViewModel().setCategoryCar(this$0.getCategoriesCarViewModel().getCategoriesCarKeysListList().get(i));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View p0) {
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding = null;
        Integer valueOf = p0 != null ? Integer.valueOf(p0.getId()) : null;
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding2 = this._binding;
        if (fragmentActiveNewTagBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentActiveNewTagBinding = fragmentActiveNewTagBinding2;
        }
        int id = fragmentActiveNewTagBinding.ivCaptureBarCode.getId();
        if (valueOf != null && valueOf.intValue() == id) {
            startCameraGoogle();
        }
    }

    private final void startCameraGoogle() {
        GmsBarcodeScannerOptions build = new GmsBarcodeScannerOptions.Builder().setBarcodeFormats(1, new int[0]).enableAutoZoom().build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        GmsBarcodeScanner client = GmsBarcodeScanning.getClient(requireContext(), build);
        Intrinsics.checkNotNullExpressionValue(client, "getClient(...)");
        Task<Barcode> startScan = client.startScan();
        final Function1<Barcode, Unit> function1 = new Function1<Barcode, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.activeNewTag.ActiveNewTagFragment$startCameraGoogle$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Barcode barcode) {
                invoke2(barcode);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Barcode barcode) {
                FragmentActiveNewTagBinding fragmentActiveNewTagBinding;
                fragmentActiveNewTagBinding = ActiveNewTagFragment.this._binding;
                if (fragmentActiveNewTagBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentActiveNewTagBinding = null;
                }
                fragmentActiveNewTagBinding.tagPanInput.setText(barcode.getDisplayValue());
            }
        };
        startScan.addOnSuccessListener(new OnSuccessListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.activeNewTag.ActiveNewTagFragment$$ExternalSyntheticLambda3
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                ActiveNewTagFragment.startCameraGoogle$lambda$2(Function1.this, obj);
            }
        }).addOnCanceledListener(new OnCanceledListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.activeNewTag.ActiveNewTagFragment$$ExternalSyntheticLambda4
            @Override // com.google.android.gms.tasks.OnCanceledListener
            public final void onCanceled() {
                ActiveNewTagFragment.startCameraGoogle$lambda$3(ActiveNewTagFragment.this);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.activeNewTag.ActiveNewTagFragment$$ExternalSyntheticLambda5
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                ActiveNewTagFragment.startCameraGoogle$lambda$4(ActiveNewTagFragment.this, exc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startCameraGoogle$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startCameraGoogle$lambda$3(ActiveNewTagFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String string = this$0.getString(R.string.message_error_bar_code);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this$0.showError(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startCameraGoogle$lambda$4(ActiveNewTagFragment this$0, Exception e) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(e, "e");
        String string = this$0.getString(R.string.message_error_bar_code);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this$0.showError(string);
    }

    private final void initView() {
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding = this._binding;
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding2 = null;
        if (fragmentActiveNewTagBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentActiveNewTagBinding = null;
        }
        fragmentActiveNewTagBinding.ivCaptureBarCode.setOnClickListener(this);
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding3 = this._binding;
        if (fragmentActiveNewTagBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentActiveNewTagBinding3 = null;
        }
        fragmentActiveNewTagBinding3.helpTag.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.activeNewTag.ActiveNewTagFragment$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActiveNewTagFragment.initView$lambda$5(ActiveNewTagFragment.this, view);
            }
        });
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding4 = this._binding;
        if (fragmentActiveNewTagBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentActiveNewTagBinding4 = null;
        }
        fragmentActiveNewTagBinding4.helpAlias.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.activeNewTag.ActiveNewTagFragment$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActiveNewTagFragment.initView$lambda$6(ActiveNewTagFragment.this, view);
            }
        });
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding5 = this._binding;
        if (fragmentActiveNewTagBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentActiveNewTagBinding5 = null;
        }
        fragmentActiveNewTagBinding5.btnContinue.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.activeNewTag.ActiveNewTagFragment$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActiveNewTagFragment.initView$lambda$7(ActiveNewTagFragment.this, view);
            }
        });
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding6 = this._binding;
        if (fragmentActiveNewTagBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentActiveNewTagBinding2 = fragmentActiveNewTagBinding6;
        }
        fragmentActiveNewTagBinding2.btnBack.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.activeNewTag.ActiveNewTagFragment$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActiveNewTagFragment.initView$lambda$8(ActiveNewTagFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$5(ActiveNewTagFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showBottomSheetTagNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$6(ActiveNewTagFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showBottomSheetTagAlias();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$7(ActiveNewTagFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getActiveNewTagViewModel().activeNewTag();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$8(ActiveNewTagFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentKt.findNavController(this$0).popBackStack();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.auxFetchCarsModels == 0) {
            getCategoriesCarViewModel().getCategoriesCar();
            this.auxFetchCarsModels++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initSpinner(List<CarModel> carsModels) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("");
        List<CarModel> list = carsModels;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(((CarModel) it.next()).getModel());
        }
        arrayList.addAll(arrayList2);
        final ArrayList arrayList3 = new ArrayList();
        arrayList3.add(CollectionsKt.mutableListOf(""));
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (CarModel carModel : list) {
            List mutableListOf = CollectionsKt.mutableListOf("");
            mutableListOf.addAll(carModel.getVersions());
            arrayList4.add(mutableListOf);
        }
        arrayList3.addAll(arrayList4);
        ArrayAdapter arrayAdapter = new ArrayAdapter(requireContext(), R.layout.support_simple_spinner_dropdown_item, arrayList);
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding = this._binding;
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding2 = null;
        if (fragmentActiveNewTagBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentActiveNewTagBinding = null;
        }
        fragmentActiveNewTagBinding.brandAutocompleteTextview.setAdapter(arrayAdapter);
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding3 = this._binding;
        if (fragmentActiveNewTagBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentActiveNewTagBinding3 = null;
        }
        fragmentActiveNewTagBinding3.brandAutocompleteTextview.setText((CharSequence) "", false);
        getActiveNewTagViewModel().activeNewTagFormDataInvalid();
        getActiveNewTagViewModel().setVehicleMake(null);
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding4 = this._binding;
        if (fragmentActiveNewTagBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentActiveNewTagBinding2 = fragmentActiveNewTagBinding4;
        }
        fragmentActiveNewTagBinding2.brandAutocompleteTextview.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.activeNewTag.ActiveNewTagFragment$$ExternalSyntheticLambda1
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                ActiveNewTagFragment.initSpinner$lambda$11(ActiveNewTagFragment.this, arrayList3, adapterView, view, i, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSpinner$lambda$11(ActiveNewTagFragment this$0, List optionsSpinnerModels, AdapterView adapterView, View view, int i, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(optionsSpinnerModels, "$optionsSpinnerModels");
        this$0.getActiveNewTagViewModel().setVehicleMake(String.valueOf(adapterView != null ? adapterView.getItemAtPosition(i) : null));
        if (optionsSpinnerModels.isEmpty()) {
            return;
        }
        this$0.initModelSpinner((List) optionsSpinnerModels.get(i));
    }

    private final void initModelSpinner(List<String> models) {
        ArrayAdapter<String> arrayAdapter = this.arrayAdapterModels;
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding = null;
        if (arrayAdapter != null) {
            if (arrayAdapter != null) {
                arrayAdapter.clear();
            }
            ArrayAdapter<String> arrayAdapter2 = this.arrayAdapterModels;
            if (arrayAdapter2 != null) {
                arrayAdapter2.addAll(models);
            }
            ArrayAdapter<String> arrayAdapter3 = this.arrayAdapterModels;
            if (arrayAdapter3 != null) {
                arrayAdapter3.notifyDataSetChanged();
            }
            FragmentActiveNewTagBinding fragmentActiveNewTagBinding2 = this._binding;
            if (fragmentActiveNewTagBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentActiveNewTagBinding2 = null;
            }
            fragmentActiveNewTagBinding2.modelAutocompleteTextview.setText((CharSequence) models.get(0), false);
            FragmentActiveNewTagBinding fragmentActiveNewTagBinding3 = this._binding;
            if (fragmentActiveNewTagBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentActiveNewTagBinding = fragmentActiveNewTagBinding3;
            }
            fragmentActiveNewTagBinding.modelAutocompleteTextview.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.activeNewTag.ActiveNewTagFragment$$ExternalSyntheticLambda0
                @Override // android.widget.AdapterView.OnItemClickListener
                public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                    ActiveNewTagFragment.initModelSpinner$lambda$12(ActiveNewTagFragment.this, adapterView, view, i, j);
                }
            });
            return;
        }
        this.arrayAdapterModels = new ArrayAdapter<>(requireContext(), R.layout.support_simple_spinner_dropdown_item, new ArrayList(models));
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding4 = this._binding;
        if (fragmentActiveNewTagBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentActiveNewTagBinding4 = null;
        }
        fragmentActiveNewTagBinding4.modelAutocompleteTextview.setAdapter(this.arrayAdapterModels);
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding5 = this._binding;
        if (fragmentActiveNewTagBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentActiveNewTagBinding5 = null;
        }
        fragmentActiveNewTagBinding5.modelAutocompleteTextview.setText((CharSequence) models.get(0), false);
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding6 = this._binding;
        if (fragmentActiveNewTagBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentActiveNewTagBinding = fragmentActiveNewTagBinding6;
        }
        fragmentActiveNewTagBinding.modelAutocompleteTextview.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.activeNewTag.ActiveNewTagFragment$$ExternalSyntheticLambda2
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                ActiveNewTagFragment.initModelSpinner$lambda$13(ActiveNewTagFragment.this, adapterView, view, i, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initModelSpinner$lambda$12(ActiveNewTagFragment this$0, AdapterView adapterView, View view, int i, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getActiveNewTagViewModel().setVehicleModel(String.valueOf(adapterView != null ? adapterView.getItemAtPosition(i) : null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initModelSpinner$lambda$13(ActiveNewTagFragment this$0, AdapterView adapterView, View view, int i, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getActiveNewTagViewModel().setVehicleModel(String.valueOf(adapterView != null ? adapterView.getItemAtPosition(i) : null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding = this._binding;
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding2 = null;
        if (fragmentActiveNewTagBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentActiveNewTagBinding = null;
        }
        fragmentActiveNewTagBinding.loader.setVisibility(8);
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding3 = this._binding;
        if (fragmentActiveNewTagBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentActiveNewTagBinding3 = null;
        }
        fragmentActiveNewTagBinding3.btnContinue.setEnabled(true);
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding4 = this._binding;
        if (fragmentActiveNewTagBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentActiveNewTagBinding4 = null;
        }
        fragmentActiveNewTagBinding4.btnContinue.setVisibility(0);
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding5 = this._binding;
        if (fragmentActiveNewTagBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentActiveNewTagBinding5 = null;
        }
        fragmentActiveNewTagBinding5.btnBack.setEnabled(true);
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding6 = this._binding;
        if (fragmentActiveNewTagBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentActiveNewTagBinding6 = null;
        }
        fragmentActiveNewTagBinding6.btnBack.setVisibility(0);
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding7 = this._binding;
        if (fragmentActiveNewTagBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentActiveNewTagBinding7 = null;
        }
        fragmentActiveNewTagBinding7.brandAutocompleteTextview.setEnabled(true);
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding8 = this._binding;
        if (fragmentActiveNewTagBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentActiveNewTagBinding2 = fragmentActiveNewTagBinding8;
        }
        fragmentActiveNewTagBinding2.modelAutocompleteTextview.setEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding = this._binding;
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding2 = null;
        if (fragmentActiveNewTagBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentActiveNewTagBinding = null;
        }
        fragmentActiveNewTagBinding.loader.setVisibility(0);
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding3 = this._binding;
        if (fragmentActiveNewTagBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentActiveNewTagBinding3 = null;
        }
        fragmentActiveNewTagBinding3.btnContinue.setEnabled(false);
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding4 = this._binding;
        if (fragmentActiveNewTagBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentActiveNewTagBinding4 = null;
        }
        fragmentActiveNewTagBinding4.btnContinue.setVisibility(4);
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding5 = this._binding;
        if (fragmentActiveNewTagBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentActiveNewTagBinding5 = null;
        }
        fragmentActiveNewTagBinding5.btnBack.setEnabled(false);
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding6 = this._binding;
        if (fragmentActiveNewTagBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentActiveNewTagBinding6 = null;
        }
        fragmentActiveNewTagBinding6.btnBack.setVisibility(4);
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding7 = this._binding;
        if (fragmentActiveNewTagBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentActiveNewTagBinding7 = null;
        }
        fragmentActiveNewTagBinding7.brandAutocompleteTextview.setEnabled(false);
        FragmentActiveNewTagBinding fragmentActiveNewTagBinding8 = this._binding;
        if (fragmentActiveNewTagBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentActiveNewTagBinding2 = fragmentActiveNewTagBinding8;
        }
        fragmentActiveNewTagBinding2.modelAutocompleteTextview.setEnabled(false);
    }

    public ActiveNewTagFragment() {
        final ActiveNewTagFragment activeNewTagFragment = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myTags.activeNewTag.ActiveNewTagFragment$activeNewTagViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = ActiveNewTagFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                TokenManager tokenManager = new TokenManager(requireContext);
                Context requireContext2 = ActiveNewTagFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext2, "requireContext(...)");
                return new ActiveNewTagViewModelFactory(tokenManager, new ReviewAppManager(requireContext2));
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myTags.activeNewTag.ActiveNewTagFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myTags.activeNewTag.ActiveNewTagFragment$special$$inlined$viewModels$default$2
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
        this.activeNewTagViewModel = FragmentViewModelLazyKt.createViewModelLazy(activeNewTagFragment, Reflection.getOrCreateKotlinClass(ActiveNewTagViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myTags.activeNewTag.ActiveNewTagFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myTags.activeNewTag.ActiveNewTagFragment$special$$inlined$viewModels$default$4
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
        Function0<ViewModelProvider.Factory> function04 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myTags.activeNewTag.ActiveNewTagFragment$cardsModelViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = ActiveNewTagFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new CarsModelsViewModelFactory(new TokenManager(requireContext));
            }
        };
        final Function0<Fragment> function05 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myTags.activeNewTag.ActiveNewTagFragment$special$$inlined$viewModels$default$6
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy2 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myTags.activeNewTag.ActiveNewTagFragment$special$$inlined$viewModels$default$7
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.cardsModelViewModel = FragmentViewModelLazyKt.createViewModelLazy(activeNewTagFragment, Reflection.getOrCreateKotlinClass(CarsModelsViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myTags.activeNewTag.ActiveNewTagFragment$special$$inlined$viewModels$default$8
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myTags.activeNewTag.ActiveNewTagFragment$special$$inlined$viewModels$default$9
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                ViewModelStoreOwner m3794viewModels$lambda1;
                CreationExtras creationExtras;
                Function0 function06 = Function0.this;
                if (function06 != null && (creationExtras = (CreationExtras) function06.invoke()) != null) {
                    return creationExtras;
                }
                m3794viewModels$lambda1 = FragmentViewModelLazyKt.m3794viewModels$lambda1(lazy2);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = m3794viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) m3794viewModels$lambda1 : null;
                return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            }
        }, function04);
        Function0<ViewModelProvider.Factory> function06 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myTags.activeNewTag.ActiveNewTagFragment$categoriesCarViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = ActiveNewTagFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new CategoriesCarViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function07 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myTags.activeNewTag.ActiveNewTagFragment$special$$inlined$viewModels$default$11
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy3 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myTags.activeNewTag.ActiveNewTagFragment$special$$inlined$viewModels$default$12
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.categoriesCarViewModel = FragmentViewModelLazyKt.createViewModelLazy(activeNewTagFragment, Reflection.getOrCreateKotlinClass(CategoriesCarViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myTags.activeNewTag.ActiveNewTagFragment$special$$inlined$viewModels$default$13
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myTags.activeNewTag.ActiveNewTagFragment$special$$inlined$viewModels$default$14
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                ViewModelStoreOwner m3794viewModels$lambda1;
                CreationExtras creationExtras;
                Function0 function08 = Function0.this;
                if (function08 != null && (creationExtras = (CreationExtras) function08.invoke()) != null) {
                    return creationExtras;
                }
                m3794viewModels$lambda1 = FragmentViewModelLazyKt.m3794viewModels$lambda1(lazy3);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = m3794viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) m3794viewModels$lambda1 : null;
                return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            }
        }, function06);
    }
}
