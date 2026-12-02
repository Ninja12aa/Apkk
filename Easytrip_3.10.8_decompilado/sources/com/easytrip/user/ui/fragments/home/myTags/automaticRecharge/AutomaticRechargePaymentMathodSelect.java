package com.easytrip.user.ui.fragments.home.myTags.automaticRecharge;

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
import com.easytrip.user.R;
import com.easytrip.user.cases.cards.CardsViewModel;
import com.easytrip.user.cases.cards.CardsViewModelFactory;
import com.easytrip.user.cases.deleteCard.DeleteCardViewModel;
import com.easytrip.user.cases.deleteCard.DeleteCardViewModelFactory;
import com.easytrip.user.cases.paypalRecharges.CheckBillingAgreementViewModel;
import com.easytrip.user.cases.paypalRecharges.CheckBillingAgreementViewModelFactory;
import com.easytrip.user.cases.paypalRecharges.CloseBillingAgreementViewModel;
import com.easytrip.user.cases.paypalRecharges.CloseBillingAgreementViewModelFactory;
import com.easytrip.user.cases.paypalRecharges.PerformBillingAgreementViewModel;
import com.easytrip.user.cases.paypalRecharges.PerformBillingAgreementViewModelFactory;
import com.easytrip.user.core.ExtensionFunctionsKt;
import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.core.models.AccountCard;
import com.easytrip.user.core.models.CardsData;
import com.easytrip.user.core.models.CardsResponse;
import com.easytrip.user.core.models.DeleteCardResponse;
import com.easytrip.user.core.models.automaticRecharge.AutomaticRechargeRequest;
import com.easytrip.user.core.models.paypalRecharges.CheckBillingAgreementData;
import com.easytrip.user.core.models.paypalRecharges.CheckBillingAgreementResponse;
import com.easytrip.user.core.models.paypalRecharges.CloseBillingAgreementResponse;
import com.easytrip.user.core.models.paypalRecharges.PerformBillingAgreementData;
import com.easytrip.user.core.models.paypalRecharges.PerformBillingAgreementResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentMyCardsBinding;
import com.easytrip.user.ui.adapter.AccountCardListAdapter;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargePaymentMathodSelectDirections;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.analytics.ktx.ParametersBuilder;
import java.util.ArrayList;
import java.util.Iterator;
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

