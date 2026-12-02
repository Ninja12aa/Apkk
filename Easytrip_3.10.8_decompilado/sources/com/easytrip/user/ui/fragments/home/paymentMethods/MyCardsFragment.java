package com.easytrip.user.ui.fragments.home.paymentMethods;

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
import com.easytrip.user.databinding.FragmentMyCardsBinding;
import com.easytrip.user.ui.adapter.AccountCardListAdapter;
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

/* compiled from: MyCardsFragment.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0016H\u0002J\u0010\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J&\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u001a\u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u001c2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0012\u0010\u0013¨\u0006%"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/paymentMethods/MyCardsFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentMyCardsBinding;", "accountCardListAdapter", "Lcom/easytrip/user/ui/adapter/AccountCardListAdapter;", "getAccountCardListAdapter", "()Lcom/easytrip/user/ui/adapter/AccountCardListAdapter;", "accountCardListAdapter$delegate", "Lkotlin/Lazy;", "cardsViewModel", "Lcom/easytrip/user/cases/cards/CardsViewModel;", "getCardsViewModel", "()Lcom/easytrip/user/cases/cards/CardsViewModel;", "cardsViewModel$delegate", "deleteCardsViewModel", "Lcom/easytrip/user/cases/deleteCard/DeleteCardViewModel;", "getDeleteCardsViewModel", "()Lcom/easytrip/user/cases/deleteCard/DeleteCardViewModel;", "deleteCardsViewModel$delegate", "beginLoadingBehavior", "", "endLoadingBehavior", "initView", "cardsData", "Lcom/easytrip/user/core/models/CardsData;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class MyCardsFragment extends BaseFragment {
    private FragmentMyCardsBinding _binding;

    /* renamed from: accountCardListAdapter$delegate, reason: from kotlin metadata */
    private final Lazy accountCardListAdapter;

    /* renamed from: cardsViewModel$delegate, reason: from kotlin metadata */
    private final Lazy cardsViewModel;

    /* renamed from: deleteCardsViewModel$delegate, reason: from kotlin metadata */
    private final Lazy deleteCardsViewModel;

    private final CardsViewModel getCardsViewModel() {
        return (CardsViewModel) this.cardsViewModel.getValue();
    }

    private final AccountCardListAdapter getAccountCardListAdapter() {
        return (AccountCardListAdapter) this.accountCardListAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DeleteCardViewModel getDeleteCardsViewModel() {
        return (DeleteCardViewModel) this.deleteCardsViewModel.getValue();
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
        return fragmentMyCardsBinding.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getCardsViewModel().getCards();
        getCardsViewModel().getCardsResource().observe(getViewLifecycleOwner(), new MyCardsFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends CardsResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.MyCardsFragment$onViewCreated$1

            /* compiled from: MyCardsFragment.kt */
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
                    MyCardsFragment myCardsFragment = MyCardsFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        myCardsFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        myCardsFragment.endLoadingBehavior();
                        myCardsFragment.showError(myCardsFragment.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3) {
                            return;
                        }
                        myCardsFragment.endLoadingBehavior();
                        CardsResponse data = contentIfNotHandled.getData();
                        if (data != null) {
                            myCardsFragment.initView(data.getData());
                        }
                    }
                }
            }
        }));
        getDeleteCardsViewModel().getDeleteCardResource().observe(getViewLifecycleOwner(), new MyCardsFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends DeleteCardResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.MyCardsFragment$onViewCreated$2

            /* compiled from: MyCardsFragment.kt */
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
                    MyCardsFragment myCardsFragment = MyCardsFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        myCardsFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        myCardsFragment.endLoadingBehavior();
                        myCardsFragment.showError(myCardsFragment.getErrorMessageFromResource(contentIfNotHandled));
                        return;
                    }
                    if (i != 3) {
                        return;
                    }
                    myCardsFragment.endLoadingBehavior();
                    if (contentIfNotHandled.getData() != null) {
                        FragmentKt.findNavController(myCardsFragment).popBackStack();
                        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(myCardsFragment.requireContext());
                        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
                        ParametersBuilder parametersBuilder = new ParametersBuilder();
                        parametersBuilder.param("card_was_deleted", "Se eliminó una tarjeta de las formas de pago");
                        firebaseAnalytics.logEvent("card_was_deleted", parametersBuilder.getZza());
                        String string = myCardsFragment.getString(R.string.message_delete_card_success);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        myCardsFragment.showSuccess(string);
                    }
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initView(CardsData cardsData) {
        List<AccountCard> accountCardList = cardsData.getAccountCardList();
        FragmentMyCardsBinding fragmentMyCardsBinding = null;
        if (accountCardList == null || accountCardList.isEmpty()) {
            FragmentMyCardsBinding fragmentMyCardsBinding2 = this._binding;
            if (fragmentMyCardsBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentMyCardsBinding2 = null;
            }
            fragmentMyCardsBinding2.txtLabelTitle.setVisibility(0);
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
            fragmentMyCardsBinding4.rvCards.setEnabled(false);
        } else {
            FragmentMyCardsBinding fragmentMyCardsBinding5 = this._binding;
            if (fragmentMyCardsBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentMyCardsBinding5 = null;
            }
            fragmentMyCardsBinding5.txtLabelTitle.setVisibility(8);
            FragmentMyCardsBinding fragmentMyCardsBinding6 = this._binding;
            if (fragmentMyCardsBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentMyCardsBinding6 = null;
            }
            fragmentMyCardsBinding6.rvCards.setVisibility(0);
            FragmentMyCardsBinding fragmentMyCardsBinding7 = this._binding;
            if (fragmentMyCardsBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentMyCardsBinding7 = null;
            }
            fragmentMyCardsBinding7.rvCards.setEnabled(true);
            FragmentMyCardsBinding fragmentMyCardsBinding8 = this._binding;
            if (fragmentMyCardsBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentMyCardsBinding8 = null;
            }
            fragmentMyCardsBinding8.rvCards.setAdapter(getAccountCardListAdapter());
            getAccountCardListAdapter().submitList(cardsData.getAccountCardList());
            getAccountCardListAdapter().setOnItemClickListener(new Function1<AccountCard, Unit>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.MyCardsFragment$initView$1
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
                    Intrinsics.checkNotNullParameter(accountCard, "accountCard");
                    MyCardsFragment.this.safeNav(MyCardsFragmentDirections.INSTANCE.actionMyCardsFragmentToSingleRechargeFragment(accountCard));
                }
            });
            getAccountCardListAdapter().setOnItemClickListenerDeleteCard(new Function1<AccountCard, Unit>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.MyCardsFragment$initView$2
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
                    MyCardsFragment myCardsFragment = MyCardsFragment.this;
                    String string = myCardsFragment.getString(R.string.alert_easytrip_delete_payment_method_title);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String string2 = MyCardsFragment.this.getString(R.string.alert_easytrip_delete_payment_method_info);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    final MyCardsFragment myCardsFragment2 = MyCardsFragment.this;
                    myCardsFragment.showConfirmTitleDialogDelete(string, string2, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.MyCardsFragment$initView$2.1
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
                            deleteCardsViewModel = MyCardsFragment.this.getDeleteCardsViewModel();
                            deleteCardsViewModel.setCardID(accountCard.getCardID());
                            deleteCardsViewModel2 = MyCardsFragment.this.getDeleteCardsViewModel();
                            deleteCardsViewModel2.deleteCard();
                        }
                    });
                }
            });
        }
        FragmentMyCardsBinding fragmentMyCardsBinding9 = this._binding;
        if (fragmentMyCardsBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentMyCardsBinding = fragmentMyCardsBinding9;
        }
        fragmentMyCardsBinding.txtAddNewCard.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.MyCardsFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyCardsFragment.initView$lambda$0(MyCardsFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$0(MyCardsFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(MyCardsFragmentDirections.INSTANCE.actionMyCardsFragmentToAddNewCardFragment());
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
    public final void beginLoadingBehavior() {
        FragmentMyCardsBinding fragmentMyCardsBinding = this._binding;
        FragmentMyCardsBinding fragmentMyCardsBinding2 = null;
        if (fragmentMyCardsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyCardsBinding = null;
        }
        fragmentMyCardsBinding.txtAddPaypalPayment.setVisibility(8);
        FragmentMyCardsBinding fragmentMyCardsBinding3 = this._binding;
        if (fragmentMyCardsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyCardsBinding3 = null;
        }
        fragmentMyCardsBinding3.loader.setVisibility(0);
        FragmentMyCardsBinding fragmentMyCardsBinding4 = this._binding;
        if (fragmentMyCardsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyCardsBinding4 = null;
        }
        fragmentMyCardsBinding4.rvCards.setVisibility(4);
        FragmentMyCardsBinding fragmentMyCardsBinding5 = this._binding;
        if (fragmentMyCardsBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentMyCardsBinding2 = fragmentMyCardsBinding5;
        }
        fragmentMyCardsBinding2.txtAddNewCard.setVisibility(8);
    }

    public MyCardsFragment() {
        final MyCardsFragment myCardsFragment = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.MyCardsFragment$cardsViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = MyCardsFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new CardsViewModelFactory(new TokenManager(requireContext));
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.MyCardsFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.MyCardsFragment$special$$inlined$viewModels$default$2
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
        this.cardsViewModel = FragmentViewModelLazyKt.createViewModelLazy(myCardsFragment, Reflection.getOrCreateKotlinClass(CardsViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.MyCardsFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.MyCardsFragment$special$$inlined$viewModels$default$4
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
        this.accountCardListAdapter = LazyKt.lazy(new Function0<AccountCardListAdapter>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.MyCardsFragment$accountCardListAdapter$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final AccountCardListAdapter invoke() {
                Context requireContext = MyCardsFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new AccountCardListAdapter(requireContext);
            }
        });
        Function0<ViewModelProvider.Factory> function04 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.MyCardsFragment$deleteCardsViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = MyCardsFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new DeleteCardViewModelFactory(new TokenManager(requireContext));
            }
        };
        final Function0<Fragment> function05 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.MyCardsFragment$special$$inlined$viewModels$default$6
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy2 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.MyCardsFragment$special$$inlined$viewModels$default$7
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.deleteCardsViewModel = FragmentViewModelLazyKt.createViewModelLazy(myCardsFragment, Reflection.getOrCreateKotlinClass(DeleteCardViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.MyCardsFragment$special$$inlined$viewModels$default$8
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.MyCardsFragment$special$$inlined$viewModels$default$9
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
