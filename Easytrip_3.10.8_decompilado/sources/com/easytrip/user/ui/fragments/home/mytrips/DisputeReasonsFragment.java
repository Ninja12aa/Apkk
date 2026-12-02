package com.easytrip.user.ui.fragments.home.mytrips;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.easytrip.user.R;
import com.easytrip.user.cases.mytrips.AddDisputeViewModel;
import com.easytrip.user.cases.mytrips.AddDisputeViewModelFactory;
import com.easytrip.user.cases.mytrips.DisputeReasonsViewModel;
import com.easytrip.user.cases.mytrips.DisputeReasonsViewModelFactory;
import com.easytrip.user.core.Constants;
import com.easytrip.user.core.ExtensionFunctionsKt;
import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.core.models.mytrips.AccountPassage;
import com.easytrip.user.core.models.mytrips.AddDisputeRequest;
import com.easytrip.user.core.models.mytrips.AddDisputeResponse;
import com.easytrip.user.core.models.mytrips.DisputeReasonsResponse;
import com.easytrip.user.core.models.mytrips.TagItemObject;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentDisputeReasonsBinding;
import com.easytrip.user.ui.activities.OnboardingActivity;
import com.easytrip.user.ui.activities.TermsAndConditionsUpdatedActivity;
import com.easytrip.user.ui.fragments.home.interfaces.IListenerDisputeReasons;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import de.mateware.snacky.Snacky;
import java.io.Serializable;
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