/* compiled from: AutomaticRechargePaymentMathodSelect.kt */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010*\u001a\u00020+H\u0002J\b\u0010,\u001a\u00020+H\u0002J\b\u0010-\u001a\u00020+H\u0002J\b\u0010.\u001a\u00020+H\u0002J\u0018\u0010/\u001a\u00020+2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u000203H\u0002J\u0012\u00104\u001a\u00020+2\b\u00105\u001a\u0004\u0018\u000106H\u0016J\u0012\u00107\u001a\u00020+2\b\u00108\u001a\u0004\u0018\u000109H\u0016J$\u0010:\u001a\u0002062\u0006\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010>2\b\u00108\u001a\u0004\u0018\u000109H\u0016J\u001a\u0010?\u001a\u00020+2\u0006\u0010@\u001a\u0002062\b\u00108\u001a\u0004\u0018\u000109H\u0016J\u0010\u0010A\u001a\u00020+2\u0006\u0010B\u001a\u00020CH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000b\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u000b\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u000b\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001e\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u000b\u001a\u0004\b \u0010!R\u001b\u0010#\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u000b\u001a\u0004\b%\u0010&R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myTags/automaticRecharge/AutomaticRechargePaymentMathodSelect;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "Landroid/view/View$OnClickListener;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentMyCardsBinding;", "accountCardListAdapter", "Lcom/easytrip/user/ui/adapter/AccountCardListAdapter;", "getAccountCardListAdapter", "()Lcom/easytrip/user/ui/adapter/AccountCardListAdapter;", "accountCardListAdapter$delegate", "Lkotlin/Lazy;", "accountCardListAux", "", "Lcom/easytrip/user/core/models/AccountCard;", "cardsViewModel", "Lcom/easytrip/user/cases/cards/CardsViewModel;", "getCardsViewModel", "()Lcom/easytrip/user/cases/cards/CardsViewModel;", "cardsViewModel$delegate", "checkBilllingAgreementViewModel", "Lcom/easytrip/user/cases/paypalRecharges/CheckBillingAgreementViewModel;", "getCheckBilllingAgreementViewModel", "()Lcom/easytrip/user/cases/paypalRecharges/CheckBillingAgreementViewModel;", "checkBilllingAgreementViewModel$delegate", "closeBilllingAgreementViewModel", "Lcom/easytrip/user/cases/paypalRecharges/CloseBillingAgreementViewModel;", "getCloseBilllingAgreementViewModel", "()Lcom/easytrip/user/cases/paypalRecharges/CloseBillingAgreementViewModel;", "closeBilllingAgreementViewModel$delegate", "deleteCardsViewModel", "Lcom/easytrip/user/cases/deleteCard/DeleteCardViewModel;", "getDeleteCardsViewModel", "()Lcom/easytrip/user/cases/deleteCard/DeleteCardViewModel;", "deleteCardsViewModel$delegate", "performBilllingAgreementViewModel", "Lcom/easytrip/user/cases/paypalRecharges/PerformBillingAgreementViewModel;", "getPerformBilllingAgreementViewModel", "()Lcom/easytrip/user/cases/paypalRecharges/PerformBillingAgreementViewModel;", "performBilllingAgreementViewModel$delegate", "rechargeType", "", "beginLoadingBehavior", "", "beginLoadingBehaviorPerformBillingAgreement", "endLoadingBehavior", "endLoadingBehaviorPerformBillingAgreement", "initView", "cardsData", "Lcom/easytrip/user/core/models/CardsData;", "hasBillingAgreement", "", "onClick", "p0", "Landroid/view/View;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "startWebViewWithPayPalLink", "performBillingAgreementResponse", "Lcom/easytrip/user/core/models/paypalRecharges/PerformBillingAgreementResponse;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AutomaticRechargePaymentMathodSelect extends BaseFragment implements View.OnClickListener {
    private FragmentMyCardsBinding _binding;

    /* renamed from: accountCardListAdapter$delegate, reason: from kotlin metadata */
    private final Lazy accountCardListAdapter;
    private List<AccountCard> accountCardListAux;

    /* renamed from: cardsViewModel$delegate, reason: from kotlin metadata */
    private final Lazy cardsViewModel;

    /* renamed from: checkBilllingAgreementViewModel$delegate, reason: from kotlin metadata */
    private final Lazy checkBilllingAgreementViewModel;

    /* renamed from: closeBilllingAgreementViewModel$delegate, reason: from kotlin metadata */
    private final Lazy closeBilllingAgreementViewModel;

    /* renamed from: deleteCardsViewModel$delegate, reason: from kotlin metadata */
    private final Lazy deleteCardsViewModel;

    /* renamed from: performBilllingAgreementViewModel$delegate, reason: from kotlin metadata */
    private final Lazy performBilllingAgreementViewModel;
    private String rechargeType;

    /* JADX INFO: Access modifiers changed from: private */
    public final CardsViewModel getCardsViewModel() {
        return (CardsViewModel) this.cardsViewModel.getValue();
    }

    private final AccountCardListAdapter getAccountCardListAdapter() {
        return (AccountCardListAdapter) this.accountCardListAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CheckBillingAgreementViewModel getCheckBilllingAgreementViewModel() {
        return (CheckBillingAgreementViewModel) this.checkBilllingAgreementViewModel.getValue();
    }

    private final PerformBillingAgreementViewModel getPerformBilllingAgreementViewModel() {
        return (PerformBillingAgreementViewModel) this.performBilllingAgreementViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DeleteCardViewModel getDeleteCardsViewModel() {
        return (DeleteCardViewModel) this.deleteCardsViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CloseBillingAgreementViewModel getCloseBilllingAgreementViewModel() {
        return (CloseBillingAgreementViewModel) this.closeBilllingAgreementViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.rechargeType = (String) requireArguments().get("rechargeType");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_my_cards, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentMyCardsBinding fragmentMyCardsBinding = (FragmentMyCardsBinding) inflate;
        this._binding = fragmentMyCardsBinding;
        if (fragmentMyCardsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyCardsBinding = null;
        }
        View root = fragmentMyCardsBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentMyCardsBinding fragmentMyCardsBinding = this._binding;
        FragmentMyCardsBinding fragmentMyCardsBinding2 = null;
        if (fragmentMyCardsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyCardsBinding = null;
        }
        AutomaticRechargePaymentMathodSelect automaticRechargePaymentMathodSelect = this;
        fragmentMyCardsBinding.txtAddNewCard.setOnClickListener(automaticRechargePaymentMathodSelect);
        FragmentMyCardsBinding fragmentMyCardsBinding3 = this._binding;
        if (fragmentMyCardsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentMyCardsBinding2 = fragmentMyCardsBinding3;
        }
        fragmentMyCardsBinding2.txtAddPaypalPayment.setOnClickListener(automaticRechargePaymentMathodSelect);
        getCheckBilllingAgreementViewModel().checkBillingAgreement();
        getCheckBilllingAgreementViewModel().getCheckBillingAgreement().observe(getViewLifecycleOwner(), new AutomaticRechargePaymentMathodSelect$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends CheckBillingAgreementResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargePaymentMathodSelect$onViewCreated$1

            /* compiled from: AutomaticRechargePaymentMathodSelect.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends CheckBillingAgreementResponse>> event) {
                invoke2((Event<Resource<CheckBillingAgreementResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<CheckBillingAgreementResponse>> event) {
                CheckBillingAgreementViewModel checkBilllingAgreementViewModel;
                CardsViewModel cardsViewModel;
                Resource<CheckBillingAgreementResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    AutomaticRechargePaymentMathodSelect automaticRechargePaymentMathodSelect2 = AutomaticRechargePaymentMathodSelect.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        automaticRechargePaymentMathodSelect2.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        automaticRechargePaymentMathodSelect2.endLoadingBehavior();
                        if (contentIfNotHandled.getCode() == 422) {
                            String msg = contentIfNotHandled.getMsg();
                            if (msg == null) {
                                msg = automaticRechargePaymentMathodSelect2.getString(R.string.error_request);
                                Intrinsics.checkNotNullExpressionValue(msg, "getString(...)");
                            }
                            automaticRechargePaymentMathodSelect2.showSoftError(msg);
                            return;
                        }
                        automaticRechargePaymentMathodSelect2.showError(automaticRechargePaymentMathodSelect2.getErrorMessageFromResource(contentIfNotHandled));
                        return;
                    }
                    if (i != 3) {
                        return;
                    }
                    ExtensionFunctionsKt.hideKeyboard(automaticRechargePaymentMathodSelect2);
                    CheckBillingAgreementResponse data = contentIfNotHandled.getData();
                    if (data != null) {
                        checkBilllingAgreementViewModel = automaticRechargePaymentMathodSelect2.getCheckBilllingAgreementViewModel();
                        CheckBillingAgreementData data2 = data.getData();
                        checkBilllingAgreementViewModel.setHasBillingAgreement(data2 != null ? data2.getHasBillingAgreement() : false);
                        cardsViewModel = automaticRechargePaymentMathodSelect2.getCardsViewModel();
                        cardsViewModel.getCards();
                    }
                }
            }
        }));
        getCardsViewModel().getCardsResource().observe(getViewLifecycleOwner(), new AutomaticRechargePaymentMathodSelect$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends CardsResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargePaymentMathodSelect$onViewCreated$2

            /* compiled from: AutomaticRechargePaymentMathodSelect.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends CardsResponse>> event) {
                invoke2((Event<Resource<CardsResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<CardsResponse>> event) {
                CheckBillingAgreementViewModel checkBilllingAgreementViewModel;
                Resource<CardsResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    AutomaticRechargePaymentMathodSelect automaticRechargePaymentMathodSelect2 = AutomaticRechargePaymentMathodSelect.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        automaticRechargePaymentMathodSelect2.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        automaticRechargePaymentMathodSelect2.endLoadingBehavior();
                        automaticRechargePaymentMathodSelect2.showError(automaticRechargePaymentMathodSelect2.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3) {
                            return;
                        }
                        automaticRechargePaymentMathodSelect2.endLoadingBehavior();
                        CardsResponse data = contentIfNotHandled.getData();
                        if (data != null) {
                            CardsData data2 = data.getData();
                            checkBilllingAgreementViewModel = automaticRechargePaymentMathodSelect2.getCheckBilllingAgreementViewModel();
                            automaticRechargePaymentMathodSelect2.initView(data2, checkBilllingAgreementViewModel.getHasBillingAgreement());
                        }
                    }
                }
            }
        }));
        getPerformBilllingAgreementViewModel().getPerformBillingAgreement().observe(getViewLifecycleOwner(), new AutomaticRechargePaymentMathodSelect$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends PerformBillingAgreementResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargePaymentMathodSelect$onViewCreated$3

            /* compiled from: AutomaticRechargePaymentMathodSelect.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends PerformBillingAgreementResponse>> event) {
                invoke2((Event<Resource<PerformBillingAgreementResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<PerformBillingAgreementResponse>> event) {
                Resource<PerformBillingAgreementResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    AutomaticRechargePaymentMathodSelect automaticRechargePaymentMathodSelect2 = AutomaticRechargePaymentMathodSelect.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        automaticRechargePaymentMathodSelect2.beginLoadingBehaviorPerformBillingAgreement();
                        return;
                    }
                    if (i != 2) {
                        if (i != 3) {
                            return;
                        }
                        ExtensionFunctionsKt.hideKeyboard(automaticRechargePaymentMathodSelect2);
                        PerformBillingAgreementResponse data = contentIfNotHandled.getData();
                        if (data != null) {
                            automaticRechargePaymentMathodSelect2.endLoadingBehaviorPerformBillingAgreement();
                            automaticRechargePaymentMathodSelect2.startWebViewWithPayPalLink(data);
                            return;
                        }
                        return;
                    }
                    automaticRechargePaymentMathodSelect2.endLoadingBehaviorPerformBillingAgreement();
                    if (contentIfNotHandled.getCode() == 422) {
                        String msg = contentIfNotHandled.getMsg();
                        if (msg == null) {
                            msg = automaticRechargePaymentMathodSelect2.getString(R.string.error_request);
                            Intrinsics.checkNotNullExpressionValue(msg, "getString(...)");
                        }
                        automaticRechargePaymentMathodSelect2.showSoftError(msg);
                        return;
                    }
                    automaticRechargePaymentMathodSelect2.showError(automaticRechargePaymentMathodSelect2.getErrorMessageFromResource(contentIfNotHandled));
                }
            }
        }));
        getDeleteCardsViewModel().getDeleteCardResource().observe(getViewLifecycleOwner(), new AutomaticRechargePaymentMathodSelect$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends DeleteCardResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargePaymentMathodSelect$onViewCreated$4

            /* compiled from: AutomaticRechargePaymentMathodSelect.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends DeleteCardResponse>> event) {
                invoke2((Event<Resource<DeleteCardResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<DeleteCardResponse>> event) {
                CheckBillingAgreementViewModel checkBilllingAgreementViewModel;
                Resource<DeleteCardResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    AutomaticRechargePaymentMathodSelect automaticRechargePaymentMathodSelect2 = AutomaticRechargePaymentMathodSelect.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        automaticRechargePaymentMathodSelect2.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        automaticRechargePaymentMathodSelect2.endLoadingBehavior();
                        automaticRechargePaymentMathodSelect2.showError(automaticRechargePaymentMathodSelect2.getErrorMessageFromResource(contentIfNotHandled));
                        return;
                    }
                    if (i != 3) {
                        return;
                    }
                    automaticRechargePaymentMathodSelect2.endLoadingBehavior();
                    if (contentIfNotHandled.getData() != null) {
                        checkBilllingAgreementViewModel = automaticRechargePaymentMathodSelect2.getCheckBilllingAgreementViewModel();
                        checkBilllingAgreementViewModel.checkBillingAgreement();
                        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(automaticRechargePaymentMathodSelect2.requireContext());
                        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
                        ParametersBuilder parametersBuilder = new ParametersBuilder();
                        parametersBuilder.param("card_was_deleted", "Se eliminó una tarjeta de las formas de pago");
                        firebaseAnalytics.logEvent("card_was_deleted", parametersBuilder.getZza());
                        String string = automaticRechargePaymentMathodSelect2.getString(R.string.message_delete_card_success);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        automaticRechargePaymentMathodSelect2.showSuccess(string);
                    }
                }
            }
        }));
        getCloseBilllingAgreementViewModel().getCloseBillingAgreement().observe(getViewLifecycleOwner(), new AutomaticRechargePaymentMathodSelect$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends CloseBillingAgreementResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargePaymentMathodSelect$onViewCreated$5

            /* compiled from: AutomaticRechargePaymentMathodSelect.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends CloseBillingAgreementResponse>> event) {
                invoke2((Event<Resource<CloseBillingAgreementResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<CloseBillingAgreementResponse>> event) {
                CheckBillingAgreementViewModel checkBilllingAgreementViewModel;
                Resource<CloseBillingAgreementResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    AutomaticRechargePaymentMathodSelect automaticRechargePaymentMathodSelect2 = AutomaticRechargePaymentMathodSelect.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        automaticRechargePaymentMathodSelect2.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        automaticRechargePaymentMathodSelect2.endLoadingBehavior();
                        if (contentIfNotHandled.getCode() == 422) {
                            String msg = contentIfNotHandled.getMsg();
                            if (msg == null) {
                                msg = automaticRechargePaymentMathodSelect2.getString(R.string.error_request);
                                Intrinsics.checkNotNullExpressionValue(msg, "getString(...)");
                            }
                            automaticRechargePaymentMathodSelect2.showSoftError(msg);
                            return;
                        }
                        automaticRechargePaymentMathodSelect2.showError(automaticRechargePaymentMathodSelect2.getErrorMessageFromResource(contentIfNotHandled));
                        return;
                    }
                    if (i != 3) {
                        return;
                    }
                    ExtensionFunctionsKt.hideKeyboard(automaticRechargePaymentMathodSelect2);
                    if (contentIfNotHandled.getData() != null) {
                        checkBilllingAgreementViewModel = automaticRechargePaymentMathodSelect2.getCheckBilllingAgreementViewModel();
                        checkBilllingAgreementViewModel.checkBillingAgreement();
                        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(automaticRechargePaymentMathodSelect2.requireContext());
                        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
                        ParametersBuilder parametersBuilder = new ParametersBuilder();
                        parametersBuilder.param("paypal_was_deleted", "Se desvinculo Paypal de las recargas automáticas");
                        firebaseAnalytics.logEvent("paypal_was_deleted", parametersBuilder.getZza());
                        String string = automaticRechargePaymentMathodSelect2.getString(R.string.message_desvinculate_paypal_success);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        automaticRechargePaymentMathodSelect2.showSuccess(string);
                    }
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initView(CardsData cardsData, boolean hasBillingAgreement) {
        this.accountCardListAux = new ArrayList();
        FragmentMyCardsBinding fragmentMyCardsBinding = null;
        if (hasBillingAgreement) {
            FragmentMyCardsBinding fragmentMyCardsBinding2 = this._binding;
            if (fragmentMyCardsBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentMyCardsBinding2 = null;
            }
            fragmentMyCardsBinding2.txtAddPaypalPayment.setVisibility(8);
            Iterator<AccountCard> it = cardsData.getAccountCardList().iterator();
            while (it.hasNext()) {
                this.accountCardListAux.add(it.next());
            }
            this.accountCardListAux.add(new AccountCard("paypal", "paypal", "", "", "", null));
        } else {
            Iterator<AccountCard> it2 = cardsData.getAccountCardList().iterator();
            while (it2.hasNext()) {
                this.accountCardListAux.add(it2.next());
            }
            FragmentMyCardsBinding fragmentMyCardsBinding3 = this._binding;
            if (fragmentMyCardsBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentMyCardsBinding3 = null;
            }
            fragmentMyCardsBinding3.txtAddPaypalPayment.setVisibility(0);
        }
        List<AccountCard> list = this.accountCardListAux;
        if (list == null || list.isEmpty()) {
            FragmentMyCardsBinding fragmentMyCardsBinding4 = this._binding;
            if (fragmentMyCardsBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentMyCardsBinding4 = null;
            }
            fragmentMyCardsBinding4.txtLabelTitle.setVisibility(0);
            FragmentMyCardsBinding fragmentMyCardsBinding5 = this._binding;
            if (fragmentMyCardsBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentMyCardsBinding5 = null;
            }
            fragmentMyCardsBinding5.rvCards.setVisibility(4);
            FragmentMyCardsBinding fragmentMyCardsBinding6 = this._binding;
            if (fragmentMyCardsBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentMyCardsBinding = fragmentMyCardsBinding6;
            }
            fragmentMyCardsBinding.rvCards.setEnabled(false);
            return;
        }
        FragmentMyCardsBinding fragmentMyCardsBinding7 = this._binding;
        if (fragmentMyCardsBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyCardsBinding7 = null;
        }
        fragmentMyCardsBinding7.txtLabelTitle.setVisibility(8);
        FragmentMyCardsBinding fragmentMyCardsBinding8 = this._binding;
        if (fragmentMyCardsBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyCardsBinding8 = null;
        }
        fragmentMyCardsBinding8.rvCards.setVisibility(0);
        FragmentMyCardsBinding fragmentMyCardsBinding9 = this._binding;
        if (fragmentMyCardsBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyCardsBinding9 = null;
        }
        fragmentMyCardsBinding9.rvCards.setEnabled(true);
        FragmentMyCardsBinding fragmentMyCardsBinding10 = this._binding;
        if (fragmentMyCardsBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentMyCardsBinding = fragmentMyCardsBinding10;
        }
        fragmentMyCardsBinding.rvCards.setAdapter(getAccountCardListAdapter());
        getAccountCardListAdapter().submitList(this.accountCardListAux);
        getAccountCardListAdapter().setOnItemClickListener(new Function1<AccountCard, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargePaymentMathodSelect$initView$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AccountCard accountCard) {
                invoke2(accountCard);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(AccountCard accountCard) {
                String str;
                Intrinsics.checkNotNullParameter(accountCard, "accountCard");
                AutomaticRechargePaymentMathodSelect automaticRechargePaymentMathodSelect = AutomaticRechargePaymentMathodSelect.this;
                AutomaticRechargePaymentMathodSelectDirections.Companion companion = AutomaticRechargePaymentMathodSelectDirections.INSTANCE;
                str = AutomaticRechargePaymentMathodSelect.this.rechargeType;
                if (str == null) {
                    str = "";
                }
                automaticRechargePaymentMathodSelect.safeNav(companion.actionAutomaticRechargePaymentMathodSelectToAutomaticRechargeConfigFragment(new AutomaticRechargeRequest(str, null, null, null, null, accountCard.getCardID(), "", 30, null)));
            }
        });
        getAccountCardListAdapter().setOnItemClickListenerDeleteCard(new Function1<AccountCard, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargePaymentMathodSelect$initView$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AccountCard accountCard) {
                invoke2(accountCard);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(final AccountCard accountCard) {
                Intrinsics.checkNotNullParameter(accountCard, "accountCard");
                if (Intrinsics.areEqual(accountCard.getCardType(), AutomaticRechargePaymentMathodSelect.this.getString(R.string.paypal))) {
                    AutomaticRechargePaymentMathodSelect automaticRechargePaymentMathodSelect = AutomaticRechargePaymentMathodSelect.this;
                    String string = automaticRechargePaymentMathodSelect.getString(R.string.alert_easytrip_delete_payment_method_title);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String string2 = AutomaticRechargePaymentMathodSelect.this.getString(R.string.alert_easytrip_desvincular_account_paypal);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    final AutomaticRechargePaymentMathodSelect automaticRechargePaymentMathodSelect2 = AutomaticRechargePaymentMathodSelect.this;
                    automaticRechargePaymentMathodSelect.showConfirmTitleDialogDelete(string, string2, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargePaymentMathodSelect$initView$2.1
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
                            CloseBillingAgreementViewModel closeBilllingAgreementViewModel;
                            closeBilllingAgreementViewModel = AutomaticRechargePaymentMathodSelect.this.getCloseBilllingAgreementViewModel();
                            closeBilllingAgreementViewModel.closeBillingAgreement();
                        }
                    });
                    return;
                }
                AutomaticRechargePaymentMathodSelect automaticRechargePaymentMathodSelect3 = AutomaticRechargePaymentMathodSelect.this;
                String string3 = automaticRechargePaymentMathodSelect3.getString(R.string.alert_easytrip_delete_payment_method_title);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String string4 = AutomaticRechargePaymentMathodSelect.this.getString(R.string.alert_easytrip_delete_payment_method_info);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                final AutomaticRechargePaymentMathodSelect automaticRechargePaymentMathodSelect4 = AutomaticRechargePaymentMathodSelect.this;
                automaticRechargePaymentMathodSelect3.showConfirmTitleDialogDelete(string3, string4, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargePaymentMathodSelect$initView$2.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                        DeleteCardViewModel deleteCardsViewModel;
                        DeleteCardViewModel deleteCardsViewModel2;
                        deleteCardsViewModel = AutomaticRechargePaymentMathodSelect.this.getDeleteCardsViewModel();
                        deleteCardsViewModel.setCardID(accountCard.getCardID());
                        deleteCardsViewModel2 = AutomaticRechargePaymentMathodSelect.this.getDeleteCardsViewModel();
                        deleteCardsViewModel2.deleteCard();
                    }
                });
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View p0) {
        FragmentMyCardsBinding fragmentMyCardsBinding = null;
        Integer valueOf = p0 != null ? Integer.valueOf(p0.getId()) : null;
        FragmentMyCardsBinding fragmentMyCardsBinding2 = this._binding;
        if (fragmentMyCardsBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyCardsBinding2 = null;
        }
        int id = fragmentMyCardsBinding2.txtAddNewCard.getId();
        if (valueOf != null && valueOf.intValue() == id) {
            safeNav(AutomaticRechargePaymentMathodSelectDirections.INSTANCE.actionAutomaticRechargePaymentMathodSelectToAddNewCardFragment());
            return;
        }
        FragmentMyCardsBinding fragmentMyCardsBinding3 = this._binding;
        if (fragmentMyCardsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentMyCardsBinding = fragmentMyCardsBinding3;
        }
        int id2 = fragmentMyCardsBinding.txtAddPaypalPayment.getId();
        if (valueOf != null && valueOf.intValue() == id2) {
            getPerformBilllingAgreementViewModel().checkBillingAgreement();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startWebViewWithPayPalLink(PerformBillingAgreementResponse performBillingAgreementResponse) {
        String str;
        AutomaticRechargePaymentMathodSelectDirections.Companion companion = AutomaticRechargePaymentMathodSelectDirections.INSTANCE;
        PerformBillingAgreementData data = performBillingAgreementResponse.getData();
        if (data == null || (str = data.getLink()) == null) {
            str = "";
        }
        safeNav(companion.actionAutomaticRechargePaymentMathodSelectToWebviewPayPalFragment(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentMyCardsBinding fragmentMyCardsBinding = this._binding;
        FragmentMyCardsBinding fragmentMyCardsBinding2 = null;
        if (fragmentMyCardsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyCardsBinding = null;
        }
        fragmentMyCardsBinding.loader.setVisibility(0);
        FragmentMyCardsBinding fragmentMyCardsBinding3 = this._binding;
        if (fragmentMyCardsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyCardsBinding3 = null;
        }
        fragmentMyCardsBinding3.rvCards.setVisibility(4);
        FragmentMyCardsBinding fragmentMyCardsBinding4 = this._binding;
        if (fragmentMyCardsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyCardsBinding4 = null;
        }
        fragmentMyCardsBinding4.txtAddNewCard.setVisibility(8);
        FragmentMyCardsBinding fragmentMyCardsBinding5 = this._binding;
        if (fragmentMyCardsBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentMyCardsBinding2 = fragmentMyCardsBinding5;
        }
        fragmentMyCardsBinding2.txtAddPaypalPayment.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentMyCardsBinding fragmentMyCardsBinding = this._binding;
        FragmentMyCardsBinding fragmentMyCardsBinding2 = null;
        if (fragmentMyCardsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyCardsBinding = null;
        }
        fragmentMyCardsBinding.loader.setVisibility(8);
        FragmentMyCardsBinding fragmentMyCardsBinding3 = this._binding;
        if (fragmentMyCardsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyCardsBinding3 = null;
        }
        fragmentMyCardsBinding3.rvCards.setVisibility(0);
        FragmentMyCardsBinding fragmentMyCardsBinding4 = this._binding;
        if (fragmentMyCardsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentMyCardsBinding2 = fragmentMyCardsBinding4;
        }
        fragmentMyCardsBinding2.txtAddNewCard.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehaviorPerformBillingAgreement() {
        FragmentMyCardsBinding fragmentMyCardsBinding = this._binding;
        FragmentMyCardsBinding fragmentMyCardsBinding2 = null;
        if (fragmentMyCardsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyCardsBinding = null;
        }
        fragmentMyCardsBinding.txtAddPaypalPayment.setVisibility(4);
        FragmentMyCardsBinding fragmentMyCardsBinding3 = this._binding;
        if (fragmentMyCardsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyCardsBinding3 = null;
        }
        fragmentMyCardsBinding3.txtAddNewCard.setVisibility(4);
        FragmentMyCardsBinding fragmentMyCardsBinding4 = this._binding;
        if (fragmentMyCardsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentMyCardsBinding2 = fragmentMyCardsBinding4;
        }
        fragmentMyCardsBinding2.loaderPaypal.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehaviorPerformBillingAgreement() {
        FragmentMyCardsBinding fragmentMyCardsBinding = this._binding;
        FragmentMyCardsBinding fragmentMyCardsBinding2 = null;
        if (fragmentMyCardsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyCardsBinding = null;
        }
        fragmentMyCardsBinding.txtAddPaypalPayment.setVisibility(0);
        FragmentMyCardsBinding fragmentMyCardsBinding3 = this._binding;
        if (fragmentMyCardsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyCardsBinding3 = null;
        }
        fragmentMyCardsBinding3.txtAddNewCard.setVisibility(0);
        FragmentMyCardsBinding fragmentMyCardsBinding4 = this._binding;
        if (fragmentMyCardsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentMyCardsBinding2 = fragmentMyCardsBinding4;
        }
        fragmentMyCardsBinding2.loaderPaypal.setVisibility(8);
    }

    public AutomaticRechargePaymentMathodSelect() {
        final AutomaticRechargePaymentMathodSelect automaticRechargePaymentMathodSelect = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargePaymentMathodSelect$cardsViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = AutomaticRechargePaymentMathodSelect.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new CardsViewModelFactory(new TokenManager(requireContext));
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargePaymentMathodSelect$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargePaymentMathodSelect$special$$inlined$viewModels$default$2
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
        this.cardsViewModel = FragmentViewModelLazyKt.createViewModelLazy(automaticRechargePaymentMathodSelect, Reflection.getOrCreateKotlinClass(CardsViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargePaymentMathodSelect$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargePaymentMathodSelect$special$$inlined$viewModels$default$4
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
        this.accountCardListAdapter = LazyKt.lazy(new Function0<AccountCardListAdapter>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargePaymentMathodSelect$accountCardListAdapter$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final AccountCardListAdapter invoke() {
                Context requireContext = AutomaticRechargePaymentMathodSelect.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new AccountCardListAdapter(requireContext);
            }
        });
        Function0<ViewModelProvider.Factory> function04 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargePaymentMathodSelect$checkBilllingAgreementViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = AutomaticRechargePaymentMathodSelect.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new CheckBillingAgreementViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function05 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargePaymentMathodSelect$special$$inlined$viewModels$default$6
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy2 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargePaymentMathodSelect$special$$inlined$viewModels$default$7
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.checkBilllingAgreementViewModel = FragmentViewModelLazyKt.createViewModelLazy(automaticRechargePaymentMathodSelect, Reflection.getOrCreateKotlinClass(CheckBillingAgreementViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargePaymentMathodSelect$special$$inlined$viewModels$default$8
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargePaymentMathodSelect$special$$inlined$viewModels$default$9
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
        Function0<ViewModelProvider.Factory> function06 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargePaymentMathodSelect$performBilllingAgreementViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = AutomaticRechargePaymentMathodSelect.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new PerformBillingAgreementViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function07 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargePaymentMathodSelect$special$$inlined$viewModels$default$11
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy3 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargePaymentMathodSelect$special$$inlined$viewModels$default$12
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.performBilllingAgreementViewModel = FragmentViewModelLazyKt.createViewModelLazy(automaticRechargePaymentMathodSelect, Reflection.getOrCreateKotlinClass(PerformBillingAgreementViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargePaymentMathodSelect$special$$inlined$viewModels$default$13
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargePaymentMathodSelect$special$$inlined$viewModels$default$14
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
        Function0<ViewModelProvider.Factory> function08 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargePaymentMathodSelect$deleteCardsViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = AutomaticRechargePaymentMathodSelect.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new DeleteCardViewModelFactory(new TokenManager(requireContext));
            }
        };
        final Function0<Fragment> function09 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargePaymentMathodSelect$special$$inlined$viewModels$default$16
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy4 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargePaymentMathodSelect$special$$inlined$viewModels$default$17
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.deleteCardsViewModel = FragmentViewModelLazyKt.createViewModelLazy(automaticRechargePaymentMathodSelect, Reflection.getOrCreateKotlinClass(DeleteCardViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargePaymentMathodSelect$special$$inlined$viewModels$default$18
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargePaymentMathodSelect$special$$inlined$viewModels$default$19
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                ViewModelStoreOwner m3794viewModels$lambda1;
                CreationExtras creationExtras;
                Function0 function010 = Function0.this;
                if (function010 != null && (creationExtras = (CreationExtras) function010.invoke()) != null) {
                    return creationExtras;
                }
                m3794viewModels$lambda1 = FragmentViewModelLazyKt.m3794viewModels$lambda1(lazy4);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = m3794viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) m3794viewModels$lambda1 : null;
                return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            }
        }, function08);
        Function0<ViewModelProvider.Factory> function010 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargePaymentMathodSelect$closeBilllingAgreementViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = AutomaticRechargePaymentMathodSelect.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new CloseBillingAgreementViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function011 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargePaymentMathodSelect$special$$inlined$viewModels$default$21
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy5 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargePaymentMathodSelect$special$$inlined$viewModels$default$22
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.closeBilllingAgreementViewModel = FragmentViewModelLazyKt.createViewModelLazy(automaticRechargePaymentMathodSelect, Reflection.getOrCreateKotlinClass(CloseBillingAgreementViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargePaymentMathodSelect$special$$inlined$viewModels$default$23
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargePaymentMathodSelect$special$$inlined$viewModels$default$24
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                ViewModelStoreOwner m3794viewModels$lambda1;
                CreationExtras creationExtras;
                Function0 function012 = Function0.this;
                if (function012 != null && (creationExtras = (CreationExtras) function012.invoke()) != null) {
                    return creationExtras;
                }
                m3794viewModels$lambda1 = FragmentViewModelLazyKt.m3794viewModels$lambda1(lazy5);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = m3794viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) m3794viewModels$lambda1 : null;
                return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            }
        }, function010);
        this.accountCardListAux = new ArrayList();
    }
}
