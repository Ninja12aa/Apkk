package com.easytrip.user.ui.fragments.home.myTags.cancelTag;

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
import com.easytrip.user.cases.cancelTag.CancelTagViewModel;
import com.easytrip.user.cases.cancelTag.CancelTagViewModelFactory;
import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.core.models.CancelTagResponse;
import com.easytrip.user.core.models.tags.AccountTagList;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentCancelTagBinding;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.analytics.ktx.ParametersBuilder;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: CancelTagFragment.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0002J\b\u0010\u0010\u001a\u00020\u000eH\u0002J\b\u0010\u0011\u001a\u00020\u000eH\u0002J\u0012\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J&\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u001b\u001a\u00020\u000eH\u0016J\u001a\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u00162\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\""}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myTags/cancelTag/CancelTagFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentCancelTagBinding;", "accountTagList", "Lcom/easytrip/user/core/models/tags/AccountTagList;", "cancelTagViewModel", "Lcom/easytrip/user/cases/cancelTag/CancelTagViewModel;", "getCancelTagViewModel", "()Lcom/easytrip/user/cases/cancelTag/CancelTagViewModel;", "cancelTagViewModel$delegate", "Lkotlin/Lazy;", "beginLoadingBehavior", "", "endLoadingBehavior", "initSpinner", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onResume", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "optionsReasons", "", "position", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CancelTagFragment extends BaseFragment {
    private FragmentCancelTagBinding _binding;
    private AccountTagList accountTagList;

    /* renamed from: cancelTagViewModel$delegate, reason: from kotlin metadata */
    private final Lazy cancelTagViewModel;

    private final CancelTagViewModel getCancelTagViewModel() {
        return (CancelTagViewModel) this.cancelTagViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.accountTagList = (AccountTagList) requireArguments().get("accountTagList");
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(requireContext());
        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
        ParametersBuilder parametersBuilder = new ParametersBuilder();
        parametersBuilder.param(FirebaseAnalytics.Param.SCREEN_NAME, "Cancelar tag");
        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, parametersBuilder.getZza());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_cancel_tag, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentCancelTagBinding fragmentCancelTagBinding = (FragmentCancelTagBinding) inflate;
        this._binding = fragmentCancelTagBinding;
        if (fragmentCancelTagBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentCancelTagBinding = null;
        }
        return fragmentCancelTagBinding.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initView();
        CancelTagViewModel cancelTagViewModel = getCancelTagViewModel();
        AccountTagList accountTagList = this.accountTagList;
        cancelTagViewModel.setElementTagList(String.valueOf(accountTagList != null ? Long.valueOf(accountTagList.getTagID()) : null));
        getCancelTagViewModel().getCancelTagResource().observe(getViewLifecycleOwner(), new CancelTagFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends CancelTagResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.cancelTag.CancelTagFragment$onViewCreated$1

            /* compiled from: CancelTagFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends CancelTagResponse>> event) {
                invoke2((Event<Resource<CancelTagResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<CancelTagResponse>> event) {
                Resource<CancelTagResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    CancelTagFragment cancelTagFragment = CancelTagFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        cancelTagFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        cancelTagFragment.endLoadingBehavior();
                        cancelTagFragment.showError(cancelTagFragment.getErrorMessageFromResource(contentIfNotHandled));
                        return;
                    }
                    if (i != 3) {
                        return;
                    }
                    cancelTagFragment.endLoadingBehavior();
                    CancelTagResponse data = contentIfNotHandled.getData();
                    if (data != null) {
                        String message = data.getMessage();
                        if (message == null) {
                            message = cancelTagFragment.getString(R.string.message_tag_cancel);
                            Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
                        }
                        cancelTagFragment.showSuccess(message);
                        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(cancelTagFragment.requireContext());
                        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
                        ParametersBuilder parametersBuilder = new ParametersBuilder();
                        parametersBuilder.param("recharges_card_new", "Se hizo una recarga única con Tarjetan Tag");
                        firebaseAnalytics.logEvent("recharges_card_new", parametersBuilder.getZza());
                        FragmentKt.findNavController(cancelTagFragment).popBackStack();
                    }
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentCancelTagBinding fragmentCancelTagBinding = this._binding;
        FragmentCancelTagBinding fragmentCancelTagBinding2 = null;
        if (fragmentCancelTagBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentCancelTagBinding = null;
        }
        fragmentCancelTagBinding.loader.setVisibility(8);
        FragmentCancelTagBinding fragmentCancelTagBinding3 = this._binding;
        if (fragmentCancelTagBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentCancelTagBinding3 = null;
        }
        fragmentCancelTagBinding3.btnContinue.setEnabled(true);
        FragmentCancelTagBinding fragmentCancelTagBinding4 = this._binding;
        if (fragmentCancelTagBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentCancelTagBinding4 = null;
        }
        fragmentCancelTagBinding4.btnContinue.setVisibility(0);
        FragmentCancelTagBinding fragmentCancelTagBinding5 = this._binding;
        if (fragmentCancelTagBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentCancelTagBinding5 = null;
        }
        fragmentCancelTagBinding5.btnBack.setEnabled(true);
        FragmentCancelTagBinding fragmentCancelTagBinding6 = this._binding;
        if (fragmentCancelTagBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentCancelTagBinding2 = fragmentCancelTagBinding6;
        }
        fragmentCancelTagBinding2.btnBack.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentCancelTagBinding fragmentCancelTagBinding = this._binding;
        FragmentCancelTagBinding fragmentCancelTagBinding2 = null;
        if (fragmentCancelTagBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentCancelTagBinding = null;
        }
        fragmentCancelTagBinding.loader.setVisibility(0);
        FragmentCancelTagBinding fragmentCancelTagBinding3 = this._binding;
        if (fragmentCancelTagBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentCancelTagBinding3 = null;
        }
        fragmentCancelTagBinding3.btnContinue.setEnabled(false);
        FragmentCancelTagBinding fragmentCancelTagBinding4 = this._binding;
        if (fragmentCancelTagBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentCancelTagBinding4 = null;
        }
        fragmentCancelTagBinding4.btnContinue.setVisibility(4);
        FragmentCancelTagBinding fragmentCancelTagBinding5 = this._binding;
        if (fragmentCancelTagBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentCancelTagBinding5 = null;
        }
        fragmentCancelTagBinding5.btnBack.setEnabled(false);
        FragmentCancelTagBinding fragmentCancelTagBinding6 = this._binding;
        if (fragmentCancelTagBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentCancelTagBinding2 = fragmentCancelTagBinding6;
        }
        fragmentCancelTagBinding2.btnBack.setVisibility(4);
    }

    private final void initView() {
        FragmentCancelTagBinding fragmentCancelTagBinding = this._binding;
        FragmentCancelTagBinding fragmentCancelTagBinding2 = null;
        if (fragmentCancelTagBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentCancelTagBinding = null;
        }
        fragmentCancelTagBinding.btnContinue.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.cancelTag.CancelTagFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CancelTagFragment.initView$lambda$2(CancelTagFragment.this, view);
            }
        });
        FragmentCancelTagBinding fragmentCancelTagBinding3 = this._binding;
        if (fragmentCancelTagBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentCancelTagBinding2 = fragmentCancelTagBinding3;
        }
        fragmentCancelTagBinding2.btnBack.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.cancelTag.CancelTagFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CancelTagFragment.initView$lambda$3(CancelTagFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$2(CancelTagFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getCancelTagViewModel().cancelTag();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$3(CancelTagFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentKt.findNavController(this$0).popBackStack();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        initSpinner();
    }

    private final void initSpinner() {
        String[] stringArray = getResources().getStringArray(R.array.options_cancelation_tag);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        ArrayAdapter arrayAdapter = new ArrayAdapter(requireContext(), R.layout.support_simple_spinner_dropdown_item, stringArray);
        FragmentCancelTagBinding fragmentCancelTagBinding = this._binding;
        FragmentCancelTagBinding fragmentCancelTagBinding2 = null;
        if (fragmentCancelTagBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentCancelTagBinding = null;
        }
        fragmentCancelTagBinding.autocompleteTextview.setAdapter(arrayAdapter);
        FragmentCancelTagBinding fragmentCancelTagBinding3 = this._binding;
        if (fragmentCancelTagBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentCancelTagBinding3 = null;
        }
        fragmentCancelTagBinding3.autocompleteTextview.setText((CharSequence) stringArray[0], false);
        getCancelTagViewModel().setReason(optionsReasons(0));
        FragmentCancelTagBinding fragmentCancelTagBinding4 = this._binding;
        if (fragmentCancelTagBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentCancelTagBinding2 = fragmentCancelTagBinding4;
        }
        fragmentCancelTagBinding2.autocompleteTextview.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.cancelTag.CancelTagFragment$$ExternalSyntheticLambda0
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                CancelTagFragment.initSpinner$lambda$4(CancelTagFragment.this, adapterView, view, i, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSpinner$lambda$4(CancelTagFragment this$0, AdapterView adapterView, View view, int i, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String.valueOf(adapterView != null ? adapterView.getItemAtPosition(i) : null);
        this$0.getCancelTagViewModel().setReason(this$0.optionsReasons(i));
    }

    private final String optionsReasons(int position) {
        if (position == 0) {
            return "Malfunction";
        }
        if (position == 1) {
            return "Other";
        }
        if (position == 2) {
            return "Lost";
        }
        if (position != 3) {
            return "Other";
        }
        return "Stolen";
    }

    public CancelTagFragment() {
        final CancelTagFragment cancelTagFragment = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myTags.cancelTag.CancelTagFragment$cancelTagViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = CancelTagFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new CancelTagViewModelFactory(new TokenManager(requireContext));
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myTags.cancelTag.CancelTagFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myTags.cancelTag.CancelTagFragment$special$$inlined$viewModels$default$2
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
        this.cancelTagViewModel = FragmentViewModelLazyKt.createViewModelLazy(cancelTagFragment, Reflection.getOrCreateKotlinClass(CancelTagViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myTags.cancelTag.CancelTagFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myTags.cancelTag.CancelTagFragment$special$$inlined$viewModels$default$4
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
    }
}
