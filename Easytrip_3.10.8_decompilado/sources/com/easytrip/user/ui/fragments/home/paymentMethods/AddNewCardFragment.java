package com.easytrip.user.ui.fragments.home.paymentMethods;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.easytrip.user.R;
import com.easytrip.user.cases.countries.CountriesViewModel;
import com.easytrip.user.cases.countries.CountriesViewModelFactory;
import com.easytrip.user.cases.newCard.NewCardFormStateData;
import com.easytrip.user.cases.newCard.NewCardViewModel;
import com.easytrip.user.cases.newCard.NewCardViewModelFactory;
import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.core.models.NewCardData;
import com.easytrip.user.core.models.NewCardResponse;
import com.easytrip.user.core.models.countries.CountriesResponse;
import com.easytrip.user.core.models.countries.CountryObject;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentAddNewCardBinding;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.analytics.ktx.ParametersBuilder;
import com.stripe.android.PaymentConfiguration;
import com.stripe.android.Stripe;
import com.stripe.android.model.Address;
import com.stripe.android.model.CardParams;
import com.stripe.android.model.ConfirmSetupIntentParams;
import com.stripe.android.model.MandateDataParams;
import com.stripe.android.model.PaymentMethodCreateParams;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: AddNewCardFragment.kt */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0014\u001a\u00020\u0013H\u0002J\u0010\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010\u0018\u001a\u00020\u0013H\u0002J\b\u0010\u0019\u001a\u00020\u0013H\u0002J\u0016\u0010\u001a\u001a\u00020\u00132\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002J\b\u0010\u001e\u001a\u00020\u0013H\u0002J\"\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\u0012\u0010%\u001a\u00020\u00132\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J&\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\b\u0010.\u001a\u00020\u0013H\u0016J\u001a\u0010/\u001a\u00020\u00132\u0006\u00100\u001a\u00020)2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/paymentMethods/AddNewCardFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentAddNewCardBinding;", "countriesViewModel", "Lcom/easytrip/user/cases/countries/CountriesViewModel;", "getCountriesViewModel", "()Lcom/easytrip/user/cases/countries/CountriesViewModel;", "countriesViewModel$delegate", "Lkotlin/Lazy;", "newCardViewModel", "Lcom/easytrip/user/cases/newCard/NewCardViewModel;", "getNewCardViewModel", "()Lcom/easytrip/user/cases/newCard/NewCardViewModel;", "newCardViewModel$delegate", "stripe", "Lcom/stripe/android/Stripe;", "beginLoadingBehavior", "", "beginLoadingBehaviorCountriesSpinner", "createPaymentMethod", "paymentIntentClientSecret", "", "endLoadingBehavior", "endLoadingBehaviorCountriesSpinner", "initSpinnerCountries", "countries", "", "Lcom/easytrip/user/core/models/countries/CountryObject;", "initView", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onResume", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AddNewCardFragment extends BaseFragment {
    private FragmentAddNewCardBinding _binding;

    /* renamed from: countriesViewModel$delegate, reason: from kotlin metadata */
    private final Lazy countriesViewModel;

    /* renamed from: newCardViewModel$delegate, reason: from kotlin metadata */
    private final Lazy newCardViewModel;
    private Stripe stripe;

    private final CountriesViewModel getCountriesViewModel() {
        return (CountriesViewModel) this.countriesViewModel.getValue();
    }

    private final NewCardViewModel getNewCardViewModel() {
        return (NewCardViewModel) this.newCardViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(requireContext());
        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
        ParametersBuilder parametersBuilder = new ParametersBuilder();
        parametersBuilder.param(FirebaseAnalytics.Param.SCREEN_NAME, "Agregar nueva tarjeta");
        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, parametersBuilder.getZza());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_add_new_card, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentAddNewCardBinding fragmentAddNewCardBinding = (FragmentAddNewCardBinding) inflate;
        this._binding = fragmentAddNewCardBinding;
        FragmentAddNewCardBinding fragmentAddNewCardBinding2 = null;
        if (fragmentAddNewCardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddNewCardBinding = null;
        }
        fragmentAddNewCardBinding.setLifecycleOwner(this);
        FragmentAddNewCardBinding fragmentAddNewCardBinding3 = this._binding;
        if (fragmentAddNewCardBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddNewCardBinding3 = null;
        }
        fragmentAddNewCardBinding3.setViewModel(getNewCardViewModel());
        FragmentAddNewCardBinding fragmentAddNewCardBinding4 = this._binding;
        if (fragmentAddNewCardBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAddNewCardBinding2 = fragmentAddNewCardBinding4;
        }
        return fragmentAddNewCardBinding2.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initView();
        getNewCardViewModel().getNewCardForm().observe(getViewLifecycleOwner(), new AddNewCardFragment$sam$androidx_lifecycle_Observer$0(new Function1<NewCardFormStateData, Unit>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.AddNewCardFragment$onViewCreated$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(NewCardFormStateData newCardFormStateData) {
                invoke2(newCardFormStateData);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(NewCardFormStateData newCardFormStateData) {
                FragmentAddNewCardBinding fragmentAddNewCardBinding;
                FragmentAddNewCardBinding fragmentAddNewCardBinding2;
                FragmentAddNewCardBinding fragmentAddNewCardBinding3;
                FragmentAddNewCardBinding fragmentAddNewCardBinding4;
                FragmentAddNewCardBinding fragmentAddNewCardBinding5;
                FragmentAddNewCardBinding fragmentAddNewCardBinding6;
                FragmentAddNewCardBinding fragmentAddNewCardBinding7;
                FragmentAddNewCardBinding fragmentAddNewCardBinding8;
                FragmentAddNewCardBinding fragmentAddNewCardBinding9;
                FragmentAddNewCardBinding fragmentAddNewCardBinding10;
                fragmentAddNewCardBinding = AddNewCardFragment.this._binding;
                FragmentAddNewCardBinding fragmentAddNewCardBinding11 = null;
                if (fragmentAddNewCardBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentAddNewCardBinding = null;
                }
                fragmentAddNewCardBinding.btnContinue.setEnabled(newCardFormStateData.isDataValid());
                if (newCardFormStateData.getNameError() != null) {
                    fragmentAddNewCardBinding10 = AddNewCardFragment.this._binding;
                    if (fragmentAddNewCardBinding10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentAddNewCardBinding11 = fragmentAddNewCardBinding10;
                    }
                    fragmentAddNewCardBinding11.nameInput.setError(AddNewCardFragment.this.getString(newCardFormStateData.getNameError().intValue()));
                    return;
                }
                if (newCardFormStateData.getNumberError() != null) {
                    fragmentAddNewCardBinding9 = AddNewCardFragment.this._binding;
                    if (fragmentAddNewCardBinding9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentAddNewCardBinding11 = fragmentAddNewCardBinding9;
                    }
                    fragmentAddNewCardBinding11.numberInput.setError(AddNewCardFragment.this.getString(newCardFormStateData.getNumberError().intValue()));
                    return;
                }
                if (newCardFormStateData.getExpMonthError() != null) {
                    fragmentAddNewCardBinding8 = AddNewCardFragment.this._binding;
                    if (fragmentAddNewCardBinding8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentAddNewCardBinding11 = fragmentAddNewCardBinding8;
                    }
                    fragmentAddNewCardBinding11.etMonthValue.setError(AddNewCardFragment.this.getString(newCardFormStateData.getExpMonthError().intValue()));
                    return;
                }
                if (newCardFormStateData.getExpYearError() != null) {
                    fragmentAddNewCardBinding7 = AddNewCardFragment.this._binding;
                    if (fragmentAddNewCardBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentAddNewCardBinding11 = fragmentAddNewCardBinding7;
                    }
                    fragmentAddNewCardBinding11.etYearValue.setError(AddNewCardFragment.this.getString(newCardFormStateData.getExpYearError().intValue()));
                    return;
                }
                if (newCardFormStateData.getCvcError() != null) {
                    fragmentAddNewCardBinding6 = AddNewCardFragment.this._binding;
                    if (fragmentAddNewCardBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentAddNewCardBinding11 = fragmentAddNewCardBinding6;
                    }
                    fragmentAddNewCardBinding11.cvcCodeInput.setError(AddNewCardFragment.this.getString(newCardFormStateData.getCvcError().intValue()));
                    return;
                }
                if (newCardFormStateData.getAddressError() != null) {
                    fragmentAddNewCardBinding5 = AddNewCardFragment.this._binding;
                    if (fragmentAddNewCardBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentAddNewCardBinding11 = fragmentAddNewCardBinding5;
                    }
                    fragmentAddNewCardBinding11.addressInput.setError(AddNewCardFragment.this.getString(newCardFormStateData.getAddressError().intValue()));
                    return;
                }
                if (newCardFormStateData.getCityError() != null) {
                    fragmentAddNewCardBinding4 = AddNewCardFragment.this._binding;
                    if (fragmentAddNewCardBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentAddNewCardBinding11 = fragmentAddNewCardBinding4;
                    }
                    fragmentAddNewCardBinding11.cityInput.setError(AddNewCardFragment.this.getString(newCardFormStateData.getCityError().intValue()));
                    return;
                }
                if (newCardFormStateData.getStateError() != null) {
                    fragmentAddNewCardBinding3 = AddNewCardFragment.this._binding;
                    if (fragmentAddNewCardBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentAddNewCardBinding11 = fragmentAddNewCardBinding3;
                    }
                    fragmentAddNewCardBinding11.stateInput.setError(AddNewCardFragment.this.getString(newCardFormStateData.getStateError().intValue()));
                    return;
                }
                if (newCardFormStateData.getZipCodeError() != null) {
                    fragmentAddNewCardBinding2 = AddNewCardFragment.this._binding;
                    if (fragmentAddNewCardBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentAddNewCardBinding11 = fragmentAddNewCardBinding2;
                    }
                    fragmentAddNewCardBinding11.zipCodeInput.setError(AddNewCardFragment.this.getString(newCardFormStateData.getZipCodeError().intValue()));
                }
            }
        }));
        getNewCardViewModel().getNewCardResource().observe(getViewLifecycleOwner(), new AddNewCardFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends NewCardResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.AddNewCardFragment$onViewCreated$2

            /* compiled from: AddNewCardFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends NewCardResponse>> event) {
                invoke2((Event<Resource<NewCardResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<NewCardResponse>> event) {
                NewCardResponse data;
                Resource<NewCardResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    AddNewCardFragment addNewCardFragment = AddNewCardFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        addNewCardFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        addNewCardFragment.endLoadingBehavior();
                        addNewCardFragment.showError(addNewCardFragment.getErrorMessageFromResource(contentIfNotHandled));
                        return;
                    }
                    if (i == 3 && (data = contentIfNotHandled.getData()) != null) {
                        NewCardData data2 = data.getData();
                        String clientSecret = data2 != null ? data2.getClientSecret() : null;
                        if (clientSecret != null && clientSecret.length() != 0) {
                            NewCardData data3 = data.getData();
                            String clientSecret2 = data3 != null ? data3.getClientSecret() : null;
                            Intrinsics.checkNotNull(clientSecret2);
                            addNewCardFragment.createPaymentMethod(clientSecret2);
                            return;
                        }
                        String string = addNewCardFragment.getString(R.string.error_request);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        addNewCardFragment.showError(string);
                    }
                }
            }
        }));
        FragmentAddNewCardBinding fragmentAddNewCardBinding = this._binding;
        FragmentAddNewCardBinding fragmentAddNewCardBinding2 = null;
        if (fragmentAddNewCardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddNewCardBinding = null;
        }
        fragmentAddNewCardBinding.etMonthValue.addTextChangedListener(new TextWatcher() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.AddNewCardFragment$onViewCreated$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                FragmentAddNewCardBinding fragmentAddNewCardBinding3;
                Intrinsics.checkNotNullParameter(s, "s");
                if (s.length() >= 2) {
                    fragmentAddNewCardBinding3 = AddNewCardFragment.this._binding;
                    if (fragmentAddNewCardBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                        fragmentAddNewCardBinding3 = null;
                    }
                    fragmentAddNewCardBinding3.etYearValue.requestFocus();
                }
            }
        });
        FragmentAddNewCardBinding fragmentAddNewCardBinding3 = this._binding;
        if (fragmentAddNewCardBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAddNewCardBinding2 = fragmentAddNewCardBinding3;
        }
        fragmentAddNewCardBinding2.etYearValue.setOnKeyListener(new View.OnKeyListener() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.AddNewCardFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                boolean onViewCreated$lambda$1;
                onViewCreated$lambda$1 = AddNewCardFragment.onViewCreated$lambda$1(AddNewCardFragment.this, view2, i, keyEvent);
                return onViewCreated$lambda$1;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onViewCreated$lambda$1(AddNewCardFragment this$0, View view, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (i != 67) {
            return false;
        }
        FragmentAddNewCardBinding fragmentAddNewCardBinding = this$0._binding;
        FragmentAddNewCardBinding fragmentAddNewCardBinding2 = null;
        if (fragmentAddNewCardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddNewCardBinding = null;
        }
        if (fragmentAddNewCardBinding.etYearValue.getText().toString().length() != 0) {
            return false;
        }
        FragmentAddNewCardBinding fragmentAddNewCardBinding3 = this$0._binding;
        if (fragmentAddNewCardBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAddNewCardBinding2 = fragmentAddNewCardBinding3;
        }
        fragmentAddNewCardBinding2.etMonthValue.requestFocus();
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getCountriesViewModel().getCountries();
        getCountriesViewModel().getCountriesResource().observe(getViewLifecycleOwner(), new AddNewCardFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends CountriesResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.AddNewCardFragment$onResume$1

            /* compiled from: AddNewCardFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends CountriesResponse>> event) {
                invoke2((Event<Resource<CountriesResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<CountriesResponse>> event) {
                List<CountryObject> data;
                Resource<CountriesResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    AddNewCardFragment addNewCardFragment = AddNewCardFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        addNewCardFragment.beginLoadingBehaviorCountriesSpinner();
                        return;
                    }
                    if (i == 2) {
                        addNewCardFragment.endLoadingBehaviorCountriesSpinner();
                        addNewCardFragment.showError(addNewCardFragment.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3) {
                            return;
                        }
                        addNewCardFragment.endLoadingBehaviorCountriesSpinner();
                        CountriesResponse data2 = contentIfNotHandled.getData();
                        if (data2 == null || (data = data2.getData()) == null) {
                            return;
                        }
                        addNewCardFragment.initSpinnerCountries(data);
                    }
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentAddNewCardBinding fragmentAddNewCardBinding = this._binding;
        FragmentAddNewCardBinding fragmentAddNewCardBinding2 = null;
        if (fragmentAddNewCardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddNewCardBinding = null;
        }
        fragmentAddNewCardBinding.loader.setVisibility(8);
        FragmentAddNewCardBinding fragmentAddNewCardBinding3 = this._binding;
        if (fragmentAddNewCardBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddNewCardBinding3 = null;
        }
        fragmentAddNewCardBinding3.btnContinue.setEnabled(true);
        FragmentAddNewCardBinding fragmentAddNewCardBinding4 = this._binding;
        if (fragmentAddNewCardBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAddNewCardBinding2 = fragmentAddNewCardBinding4;
        }
        fragmentAddNewCardBinding2.btnContinue.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentAddNewCardBinding fragmentAddNewCardBinding = this._binding;
        FragmentAddNewCardBinding fragmentAddNewCardBinding2 = null;
        if (fragmentAddNewCardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddNewCardBinding = null;
        }
        fragmentAddNewCardBinding.btnContinue.setEnabled(false);
        FragmentAddNewCardBinding fragmentAddNewCardBinding3 = this._binding;
        if (fragmentAddNewCardBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddNewCardBinding3 = null;
        }
        fragmentAddNewCardBinding3.btnContinue.setVisibility(4);
        FragmentAddNewCardBinding fragmentAddNewCardBinding4 = this._binding;
        if (fragmentAddNewCardBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAddNewCardBinding2 = fragmentAddNewCardBinding4;
        }
        fragmentAddNewCardBinding2.loader.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehaviorCountriesSpinner() {
        FragmentAddNewCardBinding fragmentAddNewCardBinding = this._binding;
        if (fragmentAddNewCardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddNewCardBinding = null;
        }
        fragmentAddNewCardBinding.countriesInputLayout.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehaviorCountriesSpinner() {
        FragmentAddNewCardBinding fragmentAddNewCardBinding = this._binding;
        if (fragmentAddNewCardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddNewCardBinding = null;
        }
        fragmentAddNewCardBinding.countriesInputLayout.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initSpinnerCountries(List<CountryObject> countries) {
        ArrayAdapter arrayAdapter = new ArrayAdapter(requireContext(), R.layout.support_simple_spinner_dropdown_item, countries);
        FragmentAddNewCardBinding fragmentAddNewCardBinding = this._binding;
        if (fragmentAddNewCardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddNewCardBinding = null;
        }
        fragmentAddNewCardBinding.countriesAutocompleteTextview.setAdapter(arrayAdapter);
        FragmentAddNewCardBinding fragmentAddNewCardBinding2 = this._binding;
        if (fragmentAddNewCardBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddNewCardBinding2 = null;
        }
        fragmentAddNewCardBinding2.countriesAutocompleteTextview.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.AddNewCardFragment$$ExternalSyntheticLambda3
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                AddNewCardFragment.initSpinnerCountries$lambda$2(AddNewCardFragment.this, adapterView, view, i, j);
            }
        });
        for (CountryObject countryObject : countries) {
            if (StringsKt.contains$default((CharSequence) countryObject.getName_es(), (CharSequence) "México", false, 2, (Object) null)) {
                FragmentAddNewCardBinding fragmentAddNewCardBinding3 = this._binding;
                if (fragmentAddNewCardBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentAddNewCardBinding3 = null;
                }
                fragmentAddNewCardBinding3.countriesAutocompleteTextview.setText((CharSequence) countryObject.getName_es(), false);
                getNewCardViewModel().setCountry(countryObject.getIso_2());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSpinnerCountries$lambda$2(AddNewCardFragment this$0, AdapterView adapterView, View view, int i, long j) {
        String str;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CountryObject countryObject = (CountryObject) (adapterView != null ? adapterView.getItemAtPosition(i) : null);
        NewCardViewModel newCardViewModel = this$0.getNewCardViewModel();
        if (countryObject == null || (str = countryObject.getIso_2()) == null) {
            str = "";
        }
        newCardViewModel.setCountry(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createPaymentMethod(String paymentIntentClientSecret) {
        PaymentMethodCreateParams.Companion companion = PaymentMethodCreateParams.INSTANCE;
        String name = getNewCardViewModel().getName();
        String number = getNewCardViewModel().getNumber();
        int parseInt = Integer.parseInt(getNewCardViewModel().getExpMonth());
        int parseInt2 = Integer.parseInt(getNewCardViewModel().getExpYear());
        String cvc = getNewCardViewModel().getCvc();
        String address = getNewCardViewModel().getAddress();
        String city = getNewCardViewModel().getCity();
        String state = getNewCardViewModel().getState();
        PaymentMethodCreateParams createCard = companion.createCard(new CardParams(number, parseInt, parseInt2, cvc, name, new Address(city, getNewCardViewModel().getCountry(), address, null, getNewCardViewModel().getZipCode(), state, 8, null), (String) null, (Map) null, 192, (DefaultConstructorMarker) null));
        FragmentActivity requireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
        FragmentActivity fragmentActivity = requireActivity;
        PaymentConfiguration.Companion companion2 = PaymentConfiguration.INSTANCE;
        FragmentActivity requireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(requireActivity2, "requireActivity(...)");
        this.stripe = new Stripe((Context) fragmentActivity, companion2.getInstance(requireActivity2).getPublishableKey(), (String) null, false, (Set) null, 28, (DefaultConstructorMarker) null);
        ConfirmSetupIntentParams create$default = ConfirmSetupIntentParams.Companion.create$default(ConfirmSetupIntentParams.INSTANCE, createCard, paymentIntentClientSecret, (MandateDataParams) null, (String) null, 12, (Object) null);
        Stripe stripe = this.stripe;
        if (stripe == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stripe");
            stripe = null;
        }
        Stripe.confirmSetupIntent$default(stripe, this, create$default, (String) null, 4, (Object) null);
    }

    private final void initView() {
        FragmentAddNewCardBinding fragmentAddNewCardBinding = this._binding;
        FragmentAddNewCardBinding fragmentAddNewCardBinding2 = null;
        if (fragmentAddNewCardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddNewCardBinding = null;
        }
        fragmentAddNewCardBinding.helpYearMonth.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.AddNewCardFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddNewCardFragment.initView$lambda$3(AddNewCardFragment.this, view);
            }
        });
        FragmentAddNewCardBinding fragmentAddNewCardBinding3 = this._binding;
        if (fragmentAddNewCardBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddNewCardBinding3 = null;
        }
        fragmentAddNewCardBinding3.helpCvc.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.AddNewCardFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddNewCardFragment.initView$lambda$4(AddNewCardFragment.this, view);
            }
        });
        FragmentAddNewCardBinding fragmentAddNewCardBinding4 = this._binding;
        if (fragmentAddNewCardBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAddNewCardBinding2 = fragmentAddNewCardBinding4;
        }
        fragmentAddNewCardBinding2.btnContinue.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.AddNewCardFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddNewCardFragment.initView$lambda$5(AddNewCardFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$3(AddNewCardFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showBottomSheetTooltipYearMonth();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$4(AddNewCardFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showBottomSheetTooltipCVV();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$5(AddNewCardFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentAddNewCardBinding fragmentAddNewCardBinding = this$0._binding;
        if (fragmentAddNewCardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddNewCardBinding = null;
        }
        if (!fragmentAddNewCardBinding.switchEasytrip.isChecked()) {
            String string = this$0.getString(R.string.accept_terms_easytrip);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this$0.showError(string);
            return;
        }
        this$0.getNewCardViewModel().createNewCard();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Stripe stripe = this.stripe;
        if (stripe == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stripe");
            stripe = null;
        }
        if (stripe.isSetupResult(requestCode, data)) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AddNewCardFragment$onActivityResult$1(this, requestCode, data, null), 3, null);
        }
    }

    public AddNewCardFragment() {
        final AddNewCardFragment addNewCardFragment = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.AddNewCardFragment$countriesViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = AddNewCardFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new CountriesViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.AddNewCardFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.AddNewCardFragment$special$$inlined$viewModels$default$2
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
        this.countriesViewModel = FragmentViewModelLazyKt.createViewModelLazy(addNewCardFragment, Reflection.getOrCreateKotlinClass(CountriesViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.AddNewCardFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.AddNewCardFragment$special$$inlined$viewModels$default$4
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
        Function0<ViewModelProvider.Factory> function04 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.AddNewCardFragment$newCardViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = AddNewCardFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new NewCardViewModelFactory(new TokenManager(requireContext));
            }
        };
        final Function0<Fragment> function05 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.AddNewCardFragment$special$$inlined$viewModels$default$6
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy2 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.AddNewCardFragment$special$$inlined$viewModels$default$7
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.newCardViewModel = FragmentViewModelLazyKt.createViewModelLazy(addNewCardFragment, Reflection.getOrCreateKotlinClass(NewCardViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.AddNewCardFragment$special$$inlined$viewModels$default$8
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.AddNewCardFragment$special$$inlined$viewModels$default$9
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
