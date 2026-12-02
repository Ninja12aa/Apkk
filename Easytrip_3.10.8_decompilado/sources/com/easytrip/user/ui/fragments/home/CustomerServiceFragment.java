package com.easytrip.user.ui.fragments.home;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.net.MailTo;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.easytrip.user.R;
import com.easytrip.user.cases.account.AccountViewModel;
import com.easytrip.user.cases.account.AccountViewModelFactory;
import com.easytrip.user.core.Constants;
import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.core.models.AccountData;
import com.easytrip.user.databinding.FragmentCustomerServiceBinding;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.analytics.ktx.ParametersBuilder;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: CustomerServiceFragment.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u000f\u001a\u00020\fH\u0002J\u0012\u0010\u0010\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J&\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u001a\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0010\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u000eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u001d"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/CustomerServiceFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentCustomerServiceBinding;", "accountViewModel", "Lcom/easytrip/user/cases/account/AccountViewModel;", "getAccountViewModel", "()Lcom/easytrip/user/cases/account/AccountViewModel;", "accountViewModel$delegate", "Lkotlin/Lazy;", "initEmail", "", "emialDirection", "", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "sentToEmail", "emailDirection", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CustomerServiceFragment extends BaseFragment {
    private FragmentCustomerServiceBinding _binding;

    /* renamed from: accountViewModel$delegate, reason: from kotlin metadata */
    private final Lazy accountViewModel;

    private final AccountViewModel getAccountViewModel() {
        return (AccountViewModel) this.accountViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(requireContext());
        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
        ParametersBuilder parametersBuilder = new ParametersBuilder();
        parametersBuilder.param(FirebaseAnalytics.Param.SCREEN_NAME, "Servicio al cliente");
        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, parametersBuilder.getZza());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_customer_service, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentCustomerServiceBinding fragmentCustomerServiceBinding = (FragmentCustomerServiceBinding) inflate;
        this._binding = fragmentCustomerServiceBinding;
        if (fragmentCustomerServiceBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentCustomerServiceBinding = null;
        }
        return fragmentCustomerServiceBinding.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initView();
        getAccountViewModel().getAccountData().observe(getViewLifecycleOwner(), new CustomerServiceFragment$sam$androidx_lifecycle_Observer$0(new Function1<AccountData, Unit>() { // from class: com.easytrip.user.ui.fragments.home.CustomerServiceFragment$onViewCreated$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AccountData accountData) {
                invoke2(accountData);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(AccountData accountData) {
                FragmentCustomerServiceBinding fragmentCustomerServiceBinding;
                FragmentCustomerServiceBinding fragmentCustomerServiceBinding2;
                FragmentCustomerServiceBinding fragmentCustomerServiceBinding3 = null;
                if (accountData.getIndividual()) {
                    CustomerServiceFragment.this.initEmail(Constants.CONTACT_EMAI_VALUEL_PARTICULAR);
                    fragmentCustomerServiceBinding2 = CustomerServiceFragment.this._binding;
                    if (fragmentCustomerServiceBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentCustomerServiceBinding3 = fragmentCustomerServiceBinding2;
                    }
                    fragmentCustomerServiceBinding3.txtValueEmail.setText(Constants.CONTACT_EMAI_VALUEL_PARTICULAR);
                    return;
                }
                CustomerServiceFragment.this.initEmail(Constants.CONTACT_EMAI_VALUEL_CORPORATE);
                fragmentCustomerServiceBinding = CustomerServiceFragment.this._binding;
                if (fragmentCustomerServiceBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                } else {
                    fragmentCustomerServiceBinding3 = fragmentCustomerServiceBinding;
                }
                fragmentCustomerServiceBinding3.txtValueEmail.setText(Constants.CONTACT_EMAI_VALUEL_CORPORATE);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initEmail(final String emialDirection) {
        FragmentCustomerServiceBinding fragmentCustomerServiceBinding = this._binding;
        if (fragmentCustomerServiceBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentCustomerServiceBinding = null;
        }
        fragmentCustomerServiceBinding.txtValueEmail.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.CustomerServiceFragment$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomerServiceFragment.initEmail$lambda$2(CustomerServiceFragment.this, emialDirection, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initEmail$lambda$2(CustomerServiceFragment this$0, String emialDirection, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(emialDirection, "$emialDirection");
        try {
            this$0.sentToEmail(emialDirection);
            FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(this$0.requireContext());
            Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
            ParametersBuilder parametersBuilder = new ParametersBuilder();
            parametersBuilder.param("support_email_was_pressed", "Se envío al mail de ayuda");
            firebaseAnalytics.logEvent("support_email_was_pressed", parametersBuilder.getZza());
        } catch (Exception unused) {
            String string = this$0.getString(R.string.error_request);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this$0.showError(string);
        }
    }

    private final void initView() {
        FragmentCustomerServiceBinding fragmentCustomerServiceBinding = this._binding;
        FragmentCustomerServiceBinding fragmentCustomerServiceBinding2 = null;
        if (fragmentCustomerServiceBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentCustomerServiceBinding = null;
        }
        fragmentCustomerServiceBinding.txtValueTel.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.CustomerServiceFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomerServiceFragment.initView$lambda$4(CustomerServiceFragment.this, view);
            }
        });
        FragmentCustomerServiceBinding fragmentCustomerServiceBinding3 = this._binding;
        if (fragmentCustomerServiceBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentCustomerServiceBinding3 = null;
        }
        fragmentCustomerServiceBinding3.txtValueTelTwo.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.CustomerServiceFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomerServiceFragment.initView$lambda$6(CustomerServiceFragment.this, view);
            }
        });
        FragmentCustomerServiceBinding fragmentCustomerServiceBinding4 = this._binding;
        if (fragmentCustomerServiceBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentCustomerServiceBinding4 = null;
        }
        fragmentCustomerServiceBinding4.txtValueTelThree.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.CustomerServiceFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomerServiceFragment.initView$lambda$8(CustomerServiceFragment.this, view);
            }
        });
        FragmentCustomerServiceBinding fragmentCustomerServiceBinding5 = this._binding;
        if (fragmentCustomerServiceBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentCustomerServiceBinding5 = null;
        }
        fragmentCustomerServiceBinding5.txtValueWhatsApp.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.CustomerServiceFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomerServiceFragment.initView$lambda$10(CustomerServiceFragment.this, view);
            }
        });
        FragmentCustomerServiceBinding fragmentCustomerServiceBinding6 = this._binding;
        if (fragmentCustomerServiceBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentCustomerServiceBinding6 = null;
        }
        fragmentCustomerServiceBinding6.txtValueHelp.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.CustomerServiceFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomerServiceFragment.initView$lambda$12(CustomerServiceFragment.this, view);
            }
        });
        FragmentCustomerServiceBinding fragmentCustomerServiceBinding7 = this._binding;
        if (fragmentCustomerServiceBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentCustomerServiceBinding7 = null;
        }
        fragmentCustomerServiceBinding7.txtValueInsta.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.CustomerServiceFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomerServiceFragment.initView$lambda$14(CustomerServiceFragment.this, view);
            }
        });
        FragmentCustomerServiceBinding fragmentCustomerServiceBinding8 = this._binding;
        if (fragmentCustomerServiceBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentCustomerServiceBinding8 = null;
        }
        fragmentCustomerServiceBinding8.txtValueFacebook.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.CustomerServiceFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomerServiceFragment.initView$lambda$16(CustomerServiceFragment.this, view);
            }
        });
        FragmentCustomerServiceBinding fragmentCustomerServiceBinding9 = this._binding;
        if (fragmentCustomerServiceBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentCustomerServiceBinding2 = fragmentCustomerServiceBinding9;
        }
        fragmentCustomerServiceBinding2.txtValueInformation.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.CustomerServiceFragment$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomerServiceFragment.initView$lambda$18(CustomerServiceFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$4(CustomerServiceFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            this$0.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(Constants.CONTACT_PHONE_VALUE)));
            FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(this$0.requireContext());
            Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
            ParametersBuilder parametersBuilder = new ParametersBuilder();
            parametersBuilder.param("support_phone_was_pressed", "Se marcó a teléfono de ayuda");
            firebaseAnalytics.logEvent("support_phone_was_pressed", parametersBuilder.getZza());
        } catch (Exception unused) {
            String string = this$0.getString(R.string.error_request);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this$0.showError(string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$6(CustomerServiceFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            this$0.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(Constants.CONTACT_PHONE_VALUE_TWO)));
            FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(this$0.requireContext());
            Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
            ParametersBuilder parametersBuilder = new ParametersBuilder();
            parametersBuilder.param("support_phone_was_pressed", "Se marcó a teléfono de ayuda");
            firebaseAnalytics.logEvent("support_phone_was_pressed", parametersBuilder.getZza());
        } catch (Exception unused) {
            String string = this$0.getString(R.string.error_request);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this$0.showError(string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$8(CustomerServiceFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            this$0.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(Constants.CONTACT_PHONE_VALUE_THREE)));
            FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(this$0.requireContext());
            Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
            ParametersBuilder parametersBuilder = new ParametersBuilder();
            parametersBuilder.param("support_phone_was_pressed", "Se marcó a teléfono de ayuda");
            firebaseAnalytics.logEvent("support_phone_was_pressed", parametersBuilder.getZza());
        } catch (Exception unused) {
            String string = this$0.getString(R.string.error_request);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this$0.showError(string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$10(CustomerServiceFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            this$0.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://api.whatsapp.com/send?phone=+52 5568268329")));
            FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(this$0.requireContext());
            Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
            ParametersBuilder parametersBuilder = new ParametersBuilder();
            parametersBuilder.param("support_whatsapp_was_pressed", "Se envío al whatsapp de ayuda");
            firebaseAnalytics.logEvent("support_whatsapp_was_pressed", parametersBuilder.getZza());
        } catch (Exception unused) {
            String string = this$0.getString(R.string.error_request);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this$0.showError(string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$12(CustomerServiceFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            this$0.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(Constants.FREQUENTS_QUESTIONS_URL)));
            FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(this$0.requireContext());
            Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
            ParametersBuilder parametersBuilder = new ParametersBuilder();
            parametersBuilder.param("support_faq_was_pressed", "Se envío a la sección FAQ en web");
            firebaseAnalytics.logEvent("support_faq_was_pressed", parametersBuilder.getZza());
        } catch (Exception unused) {
            String string = this$0.getString(R.string.error_request);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this$0.showError(string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$14(CustomerServiceFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            this$0.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(Constants.INSTAGRAM_URL)));
            FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(this$0.requireContext());
            Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
            ParametersBuilder parametersBuilder = new ParametersBuilder();
            parametersBuilder.param("support_instagram_was_pressed", "Se envío a Página de Instagram");
            firebaseAnalytics.logEvent("support_instagram_was_pressed", parametersBuilder.getZza());
        } catch (Exception unused) {
            String string = this$0.getString(R.string.error_request);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this$0.showError(string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$16(CustomerServiceFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            this$0.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(Constants.FACEBOOK_URL)));
            FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(this$0.requireContext());
            Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
            ParametersBuilder parametersBuilder = new ParametersBuilder();
            parametersBuilder.param("support_facebook_was_pressed", "Se envío a Página de Facebook");
            firebaseAnalytics.logEvent("support_facebook_was_pressed", parametersBuilder.getZza());
        } catch (Exception unused) {
            String string = this$0.getString(R.string.error_request);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this$0.showError(string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$18(CustomerServiceFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            this$0.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(Constants.MORE_INFORMATION_URL)));
            FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(this$0.requireContext());
            Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
            ParametersBuilder parametersBuilder = new ParametersBuilder();
            parametersBuilder.param("support_more_information_was_pressed", "Se envío a Página de Más información");
            firebaseAnalytics.logEvent("support_more_information_was_pressed", parametersBuilder.getZza());
        } catch (Exception unused) {
            String string = this$0.getString(R.string.error_request);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this$0.showError(string);
        }
    }

    private final void sentToEmail(String emailDirection) {
        startActivity(new Intent("android.intent.action.SENDTO", Uri.parse(MailTo.MAILTO_SCHEME + emailDirection)));
    }

    public CustomerServiceFragment() {
        final CustomerServiceFragment customerServiceFragment = this;
        final Function0 function0 = null;
        this.accountViewModel = FragmentViewModelLazyKt.createViewModelLazy(customerServiceFragment, Reflection.getOrCreateKotlinClass(AccountViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.CustomerServiceFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return Fragment.this.requireActivity().getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.CustomerServiceFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function02 = Function0.this;
                return (function02 == null || (creationExtras = (CreationExtras) function02.invoke()) == null) ? customerServiceFragment.requireActivity().getDefaultViewModelCreationExtras() : creationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.CustomerServiceFragment$accountViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = CustomerServiceFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new AccountViewModelFactory(new TokenManager(requireContext));
            }
        });
    }
}