/* compiled from: DisputeReasonsFragment.kt */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u0018H\u0002J\b\u0010\u001a\u001a\u00020\u0018H\u0002J\b\u0010\u001b\u001a\u00020\u0018H\u0002J\u0014\u0010\u001c\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fJ\u001c\u0010!\u001a\u00020\u00182\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d0#H\u0002J\u0012\u0010$\u001a\u00020\u00182\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u0012\u0010'\u001a\u00020\u00182\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J$\u0010*\u001a\u00020&2\u0006\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\u001a\u0010/\u001a\u00020\u00182\u0006\u00100\u001a\u00020&2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\u000e\u00101\u001a\u00020\u00182\u0006\u00102\u001a\u00020\u001dR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u00063"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/mytrips/DisputeReasonsFragment;", "Landroidx/fragment/app/DialogFragment;", "Landroid/view/View$OnClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/easytrip/user/ui/fragments/home/interfaces/IListenerDisputeReasons;", "(Lcom/easytrip/user/ui/fragments/home/interfaces/IListenerDisputeReasons;)V", "_binding", "Lcom/easytrip/user/databinding/FragmentDisputeReasonsBinding;", "accountPassage", "Lcom/easytrip/user/core/models/mytrips/AccountPassage;", "addDisputeViewModel", "Lcom/easytrip/user/cases/mytrips/AddDisputeViewModel;", "getAddDisputeViewModel", "()Lcom/easytrip/user/cases/mytrips/AddDisputeViewModel;", "addDisputeViewModel$delegate", "Lkotlin/Lazy;", "disputeReasonsViewModel", "Lcom/easytrip/user/cases/mytrips/DisputeReasonsViewModel;", "getDisputeReasonsViewModel", "()Lcom/easytrip/user/cases/mytrips/DisputeReasonsViewModel;", "disputeReasonsViewModel$delegate", "getListener", "()Lcom/easytrip/user/ui/fragments/home/interfaces/IListenerDisputeReasons;", "beginLoadingBehavior", "", "endLoadingBehavior", "endLoadingBehaviorAddDisputeError", "endLoadingBehaviorAddDisputeSuccess", "getErrorMessageFromResource", "", "resource", "Lcom/easytrip/user/core/util/Resource;", "", "initSpinnerFiscalRegimes", "fiscalRegimes", "", "onClick", "p0", "Landroid/view/View;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "showError", "message", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class DisputeReasonsFragment extends DialogFragment implements View.OnClickListener {
    private FragmentDisputeReasonsBinding _binding;
    private AccountPassage accountPassage;

    /* renamed from: addDisputeViewModel$delegate, reason: from kotlin metadata */
    private final Lazy addDisputeViewModel;

    /* renamed from: disputeReasonsViewModel$delegate, reason: from kotlin metadata */
    private final Lazy disputeReasonsViewModel;
    private final IListenerDisputeReasons listener;

    public final IListenerDisputeReasons getListener() {
        return this.listener;
    }

    private final DisputeReasonsViewModel getDisputeReasonsViewModel() {
        return (DisputeReasonsViewModel) this.disputeReasonsViewModel.getValue();
    }

    private final AddDisputeViewModel getAddDisputeViewModel() {
        return (AddDisputeViewModel) this.addDisputeViewModel.getValue();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            Serializable serializable = requireArguments().getSerializable(Constants.OBJECT_MY_TRIP);
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.easytrip.user.core.models.mytrips.AccountPassage");
            this.accountPassage = (AccountPassage) serializable;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_dispute_reasons, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this._binding = (FragmentDisputeReasonsBinding) inflate;
        if (getDialog() != null) {
            Dialog dialog = getDialog();
            Intrinsics.checkNotNull(dialog);
            if (dialog.getWindow() != null) {
                Dialog dialog2 = getDialog();
                Intrinsics.checkNotNull(dialog2);
                Window window = dialog2.getWindow();
                if (window != null) {
                    window.setBackgroundDrawable(new ColorDrawable(0));
                }
                Dialog dialog3 = getDialog();
                Intrinsics.checkNotNull(dialog3);
                Window window2 = dialog3.getWindow();
                if (window2 != null) {
                    window2.requestFeature(1);
                }
            }
        }
        FragmentDisputeReasonsBinding fragmentDisputeReasonsBinding = this._binding;
        if (fragmentDisputeReasonsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentDisputeReasonsBinding = null;
        }
        View root = fragmentDisputeReasonsBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ExtensionFunctionsKt.setWidthPercent(this, 90);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(false);
        }
        FragmentDisputeReasonsBinding fragmentDisputeReasonsBinding = this._binding;
        FragmentDisputeReasonsBinding fragmentDisputeReasonsBinding2 = null;
        if (fragmentDisputeReasonsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentDisputeReasonsBinding = null;
        }
        DisputeReasonsFragment disputeReasonsFragment = this;
        fragmentDisputeReasonsBinding.btnContinue.setOnClickListener(disputeReasonsFragment);
        FragmentDisputeReasonsBinding fragmentDisputeReasonsBinding3 = this._binding;
        if (fragmentDisputeReasonsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentDisputeReasonsBinding3 = null;
        }
        fragmentDisputeReasonsBinding3.ivCloseDialog.setOnClickListener(disputeReasonsFragment);
        FragmentDisputeReasonsBinding fragmentDisputeReasonsBinding4 = this._binding;
        if (fragmentDisputeReasonsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentDisputeReasonsBinding4 = null;
        }
        fragmentDisputeReasonsBinding4.btnCloseSuccess.setOnClickListener(disputeReasonsFragment);
        FragmentDisputeReasonsBinding fragmentDisputeReasonsBinding5 = this._binding;
        if (fragmentDisputeReasonsBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentDisputeReasonsBinding2 = fragmentDisputeReasonsBinding5;
        }
        fragmentDisputeReasonsBinding2.btnCloseError.setOnClickListener(disputeReasonsFragment);
        getDisputeReasonsViewModel().getDisputeReasons();
        getDisputeReasonsViewModel().getDisputeReasonsResource().observe(getViewLifecycleOwner(), new DisputeReasonsFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends DisputeReasonsResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.mytrips.DisputeReasonsFragment$onViewCreated$1

            /* compiled from: DisputeReasonsFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends DisputeReasonsResponse>> event) {
                invoke2((Event<Resource<DisputeReasonsResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<DisputeReasonsResponse>> event) {
                Map<String, String> data;
                Resource<DisputeReasonsResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    DisputeReasonsFragment disputeReasonsFragment2 = DisputeReasonsFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        disputeReasonsFragment2.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        disputeReasonsFragment2.endLoadingBehavior();
                        disputeReasonsFragment2.showError(disputeReasonsFragment2.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3) {
                            return;
                        }
                        disputeReasonsFragment2.endLoadingBehavior();
                        DisputeReasonsResponse data2 = contentIfNotHandled.getData();
                        if (data2 == null || (data = data2.getData()) == null) {
                            return;
                        }
                        disputeReasonsFragment2.initSpinnerFiscalRegimes(data);
                    }
                }
            }
        }));
        getAddDisputeViewModel().getAddDisputeResource().observe(getViewLifecycleOwner(), new DisputeReasonsFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends AddDisputeResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.mytrips.DisputeReasonsFragment$onViewCreated$2

            /* compiled from: DisputeReasonsFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends AddDisputeResponse>> event) {
                invoke2((Event<Resource<AddDisputeResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<AddDisputeResponse>> event) {
                FragmentDisputeReasonsBinding fragmentDisputeReasonsBinding6;
                FragmentDisputeReasonsBinding fragmentDisputeReasonsBinding7;
                Resource<AddDisputeResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    DisputeReasonsFragment disputeReasonsFragment2 = DisputeReasonsFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        disputeReasonsFragment2.beginLoadingBehavior();
                        return;
                    }
                    FragmentDisputeReasonsBinding fragmentDisputeReasonsBinding8 = null;
                    if (i == 2) {
                        disputeReasonsFragment2.endLoadingBehaviorAddDisputeError();
                        fragmentDisputeReasonsBinding6 = disputeReasonsFragment2._binding;
                        if (fragmentDisputeReasonsBinding6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("_binding");
                        } else {
                            fragmentDisputeReasonsBinding8 = fragmentDisputeReasonsBinding6;
                        }
                        fragmentDisputeReasonsBinding8.txtLabelErrorData.setText(contentIfNotHandled.getMsg());
                        return;
                    }
                    if (i != 3) {
                        return;
                    }
                    disputeReasonsFragment2.endLoadingBehaviorAddDisputeSuccess();
                    AddDisputeResponse data = contentIfNotHandled.getData();
                    if (data != null) {
                        fragmentDisputeReasonsBinding7 = disputeReasonsFragment2._binding;
                        if (fragmentDisputeReasonsBinding7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("_binding");
                        } else {
                            fragmentDisputeReasonsBinding8 = fragmentDisputeReasonsBinding7;
                        }
                        fragmentDisputeReasonsBinding8.txtLabelSuccessData.setText(data.getData());
                    }
                }
            }
        }));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View p0) {
        String passageId;
        String vehicleClass;
        FragmentDisputeReasonsBinding fragmentDisputeReasonsBinding = null;
        AddDisputeRequest addDisputeRequest = null;
        Integer valueOf = p0 != null ? Integer.valueOf(p0.getId()) : null;
        FragmentDisputeReasonsBinding fragmentDisputeReasonsBinding2 = this._binding;
        if (fragmentDisputeReasonsBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentDisputeReasonsBinding2 = null;
        }
        int id = fragmentDisputeReasonsBinding2.btnContinue.getId();
        if (valueOf != null && valueOf.intValue() == id) {
            AccountPassage accountPassage = this.accountPassage;
            String str = "";
            if (accountPassage != null) {
                String passageTime = accountPassage.getPassageTime();
                String tollCompany = accountPassage.getTollCompany();
                String plaza = accountPassage.getPlaza();
                String via = accountPassage.getVia();
                String tagPan = accountPassage.getTagPan();
                String valueOf2 = String.valueOf(accountPassage.getAmount());
                TagItemObject tagItem = accountPassage.getTagItem();
                addDisputeRequest = new AddDisputeRequest(passageTime, tollCompany, plaza, via, tagPan, valueOf2, (tagItem == null || (vehicleClass = tagItem.getVehicleClass()) == null) ? "" : vehicleClass, getAddDisputeViewModel().getReason());
            }
            AddDisputeViewModel addDisputeViewModel = getAddDisputeViewModel();
            AccountPassage accountPassage2 = this.accountPassage;
            if (accountPassage2 != null && (passageId = accountPassage2.getPassageId()) != null) {
                str = passageId;
            }
            Intrinsics.checkNotNull(addDisputeRequest);
            addDisputeViewModel.addDispute(str, addDisputeRequest);
            return;
        }
        FragmentDisputeReasonsBinding fragmentDisputeReasonsBinding3 = this._binding;
        if (fragmentDisputeReasonsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentDisputeReasonsBinding3 = null;
        }
        int id2 = fragmentDisputeReasonsBinding3.ivCloseDialog.getId();
        if (valueOf != null && valueOf.intValue() == id2) {
            dismiss();
            this.listener.reloadScreenMyTrips();
            return;
        }
        FragmentDisputeReasonsBinding fragmentDisputeReasonsBinding4 = this._binding;
        if (fragmentDisputeReasonsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentDisputeReasonsBinding4 = null;
        }
        int id3 = fragmentDisputeReasonsBinding4.btnCloseSuccess.getId();
        if (valueOf != null && valueOf.intValue() == id3) {
            dismiss();
            this.listener.reloadScreenMyTrips();
            return;
        }
        FragmentDisputeReasonsBinding fragmentDisputeReasonsBinding5 = this._binding;
        if (fragmentDisputeReasonsBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentDisputeReasonsBinding = fragmentDisputeReasonsBinding5;
        }
        int id4 = fragmentDisputeReasonsBinding.btnCloseError.getId();
        if (valueOf != null && valueOf.intValue() == id4) {
            dismiss();
            this.listener.reloadScreenMyTrips();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initSpinnerFiscalRegimes(Map<String, String> fiscalRegimes) {
        ArrayAdapter arrayAdapter = new ArrayAdapter(requireContext(), R.layout.support_simple_spinner_dropdown_item, CollectionsKt.toList(fiscalRegimes.values()));
        FragmentDisputeReasonsBinding fragmentDisputeReasonsBinding = this._binding;
        FragmentDisputeReasonsBinding fragmentDisputeReasonsBinding2 = null;
        if (fragmentDisputeReasonsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentDisputeReasonsBinding = null;
        }
        fragmentDisputeReasonsBinding.disputeReasonsAutocompleteTextview.setAdapter(arrayAdapter);
        FragmentDisputeReasonsBinding fragmentDisputeReasonsBinding3 = this._binding;
        if (fragmentDisputeReasonsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentDisputeReasonsBinding2 = fragmentDisputeReasonsBinding3;
        }
        fragmentDisputeReasonsBinding2.disputeReasonsAutocompleteTextview.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.easytrip.user.ui.fragments.home.mytrips.DisputeReasonsFragment$$ExternalSyntheticLambda0
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                DisputeReasonsFragment.initSpinnerFiscalRegimes$lambda$1(DisputeReasonsFragment.this, adapterView, view, i, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSpinnerFiscalRegimes$lambda$1(DisputeReasonsFragment this$0, AdapterView adapterView, View view, int i, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getAddDisputeViewModel().setReason(this$0.getDisputeReasonsViewModel().getDisputeReasonsKeysListList().get(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentDisputeReasonsBinding fragmentDisputeReasonsBinding = this._binding;
        FragmentDisputeReasonsBinding fragmentDisputeReasonsBinding2 = null;
        if (fragmentDisputeReasonsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentDisputeReasonsBinding = null;
        }
        fragmentDisputeReasonsBinding.btnContinue.setVisibility(4);
        FragmentDisputeReasonsBinding fragmentDisputeReasonsBinding3 = this._binding;
        if (fragmentDisputeReasonsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentDisputeReasonsBinding2 = fragmentDisputeReasonsBinding3;
        }
        fragmentDisputeReasonsBinding2.loader.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentDisputeReasonsBinding fragmentDisputeReasonsBinding = this._binding;
        FragmentDisputeReasonsBinding fragmentDisputeReasonsBinding2 = null;
        if (fragmentDisputeReasonsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentDisputeReasonsBinding = null;
        }
        fragmentDisputeReasonsBinding.btnContinue.setVisibility(0);
        FragmentDisputeReasonsBinding fragmentDisputeReasonsBinding3 = this._binding;
        if (fragmentDisputeReasonsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentDisputeReasonsBinding2 = fragmentDisputeReasonsBinding3;
        }
        fragmentDisputeReasonsBinding2.loader.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehaviorAddDisputeSuccess() {
        FragmentDisputeReasonsBinding fragmentDisputeReasonsBinding = this._binding;
        FragmentDisputeReasonsBinding fragmentDisputeReasonsBinding2 = null;
        if (fragmentDisputeReasonsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentDisputeReasonsBinding = null;
        }
        fragmentDisputeReasonsBinding.clContainerMain.setVisibility(4);
        FragmentDisputeReasonsBinding fragmentDisputeReasonsBinding3 = this._binding;
        if (fragmentDisputeReasonsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentDisputeReasonsBinding3 = null;
        }
        fragmentDisputeReasonsBinding3.clContainerErrorData.setVisibility(8);
        FragmentDisputeReasonsBinding fragmentDisputeReasonsBinding4 = this._binding;
        if (fragmentDisputeReasonsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentDisputeReasonsBinding2 = fragmentDisputeReasonsBinding4;
        }
        fragmentDisputeReasonsBinding2.clContainerSuccessData.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehaviorAddDisputeError() {
        FragmentDisputeReasonsBinding fragmentDisputeReasonsBinding = this._binding;
        FragmentDisputeReasonsBinding fragmentDisputeReasonsBinding2 = null;
        if (fragmentDisputeReasonsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentDisputeReasonsBinding = null;
        }
        fragmentDisputeReasonsBinding.clContainerMain.setVisibility(4);
        FragmentDisputeReasonsBinding fragmentDisputeReasonsBinding3 = this._binding;
        if (fragmentDisputeReasonsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentDisputeReasonsBinding3 = null;
        }
        fragmentDisputeReasonsBinding3.clContainerErrorData.setVisibility(0);
        FragmentDisputeReasonsBinding fragmentDisputeReasonsBinding4 = this._binding;
        if (fragmentDisputeReasonsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentDisputeReasonsBinding2 = fragmentDisputeReasonsBinding4;
        }
        fragmentDisputeReasonsBinding2.clContainerSuccessData.setVisibility(8);
    }

    public final void showError(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        ExtensionFunctionsKt.hideKeyboard(this);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Snacky.builder().setActivity(activity).setText(message).setDuration(10000).setActionText("OK").error().show();
        }
    }

    public final String getErrorMessageFromResource(Resource<? extends Object> resource) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(resource, "resource");
        if (resource.getCode() == 401 || resource.getCode() == 403) {
            Context context = getContext();
            if (context != null) {
                new TokenManager(context).clearAuthenticatedToken();
            }
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                activity2.finish();
                FragmentActivity fragmentActivity = activity2;
                activity2.startActivity(new Intent(fragmentActivity, (Class<?>) OnboardingActivity.class));
                Toast.makeText(fragmentActivity, getText(R.string.message_token_expired), 1).show();
            }
        } else if (resource.getCode() == 432 && (activity = getActivity()) != null) {
            activity.finish();
            activity.startActivity(new Intent(activity, (Class<?>) TermsAndConditionsUpdatedActivity.class));
        }
        String msg = resource.getMsg();
        if (msg != null) {
            return msg;
        }
        String string = getString(R.string.error_request);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public DisputeReasonsFragment(IListenerDisputeReasons listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
        final DisputeReasonsFragment disputeReasonsFragment = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.mytrips.DisputeReasonsFragment$disputeReasonsViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = DisputeReasonsFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new DisputeReasonsViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.mytrips.DisputeReasonsFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.mytrips.DisputeReasonsFragment$special$$inlined$viewModels$default$2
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
        this.disputeReasonsViewModel = FragmentViewModelLazyKt.createViewModelLazy(disputeReasonsFragment, Reflection.getOrCreateKotlinClass(DisputeReasonsViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.mytrips.DisputeReasonsFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.mytrips.DisputeReasonsFragment$special$$inlined$viewModels$default$4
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
        Function0<ViewModelProvider.Factory> function04 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.mytrips.DisputeReasonsFragment$addDisputeViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = DisputeReasonsFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new AddDisputeViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function05 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.mytrips.DisputeReasonsFragment$special$$inlined$viewModels$default$6
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy2 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.mytrips.DisputeReasonsFragment$special$$inlined$viewModels$default$7
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.addDisputeViewModel = FragmentViewModelLazyKt.createViewModelLazy(disputeReasonsFragment, Reflection.getOrCreateKotlinClass(AddDisputeViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.mytrips.DisputeReasonsFragment$special$$inlined$viewModels$default$8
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.mytrips.DisputeReasonsFragment$special$$inlined$viewModels$default$9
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
    }
}
