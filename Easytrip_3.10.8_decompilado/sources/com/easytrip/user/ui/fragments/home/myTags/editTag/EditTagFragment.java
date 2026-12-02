package com.easytrip.user.ui.fragments.home.myTags.editTag;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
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
import com.easytrip.user.cases.activeNewTag.CategoriesCarViewModel;
import com.easytrip.user.cases.activeNewTag.CategoriesCarViewModelFactory;
import com.easytrip.user.cases.carsModels.CarsModelsViewModel;
import com.easytrip.user.cases.carsModels.CarsModelsViewModelFactory;
import com.easytrip.user.cases.updateTag.UpdateTagFormState;
import com.easytrip.user.cases.updateTag.UpdateTagViewModel;
import com.easytrip.user.cases.updateTag.UpdateTagViewModelFactory;
import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.core.models.CarModel;
import com.easytrip.user.core.models.UpdateTagResponse;
import com.easytrip.user.core.models.tags.AccountTagList;
import com.easytrip.user.core.models.tags.CategoriesCarResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentEditTagBinding;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.analytics.ktx.ParametersBuilder;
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
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: EditTagFragment.kt */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u001dH\u0002J\u0016\u0010\u001f\u001a\u00020\u001d2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0!H\u0002J \u0010\"\u001a\u00020\u001d2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0!2\b\u0010#\u001a\u0004\u0018\u00010\tH\u0002J\u0016\u0010$\u001a\u00020\u001d2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020&0!H\u0002J\u001c\u0010'\u001a\u00020\u001d2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0)H\u0002J\b\u0010*\u001a\u00020\u001dH\u0002J\u0012\u0010+\u001a\u00020\u001d2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J&\u0010.\u001a\u0004\u0018\u00010/2\u0006\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u0001032\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\b\u00104\u001a\u00020\u001dH\u0016J\u001a\u00105\u001a\u00020\u001d2\u0006\u00106\u001a\u00020/2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u0019\u0010\u001a¨\u00067"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myTags/editTag/EditTagFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentEditTagBinding;", "accountTagList", "Lcom/easytrip/user/core/models/tags/AccountTagList;", "arrayAdapterModels", "Landroid/widget/ArrayAdapter;", "", "auxFetchCarsModels", "", "cardsModelViewModel", "Lcom/easytrip/user/cases/carsModels/CarsModelsViewModel;", "getCardsModelViewModel", "()Lcom/easytrip/user/cases/carsModels/CarsModelsViewModel;", "cardsModelViewModel$delegate", "Lkotlin/Lazy;", "categoriesCarViewModel", "Lcom/easytrip/user/cases/activeNewTag/CategoriesCarViewModel;", "getCategoriesCarViewModel", "()Lcom/easytrip/user/cases/activeNewTag/CategoriesCarViewModel;", "categoriesCarViewModel$delegate", "updateTagViewModel", "Lcom/easytrip/user/cases/updateTag/UpdateTagViewModel;", "getUpdateTagViewModel", "()Lcom/easytrip/user/cases/updateTag/UpdateTagViewModel;", "updateTagViewModel$delegate", "beginLoadingBehavior", "", "endLoadingBehavior", "initModelSpinner", "models", "", "initModelSpinnerWithModel", "model", "initSpinner", "carsModels", "Lcom/easytrip/user/core/models/CarModel;", "initSpinnerCategoriseCar", "categoriesCar", "", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onResume", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class EditTagFragment extends BaseFragment {
    private FragmentEditTagBinding _binding;
    private AccountTagList accountTagList;
    private ArrayAdapter<String> arrayAdapterModels;
    private int auxFetchCarsModels;

    /* renamed from: cardsModelViewModel$delegate, reason: from kotlin metadata */
    private final Lazy cardsModelViewModel;

    /* renamed from: categoriesCarViewModel$delegate, reason: from kotlin metadata */
    private final Lazy categoriesCarViewModel;

    /* renamed from: updateTagViewModel$delegate, reason: from kotlin metadata */
    private final Lazy updateTagViewModel;

    private final UpdateTagViewModel getUpdateTagViewModel() {
        return (UpdateTagViewModel) this.updateTagViewModel.getValue();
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
        this.accountTagList = (AccountTagList) requireArguments().get("accountTagList");
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(requireContext());
        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
        ParametersBuilder parametersBuilder = new ParametersBuilder();
        parametersBuilder.param(FirebaseAnalytics.Param.SCREEN_NAME, "Actualizar tag");
        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, parametersBuilder.getZza());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        String str;
        String str2;
        String vehicleClass;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_edit_tag, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this._binding = (FragmentEditTagBinding) inflate;
        UpdateTagViewModel updateTagViewModel = getUpdateTagViewModel();
        AccountTagList accountTagList = this.accountTagList;
        FragmentEditTagBinding fragmentEditTagBinding = null;
        updateTagViewModel.setTagID(String.valueOf(accountTagList != null ? Long.valueOf(accountTagList.getTagID()) : null));
        UpdateTagViewModel updateTagViewModel2 = getUpdateTagViewModel();
        AccountTagList accountTagList2 = this.accountTagList;
        String str3 = "";
        if (accountTagList2 == null || (str = accountTagList2.getTagPan()) == null) {
            str = "";
        }
        updateTagViewModel2.setTagPan(str);
        UpdateTagViewModel updateTagViewModel3 = getUpdateTagViewModel();
        AccountTagList accountTagList3 = this.accountTagList;
        if (accountTagList3 == null || (str2 = accountTagList3.getVehicleAlias()) == null) {
            str2 = "";
        }
        updateTagViewModel3.setVehicleAlias(str2);
        UpdateTagViewModel updateTagViewModel4 = getUpdateTagViewModel();
        AccountTagList accountTagList4 = this.accountTagList;
        if (accountTagList4 != null && (vehicleClass = accountTagList4.getVehicleClass()) != null) {
            str3 = vehicleClass;
        }
        updateTagViewModel4.setVehicleClass(str3);
        UpdateTagViewModel updateTagViewModel5 = getUpdateTagViewModel();
        AccountTagList accountTagList5 = this.accountTagList;
        updateTagViewModel5.setVehicleColor(accountTagList5 != null ? accountTagList5.getVehicleColour() : null);
        UpdateTagViewModel updateTagViewModel6 = getUpdateTagViewModel();
        AccountTagList accountTagList6 = this.accountTagList;
        updateTagViewModel6.setVehiclePlate(accountTagList6 != null ? accountTagList6.getVehiclePlate() : null);
        FragmentEditTagBinding fragmentEditTagBinding2 = this._binding;
        if (fragmentEditTagBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditTagBinding2 = null;
        }
        fragmentEditTagBinding2.setLifecycleOwner(this);
        FragmentEditTagBinding fragmentEditTagBinding3 = this._binding;
        if (fragmentEditTagBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditTagBinding3 = null;
        }
        fragmentEditTagBinding3.setViewModel(getUpdateTagViewModel());
        FragmentEditTagBinding fragmentEditTagBinding4 = this._binding;
        if (fragmentEditTagBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentEditTagBinding = fragmentEditTagBinding4;
        }
        return fragmentEditTagBinding.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initView();
        getUpdateTagViewModel().getUpdateTagForm().observe(getViewLifecycleOwner(), new EditTagFragment$sam$androidx_lifecycle_Observer$0(new Function1<UpdateTagFormState, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.editTag.EditTagFragment$onViewCreated$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UpdateTagFormState updateTagFormState) {
                invoke2(updateTagFormState);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(UpdateTagFormState updateTagFormState) {
                FragmentEditTagBinding fragmentEditTagBinding;
                FragmentEditTagBinding fragmentEditTagBinding2;
                FragmentEditTagBinding fragmentEditTagBinding3;
                fragmentEditTagBinding = EditTagFragment.this._binding;
                FragmentEditTagBinding fragmentEditTagBinding4 = null;
                if (fragmentEditTagBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentEditTagBinding = null;
                }
                fragmentEditTagBinding.btnContinue.setEnabled(updateTagFormState.isDataValid());
                if (updateTagFormState.getTagPanError() != null) {
                    fragmentEditTagBinding3 = EditTagFragment.this._binding;
                    if (fragmentEditTagBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentEditTagBinding4 = fragmentEditTagBinding3;
                    }
                    fragmentEditTagBinding4.tagPanInput.setError(EditTagFragment.this.getString(updateTagFormState.getTagPanError().intValue()));
                    return;
                }
                if (updateTagFormState.getVehicleAliasError() != null) {
                    fragmentEditTagBinding2 = EditTagFragment.this._binding;
                    if (fragmentEditTagBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentEditTagBinding4 = fragmentEditTagBinding2;
                    }
                    fragmentEditTagBinding4.vehicleAliasInput.setError(EditTagFragment.this.getString(updateTagFormState.getVehicleAliasError().intValue()));
                }
            }
        }));
        getCategoriesCarViewModel().getCategoriesCarResource().observe(getViewLifecycleOwner(), new EditTagFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends CategoriesCarResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.editTag.EditTagFragment$onViewCreated$2

            /* compiled from: EditTagFragment.kt */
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
                    EditTagFragment editTagFragment = EditTagFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        editTagFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        editTagFragment.endLoadingBehavior();
                        editTagFragment.showError(editTagFragment.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3 || (data = contentIfNotHandled.getData()) == null || (data2 = data.getData()) == null) {
                            return;
                        }
                        editTagFragment.initSpinnerCategoriseCar(data2);
                        cardsModelViewModel = editTagFragment.getCardsModelViewModel();
                        cardsModelViewModel.getCarsModels();
                    }
                }
            }
        }));
        getCardsModelViewModel().getCarsModelsResource().observe(getViewLifecycleOwner(), new EditTagFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends List<? extends CarModel>>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.editTag.EditTagFragment$onViewCreated$3

            /* compiled from: EditTagFragment.kt */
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
                    EditTagFragment editTagFragment = EditTagFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        editTagFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i != 2) {
                        if (i != 3) {
                            return;
                        }
                        editTagFragment.endLoadingBehavior();
                        List<CarModel> data = contentIfNotHandled.getData();
                        if (data != null) {
                            editTagFragment.initSpinner(data);
                            return;
                        }
                        return;
                    }
                    editTagFragment.endLoadingBehavior();
                    String msg = contentIfNotHandled.getMsg();
                    if (msg == null || msg.length() == 0) {
                        String string = editTagFragment.getString(R.string.error_request);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        editTagFragment.showError(string);
                        return;
                    }
                    editTagFragment.showError(contentIfNotHandled.getMsg());
                }
            }
        }));
        getUpdateTagViewModel().getUpdateTagResource().observe(getViewLifecycleOwner(), new EditTagFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends UpdateTagResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.editTag.EditTagFragment$onViewCreated$4

            /* compiled from: EditTagFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends UpdateTagResponse>> event) {
                invoke2((Event<Resource<UpdateTagResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<UpdateTagResponse>> event) {
                Resource<UpdateTagResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    EditTagFragment editTagFragment = EditTagFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        editTagFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        editTagFragment.endLoadingBehavior();
                        editTagFragment.showError(editTagFragment.getErrorMessageFromResource(contentIfNotHandled));
                        return;
                    }
                    if (i != 3) {
                        return;
                    }
                    editTagFragment.endLoadingBehavior();
                    UpdateTagResponse data = contentIfNotHandled.getData();
                    if (data != null) {
                        String message = data.getMessage();
                        if (message == null) {
                            message = editTagFragment.getString(R.string.message_update_tag);
                            Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
                        }
                        editTagFragment.showSuccess(message);
                        FragmentKt.findNavController(editTagFragment).popBackStack();
                        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(editTagFragment.requireContext());
                        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
                        ParametersBuilder parametersBuilder = new ParametersBuilder();
                        parametersBuilder.param("tag_edited", "Se Editó un Tag");
                        firebaseAnalytics.logEvent("tag_edited", parametersBuilder.getZza());
                    }
                }
            }
        }));
    }

    private final void initView() {
        FragmentEditTagBinding fragmentEditTagBinding = this._binding;
        FragmentEditTagBinding fragmentEditTagBinding2 = null;
        if (fragmentEditTagBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditTagBinding = null;
        }
        fragmentEditTagBinding.helpTag.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.editTag.EditTagFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditTagFragment.initView$lambda$2(EditTagFragment.this, view);
            }
        });
        FragmentEditTagBinding fragmentEditTagBinding3 = this._binding;
        if (fragmentEditTagBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditTagBinding3 = null;
        }
        fragmentEditTagBinding3.helpAlias.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.editTag.EditTagFragment$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditTagFragment.initView$lambda$3(EditTagFragment.this, view);
            }
        });
        FragmentEditTagBinding fragmentEditTagBinding4 = this._binding;
        if (fragmentEditTagBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditTagBinding4 = null;
        }
        fragmentEditTagBinding4.btnContinue.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.editTag.EditTagFragment$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditTagFragment.initView$lambda$4(EditTagFragment.this, view);
            }
        });
        FragmentEditTagBinding fragmentEditTagBinding5 = this._binding;
        if (fragmentEditTagBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentEditTagBinding2 = fragmentEditTagBinding5;
        }
        fragmentEditTagBinding2.btnBack.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.editTag.EditTagFragment$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditTagFragment.initView$lambda$5(EditTagFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$2(EditTagFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showBottomSheetTagNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$3(EditTagFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showBottomSheetTagAlias();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$4(EditTagFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getUpdateTagViewModel().updateTag();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$5(EditTagFragment this$0, View view) {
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
    public final void initSpinnerCategoriseCar(Map<String, String> categoriesCar) {
        ArrayAdapter arrayAdapter = new ArrayAdapter(requireContext(), R.layout.support_simple_spinner_dropdown_item, CollectionsKt.toList(categoriesCar.values()));
        FragmentEditTagBinding fragmentEditTagBinding = this._binding;
        FragmentEditTagBinding fragmentEditTagBinding2 = null;
        if (fragmentEditTagBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditTagBinding = null;
        }
        fragmentEditTagBinding.categoryCarAutocompleteTextview.setAdapter(arrayAdapter);
        AccountTagList accountTagList = this.accountTagList;
        String vehicleClass = accountTagList != null ? accountTagList.getVehicleClass() : null;
        if (categoriesCar.containsKey(vehicleClass)) {
            FragmentEditTagBinding fragmentEditTagBinding3 = this._binding;
            if (fragmentEditTagBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentEditTagBinding3 = null;
            }
            AutoCompleteTextView autoCompleteTextView = fragmentEditTagBinding3.categoryCarAutocompleteTextview;
            Intrinsics.checkNotNull(vehicleClass);
            autoCompleteTextView.setText((CharSequence) MapsKt.getValue(categoriesCar, vehicleClass), false);
            getUpdateTagViewModel().setVehicleClass(vehicleClass);
        }
        FragmentEditTagBinding fragmentEditTagBinding4 = this._binding;
        if (fragmentEditTagBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentEditTagBinding2 = fragmentEditTagBinding4;
        }
        fragmentEditTagBinding2.categoryCarAutocompleteTextview.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.editTag.EditTagFragment$$ExternalSyntheticLambda1
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                EditTagFragment.initSpinnerCategoriseCar$lambda$6(EditTagFragment.this, adapterView, view, i, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSpinnerCategoriseCar$lambda$6(EditTagFragment this$0, AdapterView adapterView, View view, int i, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getUpdateTagViewModel().setVehicleClass(this$0.getCategoriesCarViewModel().getCategoriesCarKeysListList().get(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initSpinner(List<CarModel> carsModels) {
        Object obj;
        List<String> mutableListOf;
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
            List mutableListOf2 = CollectionsKt.mutableListOf("");
            mutableListOf2.addAll(carModel.getVersions());
            arrayList4.add(mutableListOf2);
        }
        arrayList3.addAll(arrayList4);
        ArrayAdapter arrayAdapter = new ArrayAdapter(requireContext(), R.layout.support_simple_spinner_dropdown_item, arrayList);
        FragmentEditTagBinding fragmentEditTagBinding = this._binding;
        FragmentEditTagBinding fragmentEditTagBinding2 = null;
        if (fragmentEditTagBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditTagBinding = null;
        }
        fragmentEditTagBinding.brandAutocompleteTextview.setAdapter(arrayAdapter);
        FragmentEditTagBinding fragmentEditTagBinding3 = this._binding;
        if (fragmentEditTagBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditTagBinding3 = null;
        }
        AutoCompleteTextView autoCompleteTextView = fragmentEditTagBinding3.brandAutocompleteTextview;
        AccountTagList accountTagList = this.accountTagList;
        autoCompleteTextView.setText((CharSequence) (accountTagList != null ? accountTagList.getVehicleMake() : null), false);
        UpdateTagViewModel updateTagViewModel = getUpdateTagViewModel();
        AccountTagList accountTagList2 = this.accountTagList;
        updateTagViewModel.setVehicleMake(accountTagList2 != null ? accountTagList2.getVehicleMake() : null);
        getUpdateTagViewModel().setOptionsSpinnerModels(arrayList3);
        Iterator<T> it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            String model = ((CarModel) obj).getModel();
            AccountTagList accountTagList3 = this.accountTagList;
            if (Intrinsics.areEqual(model, accountTagList3 != null ? accountTagList3.getVehicleMake() : null)) {
                break;
            }
        }
        CarModel carModel2 = (CarModel) obj;
        if (carModel2 == null || (mutableListOf = carModel2.getVersions()) == null) {
            mutableListOf = CollectionsKt.mutableListOf("");
        }
        AccountTagList accountTagList4 = this.accountTagList;
        initModelSpinnerWithModel(mutableListOf, accountTagList4 != null ? accountTagList4.getVehicleModel() : null);
        FragmentEditTagBinding fragmentEditTagBinding4 = this._binding;
        if (fragmentEditTagBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentEditTagBinding2 = fragmentEditTagBinding4;
        }
        fragmentEditTagBinding2.brandAutocompleteTextview.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.editTag.EditTagFragment$$ExternalSyntheticLambda0
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                EditTagFragment.initSpinner$lambda$10(EditTagFragment.this, arrayList3, adapterView, view, i, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSpinner$lambda$10(EditTagFragment this$0, List optionsSpinnerModels, AdapterView adapterView, View view, int i, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(optionsSpinnerModels, "$optionsSpinnerModels");
        this$0.getUpdateTagViewModel().setVehicleMake(String.valueOf(adapterView != null ? adapterView.getItemAtPosition(i) : null));
        List<List<String>> optionsSpinnerModels2 = this$0.getUpdateTagViewModel().getOptionsSpinnerModels();
        if (optionsSpinnerModels2 == null || optionsSpinnerModels2.isEmpty()) {
            return;
        }
        this$0.initModelSpinner((List) optionsSpinnerModels.get(i));
    }

    private final void initModelSpinner(List<String> models) {
        ArrayAdapter<String> arrayAdapter = this.arrayAdapterModels;
        FragmentEditTagBinding fragmentEditTagBinding = null;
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
            FragmentEditTagBinding fragmentEditTagBinding2 = this._binding;
            if (fragmentEditTagBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentEditTagBinding2 = null;
            }
            fragmentEditTagBinding2.modelAutocompleteTextview.setText((CharSequence) models.get(0), false);
            FragmentEditTagBinding fragmentEditTagBinding3 = this._binding;
            if (fragmentEditTagBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentEditTagBinding = fragmentEditTagBinding3;
            }
            fragmentEditTagBinding.modelAutocompleteTextview.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.editTag.EditTagFragment$$ExternalSyntheticLambda2
                @Override // android.widget.AdapterView.OnItemClickListener
                public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                    EditTagFragment.initModelSpinner$lambda$11(EditTagFragment.this, adapterView, view, i, j);
                }
            });
            return;
        }
        this.arrayAdapterModels = new ArrayAdapter<>(requireContext(), R.layout.support_simple_spinner_dropdown_item, models);
        FragmentEditTagBinding fragmentEditTagBinding4 = this._binding;
        if (fragmentEditTagBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditTagBinding4 = null;
        }
        fragmentEditTagBinding4.modelAutocompleteTextview.setAdapter(this.arrayAdapterModels);
        FragmentEditTagBinding fragmentEditTagBinding5 = this._binding;
        if (fragmentEditTagBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditTagBinding5 = null;
        }
        fragmentEditTagBinding5.modelAutocompleteTextview.setText((CharSequence) models.get(0), false);
        FragmentEditTagBinding fragmentEditTagBinding6 = this._binding;
        if (fragmentEditTagBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentEditTagBinding = fragmentEditTagBinding6;
        }
        fragmentEditTagBinding.modelAutocompleteTextview.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.editTag.EditTagFragment$$ExternalSyntheticLambda3
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                EditTagFragment.initModelSpinner$lambda$12(EditTagFragment.this, adapterView, view, i, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initModelSpinner$lambda$11(EditTagFragment this$0, AdapterView adapterView, View view, int i, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getUpdateTagViewModel().setVehicleModel(String.valueOf(adapterView != null ? adapterView.getItemAtPosition(i) : null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initModelSpinner$lambda$12(EditTagFragment this$0, AdapterView adapterView, View view, int i, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getUpdateTagViewModel().setVehicleModel(String.valueOf(adapterView != null ? adapterView.getItemAtPosition(i) : null));
    }

    private final void initModelSpinnerWithModel(List<String> models, String model) {
        List mutableListOf = CollectionsKt.mutableListOf("");
        List<String> list = models;
        mutableListOf.addAll(list);
        ArrayAdapter<String> arrayAdapter = this.arrayAdapterModels;
        FragmentEditTagBinding fragmentEditTagBinding = null;
        if (arrayAdapter != null) {
            if (arrayAdapter != null) {
                arrayAdapter.clear();
            }
            ArrayAdapter<String> arrayAdapter2 = this.arrayAdapterModels;
            if (arrayAdapter2 != null) {
                arrayAdapter2.addAll(list);
            }
            ArrayAdapter<String> arrayAdapter3 = this.arrayAdapterModels;
            if (arrayAdapter3 != null) {
                arrayAdapter3.notifyDataSetChanged();
            }
            FragmentEditTagBinding fragmentEditTagBinding2 = this._binding;
            if (fragmentEditTagBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentEditTagBinding2 = null;
            }
            fragmentEditTagBinding2.modelAutocompleteTextview.setText((CharSequence) (model == null ? (String) mutableListOf.get(0) : model), false);
            getUpdateTagViewModel().setVehicleModel(model);
            FragmentEditTagBinding fragmentEditTagBinding3 = this._binding;
            if (fragmentEditTagBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentEditTagBinding = fragmentEditTagBinding3;
            }
            fragmentEditTagBinding.modelAutocompleteTextview.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.editTag.EditTagFragment$$ExternalSyntheticLambda4
                @Override // android.widget.AdapterView.OnItemClickListener
                public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                    EditTagFragment.initModelSpinnerWithModel$lambda$13(EditTagFragment.this, adapterView, view, i, j);
                }
            });
            return;
        }
        this.arrayAdapterModels = new ArrayAdapter<>(requireContext(), R.layout.support_simple_spinner_dropdown_item, mutableListOf);
        FragmentEditTagBinding fragmentEditTagBinding4 = this._binding;
        if (fragmentEditTagBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditTagBinding4 = null;
        }
        fragmentEditTagBinding4.modelAutocompleteTextview.setAdapter(this.arrayAdapterModels);
        FragmentEditTagBinding fragmentEditTagBinding5 = this._binding;
        if (fragmentEditTagBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditTagBinding5 = null;
        }
        fragmentEditTagBinding5.modelAutocompleteTextview.setText((CharSequence) (model == null ? (String) mutableListOf.get(0) : model), false);
        getUpdateTagViewModel().setVehicleModel(model);
        FragmentEditTagBinding fragmentEditTagBinding6 = this._binding;
        if (fragmentEditTagBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentEditTagBinding = fragmentEditTagBinding6;
        }
        fragmentEditTagBinding.modelAutocompleteTextview.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.editTag.EditTagFragment$$ExternalSyntheticLambda5
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                EditTagFragment.initModelSpinnerWithModel$lambda$14(EditTagFragment.this, adapterView, view, i, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initModelSpinnerWithModel$lambda$13(EditTagFragment this$0, AdapterView adapterView, View view, int i, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getUpdateTagViewModel().setVehicleModel(String.valueOf(adapterView != null ? adapterView.getItemAtPosition(i) : null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initModelSpinnerWithModel$lambda$14(EditTagFragment this$0, AdapterView adapterView, View view, int i, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getUpdateTagViewModel().setVehicleModel(String.valueOf(adapterView != null ? adapterView.getItemAtPosition(i) : null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentEditTagBinding fragmentEditTagBinding = this._binding;
        FragmentEditTagBinding fragmentEditTagBinding2 = null;
        if (fragmentEditTagBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditTagBinding = null;
        }
        fragmentEditTagBinding.loader.setVisibility(8);
        FragmentEditTagBinding fragmentEditTagBinding3 = this._binding;
        if (fragmentEditTagBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditTagBinding3 = null;
        }
        fragmentEditTagBinding3.btnContinue.setEnabled(true);
        FragmentEditTagBinding fragmentEditTagBinding4 = this._binding;
        if (fragmentEditTagBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditTagBinding4 = null;
        }
        fragmentEditTagBinding4.btnContinue.setVisibility(0);
        FragmentEditTagBinding fragmentEditTagBinding5 = this._binding;
        if (fragmentEditTagBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditTagBinding5 = null;
        }
        fragmentEditTagBinding5.btnBack.setEnabled(true);
        FragmentEditTagBinding fragmentEditTagBinding6 = this._binding;
        if (fragmentEditTagBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditTagBinding6 = null;
        }
        fragmentEditTagBinding6.btnBack.setVisibility(0);
        FragmentEditTagBinding fragmentEditTagBinding7 = this._binding;
        if (fragmentEditTagBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditTagBinding7 = null;
        }
        fragmentEditTagBinding7.brandAutocompleteTextview.setEnabled(true);
        FragmentEditTagBinding fragmentEditTagBinding8 = this._binding;
        if (fragmentEditTagBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentEditTagBinding2 = fragmentEditTagBinding8;
        }
        fragmentEditTagBinding2.modelAutocompleteTextview.setEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentEditTagBinding fragmentEditTagBinding = this._binding;
        FragmentEditTagBinding fragmentEditTagBinding2 = null;
        if (fragmentEditTagBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditTagBinding = null;
        }
        fragmentEditTagBinding.loader.setVisibility(0);
        FragmentEditTagBinding fragmentEditTagBinding3 = this._binding;
        if (fragmentEditTagBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditTagBinding3 = null;
        }
        fragmentEditTagBinding3.btnContinue.setEnabled(false);
        FragmentEditTagBinding fragmentEditTagBinding4 = this._binding;
        if (fragmentEditTagBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditTagBinding4 = null;
        }
        fragmentEditTagBinding4.btnContinue.setVisibility(4);
        FragmentEditTagBinding fragmentEditTagBinding5 = this._binding;
        if (fragmentEditTagBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditTagBinding5 = null;
        }
        fragmentEditTagBinding5.btnBack.setEnabled(false);
        FragmentEditTagBinding fragmentEditTagBinding6 = this._binding;
        if (fragmentEditTagBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditTagBinding6 = null;
        }
        fragmentEditTagBinding6.btnBack.setVisibility(4);
        FragmentEditTagBinding fragmentEditTagBinding7 = this._binding;
        if (fragmentEditTagBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditTagBinding7 = null;
        }
        fragmentEditTagBinding7.brandAutocompleteTextview.setEnabled(false);
        FragmentEditTagBinding fragmentEditTagBinding8 = this._binding;
        if (fragmentEditTagBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentEditTagBinding2 = fragmentEditTagBinding8;
        }
        fragmentEditTagBinding2.modelAutocompleteTextview.setEnabled(false);
    }

    public EditTagFragment() {
        final EditTagFragment editTagFragment = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myTags.editTag.EditTagFragment$updateTagViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = EditTagFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new UpdateTagViewModelFactory(new TokenManager(requireContext));
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myTags.editTag.EditTagFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myTags.editTag.EditTagFragment$special$$inlined$viewModels$default$2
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
        this.updateTagViewModel = FragmentViewModelLazyKt.createViewModelLazy(editTagFragment, Reflection.getOrCreateKotlinClass(UpdateTagViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myTags.editTag.EditTagFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myTags.editTag.EditTagFragment$special$$inlined$viewModels$default$4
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
        Function0<ViewModelProvider.Factory> function04 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myTags.editTag.EditTagFragment$cardsModelViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = EditTagFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new CarsModelsViewModelFactory(new TokenManager(requireContext));
            }
        };
        final Function0<Fragment> function05 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myTags.editTag.EditTagFragment$special$$inlined$viewModels$default$6
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy2 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myTags.editTag.EditTagFragment$special$$inlined$viewModels$default$7
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.cardsModelViewModel = FragmentViewModelLazyKt.createViewModelLazy(editTagFragment, Reflection.getOrCreateKotlinClass(CarsModelsViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myTags.editTag.EditTagFragment$special$$inlined$viewModels$default$8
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myTags.editTag.EditTagFragment$special$$inlined$viewModels$default$9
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
        Function0<ViewModelProvider.Factory> function06 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myTags.editTag.EditTagFragment$categoriesCarViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = EditTagFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new CategoriesCarViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function07 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myTags.editTag.EditTagFragment$special$$inlined$viewModels$default$11
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy3 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myTags.editTag.EditTagFragment$special$$inlined$viewModels$default$12
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.categoriesCarViewModel = FragmentViewModelLazyKt.createViewModelLazy(editTagFragment, Reflection.getOrCreateKotlinClass(CategoriesCarViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myTags.editTag.EditTagFragment$special$$inlined$viewModels$default$13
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myTags.editTag.EditTagFragment$special$$inlined$viewModels$default$14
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
