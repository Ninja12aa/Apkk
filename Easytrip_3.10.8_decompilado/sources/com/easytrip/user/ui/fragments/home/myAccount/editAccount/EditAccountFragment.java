package com.easytrip.user.ui.fragments.home.myAccount.editAccount;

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
import androidx.navigation.fragment.NavHostFragment;
import com.easytrip.user.R;
import com.easytrip.user.cases.personalAccountUpdate.PersonalAccountUpdateFormState;
import com.easytrip.user.cases.personalAccountUpdate.PersonalAccountUpdateViewModel;
import com.easytrip.user.cases.personalAccountUpdate.PersonalAccountUpdateViewModelFactory;
import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.core.models.AccountData;
import com.easytrip.user.core.models.PersonalAccountUpdateResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentEditAccountBinding;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.easytrip.user.ui.fragments.home.myAccount.editAccount.DatePickerFragment;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.material.button.MaterialButton;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.analytics.ktx.ParametersBuilder;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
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

/* compiled from: EditAccountFragment.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0011\u001a\u00020\u000fH\u0002J\b\u0010\u0012\u001a\u00020\u000fH\u0002J\u0012\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J&\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0018\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020\u000fH\u0016J\u001a\u0010\"\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u00172\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0010\u0010$\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u001eH\u0002J\u0010\u0010&\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u001eH\u0002J\"\u0010(\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006+"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myAccount/editAccount/EditAccountFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "Lcom/easytrip/user/ui/fragments/home/myAccount/editAccount/DatePickerFragment$OnDatePickerListener;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentEditAccountBinding;", "accountData", "Lcom/easytrip/user/core/models/AccountData;", "personalAccountUpdateViewModel", "Lcom/easytrip/user/cases/personalAccountUpdate/PersonalAccountUpdateViewModel;", "getPersonalAccountUpdateViewModel", "()Lcom/easytrip/user/cases/personalAccountUpdate/PersonalAccountUpdateViewModel;", "personalAccountUpdateViewModel$delegate", "Lkotlin/Lazy;", "beginLoadingBehavior", "", "endLoadingBehavior", "initSpinner", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDateSelected", "requestKey", "", "date", "Ljava/util/Date;", "onResume", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "setGenreAccount", "genre", "setGenreInSpinner", "typeInSpinner", "showDatePickerDialog", "dialogTag", "title", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class EditAccountFragment extends BaseFragment implements DatePickerFragment.OnDatePickerListener {
    private FragmentEditAccountBinding _binding;
    private AccountData accountData;

    /* renamed from: personalAccountUpdateViewModel$delegate, reason: from kotlin metadata */
    private final Lazy personalAccountUpdateViewModel;

    private final PersonalAccountUpdateViewModel getPersonalAccountUpdateViewModel() {
        return (PersonalAccountUpdateViewModel) this.personalAccountUpdateViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.accountData = (AccountData) requireArguments().get("accountData");
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(requireContext());
        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
        ParametersBuilder parametersBuilder = new ParametersBuilder();
        parametersBuilder.param(FirebaseAnalytics.Param.SCREEN_NAME, "Actualizar cuenta");
        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, parametersBuilder.getZza());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_edit_account, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this._binding = (FragmentEditAccountBinding) inflate;
        AccountData accountData = this.accountData;
        if (accountData != null) {
            PersonalAccountUpdateViewModel personalAccountUpdateViewModel = getPersonalAccountUpdateViewModel();
            String forename = accountData.getForename();
            if (forename == null) {
                forename = "";
            }
            personalAccountUpdateViewModel.setFirstName(forename);
            PersonalAccountUpdateViewModel personalAccountUpdateViewModel2 = getPersonalAccountUpdateViewModel();
            String surname = accountData.getSurname();
            personalAccountUpdateViewModel2.setLastName(surname != null ? surname : "");
            getPersonalAccountUpdateViewModel().setPhone(accountData.getPhone());
            PersonalAccountUpdateViewModel personalAccountUpdateViewModel3 = getPersonalAccountUpdateViewModel();
            String birthDate = accountData.getBirthDate();
            if (birthDate == null) {
                birthDate = "20000823";
            }
            personalAccountUpdateViewModel3.setBirthday(birthDate);
        }
        FragmentEditAccountBinding fragmentEditAccountBinding = this._binding;
        FragmentEditAccountBinding fragmentEditAccountBinding2 = null;
        if (fragmentEditAccountBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAccountBinding = null;
        }
        fragmentEditAccountBinding.setLifecycleOwner(this);
        FragmentEditAccountBinding fragmentEditAccountBinding3 = this._binding;
        if (fragmentEditAccountBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAccountBinding3 = null;
        }
        fragmentEditAccountBinding3.setViewModel(getPersonalAccountUpdateViewModel());
        FragmentEditAccountBinding fragmentEditAccountBinding4 = this._binding;
        if (fragmentEditAccountBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentEditAccountBinding2 = fragmentEditAccountBinding4;
        }
        return fragmentEditAccountBinding2.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initView();
        getPersonalAccountUpdateViewModel().getRegisterForm().observe(getViewLifecycleOwner(), new EditAccountFragment$sam$androidx_lifecycle_Observer$0(new Function1<PersonalAccountUpdateFormState, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.editAccount.EditAccountFragment$onViewCreated$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PersonalAccountUpdateFormState personalAccountUpdateFormState) {
                invoke2(personalAccountUpdateFormState);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(PersonalAccountUpdateFormState personalAccountUpdateFormState) {
                FragmentEditAccountBinding fragmentEditAccountBinding;
                FragmentEditAccountBinding fragmentEditAccountBinding2;
                FragmentEditAccountBinding fragmentEditAccountBinding3;
                FragmentEditAccountBinding fragmentEditAccountBinding4;
                fragmentEditAccountBinding = EditAccountFragment.this._binding;
                FragmentEditAccountBinding fragmentEditAccountBinding5 = null;
                if (fragmentEditAccountBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentEditAccountBinding = null;
                }
                fragmentEditAccountBinding.btnContinue.setEnabled(personalAccountUpdateFormState.isDataValid());
                if (personalAccountUpdateFormState.getFirstNameError() != null) {
                    fragmentEditAccountBinding4 = EditAccountFragment.this._binding;
                    if (fragmentEditAccountBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentEditAccountBinding5 = fragmentEditAccountBinding4;
                    }
                    fragmentEditAccountBinding5.firstNameInput.setError(EditAccountFragment.this.getString(personalAccountUpdateFormState.getFirstNameError().intValue()));
                    return;
                }
                if (personalAccountUpdateFormState.getLastNameError() != null) {
                    fragmentEditAccountBinding3 = EditAccountFragment.this._binding;
                    if (fragmentEditAccountBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentEditAccountBinding5 = fragmentEditAccountBinding3;
                    }
                    fragmentEditAccountBinding5.lastNameInput.setError(EditAccountFragment.this.getString(personalAccountUpdateFormState.getLastNameError().intValue()));
                    return;
                }
                if (personalAccountUpdateFormState.getPhoneError() != null) {
                    fragmentEditAccountBinding2 = EditAccountFragment.this._binding;
                    if (fragmentEditAccountBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentEditAccountBinding5 = fragmentEditAccountBinding2;
                    }
                    fragmentEditAccountBinding5.phoneInput.setError(EditAccountFragment.this.getString(personalAccountUpdateFormState.getPhoneError().intValue()));
                    return;
                }
                personalAccountUpdateFormState.getBirthdayError();
            }
        }));
        getPersonalAccountUpdateViewModel().getPersonalAccountResource().observe(getViewLifecycleOwner(), new EditAccountFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends PersonalAccountUpdateResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.editAccount.EditAccountFragment$onViewCreated$2

            /* compiled from: EditAccountFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends PersonalAccountUpdateResponse>> event) {
                invoke2((Event<Resource<PersonalAccountUpdateResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<PersonalAccountUpdateResponse>> event) {
                Resource<PersonalAccountUpdateResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    EditAccountFragment editAccountFragment = EditAccountFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        editAccountFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        editAccountFragment.endLoadingBehavior();
                        editAccountFragment.showError(editAccountFragment.getErrorMessageFromResource(contentIfNotHandled));
                        return;
                    }
                    if (i != 3) {
                        return;
                    }
                    editAccountFragment.endLoadingBehavior();
                    if (contentIfNotHandled.getData() != null) {
                        String string = editAccountFragment.getString(R.string.print_info_update);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        editAccountFragment.showSuccess(string);
                        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(editAccountFragment.requireContext());
                        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
                        ParametersBuilder parametersBuilder = new ParametersBuilder();
                        parametersBuilder.param("account_was_edited", "Se actualizó Perfil");
                        firebaseAnalytics.logEvent("account_was_edited", parametersBuilder.getZza());
                        FragmentKt.findNavController(editAccountFragment).popBackStack();
                    }
                }
            }
        }));
    }

    private final void initView() {
        String str;
        String str2;
        String birthDate;
        FragmentEditAccountBinding fragmentEditAccountBinding = this._binding;
        FragmentEditAccountBinding fragmentEditAccountBinding2 = null;
        if (fragmentEditAccountBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAccountBinding = null;
        }
        MaterialButton materialButton = fragmentEditAccountBinding.btnDatePicker;
        AccountData accountData = this.accountData;
        if (accountData != null && (birthDate = accountData.getBirthDate()) != null && birthDate.length() == 8) {
            AccountData accountData2 = this.accountData;
            String birthDate2 = accountData2 != null ? accountData2.getBirthDate() : null;
            Intrinsics.checkNotNull(birthDate2);
            String substring = birthDate2.substring(6, 8);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            AccountData accountData3 = this.accountData;
            String birthDate3 = accountData3 != null ? accountData3.getBirthDate() : null;
            Intrinsics.checkNotNull(birthDate3);
            String substring2 = birthDate3.substring(4, 6);
            Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
            AccountData accountData4 = this.accountData;
            String birthDate4 = accountData4 != null ? accountData4.getBirthDate() : null;
            Intrinsics.checkNotNull(birthDate4);
            String substring3 = birthDate4.substring(0, 4);
            Intrinsics.checkNotNullExpressionValue(substring3, "substring(...)");
            str2 = substring + "/" + substring2 + "/" + substring3;
        } else {
            AccountData accountData5 = this.accountData;
            if (accountData5 == null || (str = accountData5.getBirthDate()) == null) {
                str = "10/05/2000";
            }
            str2 = str;
        }
        materialButton.setText(str2);
        FragmentEditAccountBinding fragmentEditAccountBinding3 = this._binding;
        if (fragmentEditAccountBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAccountBinding3 = null;
        }
        fragmentEditAccountBinding3.btnDatePicker.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.editAccount.EditAccountFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditAccountFragment.initView$lambda$3(EditAccountFragment.this, view);
            }
        });
        FragmentEditAccountBinding fragmentEditAccountBinding4 = this._binding;
        if (fragmentEditAccountBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAccountBinding4 = null;
        }
        fragmentEditAccountBinding4.btnContinue.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.editAccount.EditAccountFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditAccountFragment.initView$lambda$4(EditAccountFragment.this, view);
            }
        });
        FragmentEditAccountBinding fragmentEditAccountBinding5 = this._binding;
        if (fragmentEditAccountBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAccountBinding5 = null;
        }
        fragmentEditAccountBinding5.btnCancelAccount.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.editAccount.EditAccountFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditAccountFragment.initView$lambda$5(EditAccountFragment.this, view);
            }
        });
        FragmentEditAccountBinding fragmentEditAccountBinding6 = this._binding;
        if (fragmentEditAccountBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentEditAccountBinding2 = fragmentEditAccountBinding6;
        }
        fragmentEditAccountBinding2.btnBack.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.editAccount.EditAccountFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditAccountFragment.initView$lambda$6(EditAccountFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$3(EditAccountFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showDatePickerDialog("date_birth", "Fecha de nacimiento", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$4(EditAccountFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getPersonalAccountUpdateViewModel().updatePersonalAccount();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$5(EditAccountFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(EditAccountFragmentDirections.INSTANCE.actionEditAccountFragmentToDeleteAccountFragment());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$6(EditAccountFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentKt.findNavController(this$0).popBackStack();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentEditAccountBinding fragmentEditAccountBinding = this._binding;
        FragmentEditAccountBinding fragmentEditAccountBinding2 = null;
        if (fragmentEditAccountBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAccountBinding = null;
        }
        fragmentEditAccountBinding.loader.setVisibility(8);
        FragmentEditAccountBinding fragmentEditAccountBinding3 = this._binding;
        if (fragmentEditAccountBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAccountBinding3 = null;
        }
        fragmentEditAccountBinding3.btnContinue.setEnabled(true);
        FragmentEditAccountBinding fragmentEditAccountBinding4 = this._binding;
        if (fragmentEditAccountBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAccountBinding4 = null;
        }
        fragmentEditAccountBinding4.btnContinue.setVisibility(0);
        FragmentEditAccountBinding fragmentEditAccountBinding5 = this._binding;
        if (fragmentEditAccountBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAccountBinding5 = null;
        }
        fragmentEditAccountBinding5.btnCancelAccount.setEnabled(true);
        FragmentEditAccountBinding fragmentEditAccountBinding6 = this._binding;
        if (fragmentEditAccountBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAccountBinding6 = null;
        }
        fragmentEditAccountBinding6.btnCancelAccount.setVisibility(0);
        FragmentEditAccountBinding fragmentEditAccountBinding7 = this._binding;
        if (fragmentEditAccountBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAccountBinding7 = null;
        }
        fragmentEditAccountBinding7.btnBack.setEnabled(true);
        FragmentEditAccountBinding fragmentEditAccountBinding8 = this._binding;
        if (fragmentEditAccountBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentEditAccountBinding2 = fragmentEditAccountBinding8;
        }
        fragmentEditAccountBinding2.btnBack.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentEditAccountBinding fragmentEditAccountBinding = this._binding;
        FragmentEditAccountBinding fragmentEditAccountBinding2 = null;
        if (fragmentEditAccountBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAccountBinding = null;
        }
        fragmentEditAccountBinding.btnContinue.setEnabled(false);
        FragmentEditAccountBinding fragmentEditAccountBinding3 = this._binding;
        if (fragmentEditAccountBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAccountBinding3 = null;
        }
        fragmentEditAccountBinding3.btnContinue.setVisibility(4);
        FragmentEditAccountBinding fragmentEditAccountBinding4 = this._binding;
        if (fragmentEditAccountBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAccountBinding4 = null;
        }
        fragmentEditAccountBinding4.btnCancelAccount.setEnabled(false);
        FragmentEditAccountBinding fragmentEditAccountBinding5 = this._binding;
        if (fragmentEditAccountBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAccountBinding5 = null;
        }
        fragmentEditAccountBinding5.btnCancelAccount.setVisibility(4);
        FragmentEditAccountBinding fragmentEditAccountBinding6 = this._binding;
        if (fragmentEditAccountBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAccountBinding6 = null;
        }
        fragmentEditAccountBinding6.btnBack.setEnabled(false);
        FragmentEditAccountBinding fragmentEditAccountBinding7 = this._binding;
        if (fragmentEditAccountBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAccountBinding7 = null;
        }
        fragmentEditAccountBinding7.btnBack.setVisibility(4);
        FragmentEditAccountBinding fragmentEditAccountBinding8 = this._binding;
        if (fragmentEditAccountBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentEditAccountBinding2 = fragmentEditAccountBinding8;
        }
        fragmentEditAccountBinding2.loader.setVisibility(0);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        initSpinner();
    }

    private final void initSpinner() {
        String str;
        String[] stringArray = getResources().getStringArray(R.array.options_genre);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        ArrayAdapter arrayAdapter = new ArrayAdapter(requireContext(), R.layout.support_simple_spinner_dropdown_item, stringArray);
        FragmentEditAccountBinding fragmentEditAccountBinding = this._binding;
        FragmentEditAccountBinding fragmentEditAccountBinding2 = null;
        if (fragmentEditAccountBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAccountBinding = null;
        }
        fragmentEditAccountBinding.genderAutocompleteTextview.setAdapter(arrayAdapter);
        PersonalAccountUpdateViewModel personalAccountUpdateViewModel = getPersonalAccountUpdateViewModel();
        AccountData accountData = this.accountData;
        personalAccountUpdateViewModel.setGender(accountData != null ? accountData.getGender() : null);
        AccountData accountData2 = this.accountData;
        if (accountData2 == null || (str = accountData2.getGender()) == null) {
            str = "";
        }
        setGenreInSpinner(str);
        FragmentEditAccountBinding fragmentEditAccountBinding3 = this._binding;
        if (fragmentEditAccountBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentEditAccountBinding2 = fragmentEditAccountBinding3;
        }
        fragmentEditAccountBinding2.genderAutocompleteTextview.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.editAccount.EditAccountFragment$$ExternalSyntheticLambda0
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                EditAccountFragment.initSpinner$lambda$7(EditAccountFragment.this, adapterView, view, i, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSpinner$lambda$7(EditAccountFragment this$0, AdapterView adapterView, View view, int i, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.setGenreAccount(String.valueOf(adapterView != null ? adapterView.getItemAtPosition(i) : null));
    }

    private final void setGenreAccount(String genre) {
        int hashCode = genre.hashCode();
        if (hashCode != -2127812561) {
            if (hashCode != 2468610) {
                if (hashCode == 74701775 && genre.equals("Mujer")) {
                    getPersonalAccountUpdateViewModel().setGender("M");
                    return;
                }
            } else if (genre.equals("Otro")) {
                getPersonalAccountUpdateViewModel().setGender("O");
                return;
            }
        } else if (genre.equals("Hombre")) {
            getPersonalAccountUpdateViewModel().setGender("H");
            return;
        }
        getPersonalAccountUpdateViewModel().setGender(null);
    }

    private final void setGenreInSpinner(String typeInSpinner) {
        int hashCode = typeInSpinner.hashCode();
        FragmentEditAccountBinding fragmentEditAccountBinding = null;
        if (hashCode != 72) {
            if (hashCode != 77) {
                if (hashCode == 79 && typeInSpinner.equals("O")) {
                    FragmentEditAccountBinding fragmentEditAccountBinding2 = this._binding;
                    if (fragmentEditAccountBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentEditAccountBinding = fragmentEditAccountBinding2;
                    }
                    fragmentEditAccountBinding.genderAutocompleteTextview.setText((CharSequence) getString(R.string.spinner_otro), false);
                    return;
                }
            } else if (typeInSpinner.equals("M")) {
                FragmentEditAccountBinding fragmentEditAccountBinding3 = this._binding;
                if (fragmentEditAccountBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                } else {
                    fragmentEditAccountBinding = fragmentEditAccountBinding3;
                }
                fragmentEditAccountBinding.genderAutocompleteTextview.setText((CharSequence) getString(R.string.spinner_mujer), false);
                return;
            }
        } else if (typeInSpinner.equals("H")) {
            FragmentEditAccountBinding fragmentEditAccountBinding4 = this._binding;
            if (fragmentEditAccountBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentEditAccountBinding = fragmentEditAccountBinding4;
            }
            fragmentEditAccountBinding.genderAutocompleteTextview.setText((CharSequence) getString(R.string.spinner_hombre), false);
            return;
        }
        FragmentEditAccountBinding fragmentEditAccountBinding5 = this._binding;
        if (fragmentEditAccountBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentEditAccountBinding = fragmentEditAccountBinding5;
        }
        fragmentEditAccountBinding.genderAutocompleteTextview.setText((CharSequence) "", false);
    }

    private final void showDatePickerDialog(String dialogTag, String title, Date date) {
        List<Fragment> fragments = requireActivity().getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        Object first = CollectionsKt.first((List<? extends Object>) fragments);
        NavHostFragment navHostFragment = first instanceof NavHostFragment ? (NavHostFragment) first : null;
        if (navHostFragment == null || navHostFragment.getChildFragmentManager().findFragmentByTag(dialogTag) != null) {
            return;
        }
        DatePickerFragment newInstance = DatePickerFragment.INSTANCE.newInstance(dialogTag, title, date);
        newInstance.setOnDatePickerListener(this);
        newInstance.show(navHostFragment.getChildFragmentManager(), dialogTag);
    }

    @Override // com.easytrip.user.ui.fragments.home.myAccount.editAccount.DatePickerFragment.OnDatePickerListener
    public void onDateSelected(String requestKey, Date date) {
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        Intrinsics.checkNotNullParameter(date, "date");
        String format = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Long.valueOf(date.getTime()));
        FragmentEditAccountBinding fragmentEditAccountBinding = this._binding;
        if (fragmentEditAccountBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAccountBinding = null;
        }
        fragmentEditAccountBinding.btnDatePicker.setText(format.toString());
        getPersonalAccountUpdateViewModel().setBirthday(new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(Long.valueOf(date.getTime())).toString());
    }

    public EditAccountFragment() {
        final EditAccountFragment editAccountFragment = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.editAccount.EditAccountFragment$personalAccountUpdateViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = EditAccountFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new PersonalAccountUpdateViewModelFactory(new TokenManager(requireContext));
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.editAccount.EditAccountFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.editAccount.EditAccountFragment$special$$inlined$viewModels$default$2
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
        this.personalAccountUpdateViewModel = FragmentViewModelLazyKt.createViewModelLazy(editAccountFragment, Reflection.getOrCreateKotlinClass(PersonalAccountUpdateViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.editAccount.EditAccountFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.editAccount.EditAccountFragment$special$$inlined$viewModels$default$4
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
