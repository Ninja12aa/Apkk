package com.easytrip.user.ui.fragments.home.myAccount.deletePaymentsMethods;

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
import com.easytrip.user.R;
import com.easytrip.user.cases.cards.CardsViewModel;
import com.easytrip.user.cases.cards.CardsViewModelFactory;
import com.easytrip.user.cases.deleteCard.DeleteCardViewModel;
import com.easytrip.user.cases.deleteCard.DeleteCardViewModelFactory;
import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.core.models.AccountCard;
import com.easytrip.user.core.models.CardsData;
import com.easytrip.user.core.models.CardsResponse;
import com.easytrip.user.core.models.DeleteCardResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentDeletePaymentsMethodsBinding;
import com.easytrip.user.ui.adapter.AccountCardDeleteListAdapter;
import com.easytrip.user.ui.fragments.BaseFragment;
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

/* compiled from: DeletePaymentsMethodsFragment.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0016H\u0002J\u0010\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0012\u0010\u001b\u001a\u00020\u00162\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J&\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u001a\u0010$\u001a\u00020\u00162\u0006\u0010%\u001a\u00020\u001f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0012\u0010\u0013¨\u0006&"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myAccount/deletePaymentsMethods/DeletePaymentsMethodsFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentDeletePaymentsMethodsBinding;", "accountCardDeleteListAdapter", "Lcom/easytrip/user/ui/adapter/AccountCardDeleteListAdapter;", "getAccountCardDeleteListAdapter", "()Lcom/easytrip/user/ui/adapter/AccountCardDeleteListAdapter;", "accountCardDeleteListAdapter$delegate", "Lkotlin/Lazy;", "cardsViewModel", "Lcom/easytrip/user/cases/cards/CardsViewModel;", "getCardsViewModel", "()Lcom/easytrip/user/cases/cards/CardsViewModel;", "cardsViewModel$delegate", "deleteCardsViewModel", "Lcom/easytrip/user/cases/deleteCard/DeleteCardViewModel;", "getDeleteCardsViewModel", "()Lcom/easytrip/user/cases/deleteCard/DeleteCardViewModel;", "deleteCardsViewModel$delegate", "beginLoadingBehavior", "", "endLoadingBehavior", "initView", "cardsData", "Lcom/easytrip/user/core/models/CardsData;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class DeletePaymentsMethodsFragment extends BaseFragment {
    private FragmentDeletePaymentsMethodsBinding _binding;

    /* renamed from: accountCardDeleteListAdapter$delegate, reason: from kotlin metadata */
    private final Lazy accountCardDeleteListAdapter;

    /* renamed from: cardsViewModel$delegate, reason: from kotlin metadata */
    private final Lazy cardsViewModel;

    /* renamed from: deleteCardsViewModel$delegate, reason: from kotlin metadata */
    private final Lazy deleteCardsViewModel;

    private final CardsViewModel getCardsViewModel() {
        return (CardsViewModel) this.cardsViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DeleteCardViewModel getDeleteCardsViewModel() {
        return (DeleteCardViewModel) this.deleteCardsViewModel.getValue();
    }

    private final AccountCardDeleteListAdapter getAccountCardDeleteListAdapter() {
        return (AccountCardDeleteListAdapter) this.accountCardDeleteListAdapter.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(requireContext());
        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
        ParametersBuilder parametersBuilder = new ParametersBuilder();
        parametersBuilder.param(FirebaseAnalytics.Param.SCREEN_NAME, "Tarjetas");
        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, parametersBuilder.getZza());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_delete_payments_methods, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentDeletePaymentsMethodsBinding fragmentDeletePaymentsMethodsBinding = (FragmentDeletePaymentsMethodsBinding) inflate;
        this._binding = fragmentDeletePaymentsMethodsBinding;
        if (fragmentDeletePaymentsMethodsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentDeletePaymentsMethodsBinding = null;
        }
        return fragmentDeletePaymentsMethodsBinding.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getCardsViewModel().getCards();
        getCardsViewModel().getCardsResource().observe(getViewLifecycleOwner(), new DeletePaymentsMethodsFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends CardsResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.deletePaymentsMethods.DeletePaymentsMethodsFragment$onViewCreated$1

            /* compiled from: DeletePaymentsMethodsFragment.kt */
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
                Resource<CardsResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    DeletePaymentsMethodsFragment deletePaymentsMethodsFragment = DeletePaymentsMethodsFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        deletePaymentsMethodsFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        deletePaymentsMethodsFragment.endLoadingBehavior();
                        deletePaymentsMethodsFragment.showError(deletePaymentsMethodsFragment.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3) {
                            return;
                        }
                        deletePaymentsMethodsFragment.endLoadingBehavior();
                        CardsResponse data = contentIfNotHandled.getData();
                        if (data != null) {
                            deletePaymentsMethodsFragment.initView(data.getData());
                        }
                    }
                }
            }
        }));
        getDeleteCardsViewModel().getDeleteCardResource().observe(getViewLifecycleOwner(), new DeletePaymentsMethodsFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends DeleteCardResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.deletePaymentsMethods.DeletePaymentsMethodsFragment$onViewCreated$2

            /* compiled from: DeletePaymentsMethodsFragment.kt */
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
                Resource<DeleteCardResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    DeletePaymentsMethodsFragment deletePaymentsMethodsFragment = DeletePaymentsMethodsFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        deletePaymentsMethodsFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        deletePaymentsMethodsFragment.endLoadingBehavior();
                        deletePaymentsMethodsFragment.showError(deletePaymentsMethodsFragment.getErrorMessageFromResource(contentIfNotHandled));
                        return;
                    }
                    if (i != 3) {
                        return;
                    }
                    deletePaymentsMethodsFragment.endLoadingBehavior();
                    if (contentIfNotHandled.getData() != null) {
                        FragmentKt.findNavController(deletePaymentsMethodsFragment).popBackStack();
                        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(deletePaymentsMethodsFragment.requireContext());
                        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
                        ParametersBuilder parametersBuilder = new ParametersBuilder();
                        parametersBuilder.param("card_was_deleted", "Se eliminó una tarjeta de las formas de pago");
                        firebaseAnalytics.logEvent("card_was_deleted", parametersBuilder.getZza());
                        String string = deletePaymentsMethodsFragment.getString(R.string.message_delete_card_success);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        deletePaymentsMethodsFragment.showSuccess(string);
                    }
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initView(CardsData cardsData) {
        List<AccountCard> accountCardList = cardsData.getAccountCardList();
        FragmentDeletePaymentsMethodsBinding fragmentDeletePaymentsMethodsBinding = null;
        if (accountCardList == null || accountCardList.isEmpty()) {
            FragmentDeletePaymentsMethodsBinding fragmentDeletePaymentsMethodsBinding2 = this._binding;
            if (fragmentDeletePaymentsMethodsBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentDeletePaymentsMethodsBinding2 = null;
            }
            fragmentDeletePaymentsMethodsBinding2.txtLabelTitle.setVisibility(0);
            FragmentDeletePaymentsMethodsBinding fragmentDeletePaymentsMethodsBinding3 = this._binding;
            if (fragmentDeletePaymentsMethodsBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentDeletePaymentsMethodsBinding3 = null;
            }
            fragmentDeletePaymentsMethodsBinding3.rvCards.setVisibility(4);
            FragmentDeletePaymentsMethodsBinding fragmentDeletePaymentsMethodsBinding4 = this._binding;
            if (fragmentDeletePaymentsMethodsBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentDeletePaymentsMethodsBinding4 = null;
            }
            fragmentDeletePaymentsMethodsBinding4.rvCards.setEnabled(false);
        } else {
            FragmentDeletePaymentsMethodsBinding fragmentDeletePaymentsMethodsBinding5 = this._binding;
            if (fragmentDeletePaymentsMethodsBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentDeletePaymentsMethodsBinding5 = null;
            }
            fragmentDeletePaymentsMethodsBinding5.txtLabelTitle.setVisibility(8);
            FragmentDeletePaymentsMethodsBinding fragmentDeletePaymentsMethodsBinding6 = this._binding;
            if (fragmentDeletePaymentsMethodsBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentDeletePaymentsMethodsBinding6 = null;
            }
            fragmentDeletePaymentsMethodsBinding6.rvCards.setVisibility(0);
            FragmentDeletePaymentsMethodsBinding fragmentDeletePaymentsMethodsBinding7 = this._binding;
            if (fragmentDeletePaymentsMethodsBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentDeletePaymentsMethodsBinding7 = null;
            }
            fragmentDeletePaymentsMethodsBinding7.rvCards.setEnabled(true);
            FragmentDeletePaymentsMethodsBinding fragmentDeletePaymentsMethodsBinding8 = this._binding;
            if (fragmentDeletePaymentsMethodsBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentDeletePaymentsMethodsBinding8 = null;
            }
            fragmentDeletePaymentsMethodsBinding8.rvCards.setAdapter(getAccountCardDeleteListAdapter());
            getAccountCardDeleteListAdapter().submitList(cardsData.getAccountCardList());
            getAccountCardDeleteListAdapter().setOnItemClickListener(new Function1<AccountCard, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.deletePaymentsMethods.DeletePaymentsMethodsFragment$initView$1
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
                    DeletePaymentsMethodsFragment deletePaymentsMethodsFragment = DeletePaymentsMethodsFragment.this;
                    String string = deletePaymentsMethodsFragment.getString(R.string.alert_easytrip_delete_payment_method_title);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String string2 = DeletePaymentsMethodsFragment.this.getString(R.string.alert_easytrip_delete_payment_method_info);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    final DeletePaymentsMethodsFragment deletePaymentsMethodsFragment2 = DeletePaymentsMethodsFragment.this;
                    deletePaymentsMethodsFragment.showConfirmTitleDialogDelete(string, string2, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.deletePaymentsMethods.DeletePaymentsMethodsFragment$initView$1.1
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
                            deleteCardsViewModel = DeletePaymentsMethodsFragment.this.getDeleteCardsViewModel();
                            deleteCardsViewModel.setCardID(accountCard.getCardID());
                            deleteCardsViewModel2 = DeletePaymentsMethodsFragment.this.getDeleteCardsViewModel();
                            deleteCardsViewModel2.deleteCard();
                        }
                    });
                }
            });
        }
        FragmentDeletePaymentsMethodsBinding fragmentDeletePaymentsMethodsBinding9 = this._binding;
        if (fragmentDeletePaymentsMethodsBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentDeletePaymentsMethodsBinding = fragmentDeletePaymentsMethodsBinding9;
        }
        fragmentDeletePaymentsMethodsBinding.txtAddNewCard.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.deletePaymentsMethods.DeletePaymentsMethodsFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeletePaymentsMethodsFragment.initView$lambda$1(DeletePaymentsMethodsFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(DeletePaymentsMethodsFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(DeletePaymentsMethodsFragmentDirections.INSTANCE.actionDeletePaymentsMethodsFragmentToAddNewCardFragment());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentDeletePaymentsMethodsBinding fragmentDeletePaymentsMethodsBinding = this._binding;
        FragmentDeletePaymentsMethodsBinding fragmentDeletePaymentsMethodsBinding2 = null;
        if (fragmentDeletePaymentsMethodsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentDeletePaymentsMethodsBinding = null;
        }
        fragmentDeletePaymentsMethodsBinding.loader.setVisibility(8);
        FragmentDeletePaymentsMethodsBinding fragmentDeletePaymentsMethodsBinding3 = this._binding;
        if (fragmentDeletePaymentsMethodsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentDeletePaymentsMethodsBinding3 = null;
        }
        fragmentDeletePaymentsMethodsBinding3.rvCards.setVisibility(0);
        FragmentDeletePaymentsMethodsBinding fragmentDeletePaymentsMethodsBinding4 = this._binding;
        if (fragmentDeletePaymentsMethodsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentDeletePaymentsMethodsBinding2 = fragmentDeletePaymentsMethodsBinding4;
        }
        fragmentDeletePaymentsMethodsBinding2.txtAddNewCard.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentDeletePaymentsMethodsBinding fragmentDeletePaymentsMethodsBinding = this._binding;
        FragmentDeletePaymentsMethodsBinding fragmentDeletePaymentsMethodsBinding2 = null;
        if (fragmentDeletePaymentsMethodsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentDeletePaymentsMethodsBinding = null;
        }
        fragmentDeletePaymentsMethodsBinding.loader.setVisibility(0);
        FragmentDeletePaymentsMethodsBinding fragmentDeletePaymentsMethodsBinding3 = this._binding;
        if (fragmentDeletePaymentsMethodsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentDeletePaymentsMethodsBinding3 = null;
        }
        fragmentDeletePaymentsMethodsBinding3.rvCards.setVisibility(8);
        FragmentDeletePaymentsMethodsBinding fragmentDeletePaymentsMethodsBinding4 = this._binding;
        if (fragmentDeletePaymentsMethodsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentDeletePaymentsMethodsBinding2 = fragmentDeletePaymentsMethodsBinding4;
        }
        fragmentDeletePaymentsMethodsBinding2.txtAddNewCard.setVisibility(8);
    }

    public DeletePaymentsMethodsFragment() {
        final DeletePaymentsMethodsFragment deletePaymentsMethodsFragment = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.deletePaymentsMethods.DeletePaymentsMethodsFragment$cardsViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = DeletePaymentsMethodsFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new CardsViewModelFactory(new TokenManager(requireContext));
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.deletePaymentsMethods.DeletePaymentsMethodsFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.deletePaymentsMethods.DeletePaymentsMethodsFragment$special$$inlined$viewModels$default$2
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
        this.cardsViewModel = FragmentViewModelLazyKt.createViewModelLazy(deletePaymentsMethodsFragment, Reflection.getOrCreateKotlinClass(CardsViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.deletePaymentsMethods.DeletePaymentsMethodsFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.deletePaymentsMethods.DeletePaymentsMethodsFragment$special$$inlined$viewModels$default$4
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
        Function0<ViewModelProvider.Factory> function04 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.deletePaymentsMethods.DeletePaymentsMethodsFragment$deleteCardsViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = DeletePaymentsMethodsFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new DeleteCardViewModelFactory(new TokenManager(requireContext));
            }
        };
        final Function0<Fragment> function05 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.deletePaymentsMethods.DeletePaymentsMethodsFragment$special$$inlined$viewModels$default$6
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy2 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.deletePaymentsMethods.DeletePaymentsMethodsFragment$special$$inlined$viewModels$default$7
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.deleteCardsViewModel = FragmentViewModelLazyKt.createViewModelLazy(deletePaymentsMethodsFragment, Reflection.getOrCreateKotlinClass(DeleteCardViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.deletePaymentsMethods.DeletePaymentsMethodsFragment$special$$inlined$viewModels$default$8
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.deletePaymentsMethods.DeletePaymentsMethodsFragment$special$$inlined$viewModels$default$9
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
        this.accountCardDeleteListAdapter = LazyKt.lazy(new Function0<AccountCardDeleteListAdapter>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.deletePaymentsMethods.DeletePaymentsMethodsFragment$accountCardDeleteListAdapter$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final AccountCardDeleteListAdapter invoke() {
                Context requireContext = DeletePaymentsMethodsFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new AccountCardDeleteListAdapter(requireContext);
            }
        });
    }
}
