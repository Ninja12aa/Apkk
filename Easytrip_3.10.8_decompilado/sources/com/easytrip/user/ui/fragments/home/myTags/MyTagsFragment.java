package com.easytrip.user.ui.fragments.home.myTags;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.easytrip.user.R;
import com.easytrip.user.cases.account.AccountViewModel;
import com.easytrip.user.cases.account.AccountViewModelFactory;
import com.easytrip.user.cases.activateTag.ActivateTagViewModel;
import com.easytrip.user.cases.activateTag.ActivateTagViewModelFactory;
import com.easytrip.user.cases.balance.BalanceViewModel;
import com.easytrip.user.cases.balance.BalanceViewModelFactory;
import com.easytrip.user.cases.desactiveTag.DesactiveTagViewModel;
import com.easytrip.user.cases.desactiveTag.DesactiveTagViewModelFactory;
import com.easytrip.user.cases.instalattionmanuals.InstalattionManualsViewModel;
import com.easytrip.user.cases.instalattionmanuals.InstalattionManualsViewModelFactory;
import com.easytrip.user.cases.tags.TagsViewModel;
import com.easytrip.user.cases.tags.TagsViewModelFactory;
import com.easytrip.user.core.Constants;
import com.easytrip.user.core.ExtensionFunctionsKt;
import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.core.models.AccountData;
import com.easytrip.user.core.models.AccountResponse;
import com.easytrip.user.core.models.ActiveTagResponse;
import com.easytrip.user.core.models.DesactiveTagResponse;
import com.easytrip.user.core.models.balance.BalanceData;
import com.easytrip.user.core.models.balance.BalanceDataFormatted;
import com.easytrip.user.core.models.balance.BalanceResponse;
import com.easytrip.user.core.models.instalattionmanuals.InstalattionManualsResponse;
import com.easytrip.user.core.models.tags.AccountTagList;
import com.easytrip.user.core.models.tags.AccountTagObject;
import com.easytrip.user.core.models.tags.TagData;
import com.easytrip.user.core.models.tags.TagsResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentMyTagsBinding;
import com.easytrip.user.ui.adapter.TagsListAdapter;
import com.easytrip.user.ui.customViews.customSheet.CustomSheetTagMenu;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.easytrip.user.ui.fragments.home.myTags.activeNewTag.ActiveNewTagFragmentDirections;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.analytics.ktx.ParametersBuilder;
import java.util.Collection;
import java.util.List;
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

/* compiled from: MyTagsFragment.kt */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010*\u001a\u00020+H\u0002J\b\u0010,\u001a\u00020+H\u0002J\b\u0010-\u001a\u00020+H\u0002J\b\u0010.\u001a\u00020+H\u0002J\u0018\u0010/\u001a\u00020+2\u0006\u00100\u001a\u00020\"2\u0006\u00101\u001a\u000202H\u0002J\u0018\u00103\u001a\u00020+2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\"H\u0002J\u0012\u00107\u001a\u00020+2\b\u00108\u001a\u0004\u0018\u000109H\u0016J$\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=2\b\u0010>\u001a\u0004\u0018\u00010?2\b\u00108\u001a\u0004\u0018\u000109H\u0016J\u001a\u0010@\u001a\u00020+2\u0006\u0010A\u001a\u00020;2\b\u00108\u001a\u0004\u0018\u000109H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\n\u001a\u0004\b\u0017\u0010\u0018R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\n\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010%\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\n\u001a\u0004\b'\u0010(¨\u0006B"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myTags/MyTagsFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentMyTagsBinding;", "accountViewModel", "Lcom/easytrip/user/cases/account/AccountViewModel;", "getAccountViewModel", "()Lcom/easytrip/user/cases/account/AccountViewModel;", "accountViewModel$delegate", "Lkotlin/Lazy;", "activeTagViewModel", "Lcom/easytrip/user/cases/activateTag/ActivateTagViewModel;", "getActiveTagViewModel", "()Lcom/easytrip/user/cases/activateTag/ActivateTagViewModel;", "activeTagViewModel$delegate", "balanceViewModel", "Lcom/easytrip/user/cases/balance/BalanceViewModel;", "getBalanceViewModel", "()Lcom/easytrip/user/cases/balance/BalanceViewModel;", "balanceViewModel$delegate", "desactiveTagViewModel", "Lcom/easytrip/user/cases/desactiveTag/DesactiveTagViewModel;", "getDesactiveTagViewModel", "()Lcom/easytrip/user/cases/desactiveTag/DesactiveTagViewModel;", "desactiveTagViewModel$delegate", "instalattionManualsResponse", "Lcom/easytrip/user/core/models/instalattionmanuals/InstalattionManualsResponse;", "instalattionManualsViewModel", "Lcom/easytrip/user/cases/instalattionmanuals/InstalattionManualsViewModel;", "getInstalattionManualsViewModel", "()Lcom/easytrip/user/cases/instalattionmanuals/InstalattionManualsViewModel;", "instalattionManualsViewModel$delegate", "isAccountIndividual", "", "tagsListAdapter", "Lcom/easytrip/user/ui/adapter/TagsListAdapter;", "tagsViewModel", "Lcom/easytrip/user/cases/tags/TagsViewModel;", "getTagsViewModel", "()Lcom/easytrip/user/cases/tags/TagsViewModel;", "tagsViewModel$delegate", "beginLoadingBehavior", "", "beginLoadingBehaviorPagination", "endLoadingBehavior", "endLoadingBehaviorPagination", "initMenuTag", "tagActived", "accountTagList", "Lcom/easytrip/user/core/models/tags/AccountTagList;", "initView", "tagData", "Lcom/easytrip/user/core/models/tags/TagData;", "isIndividualAccount", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class MyTagsFragment extends BaseFragment {
    private FragmentMyTagsBinding _binding;

    /* renamed from: accountViewModel$delegate, reason: from kotlin metadata */
    private final Lazy accountViewModel;

    /* renamed from: activeTagViewModel$delegate, reason: from kotlin metadata */
    private final Lazy activeTagViewModel;

    /* renamed from: balanceViewModel$delegate, reason: from kotlin metadata */
    private final Lazy balanceViewModel;

    /* renamed from: desactiveTagViewModel$delegate, reason: from kotlin metadata */
    private final Lazy desactiveTagViewModel;
    private InstalattionManualsResponse instalattionManualsResponse;

    /* renamed from: instalattionManualsViewModel$delegate, reason: from kotlin metadata */
    private final Lazy instalattionManualsViewModel;
    private boolean isAccountIndividual;
    private TagsListAdapter tagsListAdapter;

    /* renamed from: tagsViewModel$delegate, reason: from kotlin metadata */
    private final Lazy tagsViewModel;

    private final BalanceViewModel getBalanceViewModel() {
        return (BalanceViewModel) this.balanceViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TagsViewModel getTagsViewModel() {
        return (TagsViewModel) this.tagsViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AccountViewModel getAccountViewModel() {
        return (AccountViewModel) this.accountViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DesactiveTagViewModel getDesactiveTagViewModel() {
        return (DesactiveTagViewModel) this.desactiveTagViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ActivateTagViewModel getActiveTagViewModel() {
        return (ActivateTagViewModel) this.activeTagViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InstalattionManualsViewModel getInstalattionManualsViewModel() {
        return (InstalattionManualsViewModel) this.instalattionManualsViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(requireContext());
        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
        ParametersBuilder parametersBuilder = new ParametersBuilder();
        parametersBuilder.param(FirebaseAnalytics.Param.SCREEN_NAME, "Tags");
        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, parametersBuilder.getZza());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_my_tags, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentMyTagsBinding fragmentMyTagsBinding = (FragmentMyTagsBinding) inflate;
        this._binding = fragmentMyTagsBinding;
        if (fragmentMyTagsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTagsBinding = null;
        }
        View root = fragmentMyTagsBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentMyTagsBinding fragmentMyTagsBinding = this._binding;
        FragmentMyTagsBinding fragmentMyTagsBinding2 = null;
        if (fragmentMyTagsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTagsBinding = null;
        }
        fragmentMyTagsBinding.btnActiveNewTag.setBackgroundResource(R.drawable.background_custom_special_color);
        FragmentMyTagsBinding fragmentMyTagsBinding3 = this._binding;
        if (fragmentMyTagsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTagsBinding3 = null;
        }
        fragmentMyTagsBinding3.btnTagCalcomanie.setBackgroundResource(R.drawable.background_custom_accent_color);
        FragmentMyTagsBinding fragmentMyTagsBinding4 = this._binding;
        if (fragmentMyTagsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTagsBinding4 = null;
        }
        fragmentMyTagsBinding4.btnActiveTagPortatil.setBackgroundResource(R.drawable.background_custom_accent_color);
        FragmentMyTagsBinding fragmentMyTagsBinding5 = this._binding;
        if (fragmentMyTagsBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTagsBinding5 = null;
        }
        fragmentMyTagsBinding5.swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$$ExternalSyntheticLambda0
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                MyTagsFragment.onViewCreated$lambda$1(MyTagsFragment.this);
            }
        });
        getBalanceViewModel().getBalance();
        getBalanceViewModel().getBalanceResource().observe(getViewLifecycleOwner(), new MyTagsFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends BalanceResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$onViewCreated$2

            /* compiled from: MyTagsFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends BalanceResponse>> event) {
                invoke2((Event<Resource<BalanceResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<BalanceResponse>> event) {
                BalanceResponse data;
                AccountViewModel accountViewModel;
                FragmentMyTagsBinding fragmentMyTagsBinding6;
                Resource<BalanceResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    MyTagsFragment myTagsFragment = MyTagsFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        myTagsFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        myTagsFragment.endLoadingBehavior();
                        myTagsFragment.showError(myTagsFragment.getErrorMessageFromResource(contentIfNotHandled));
                        return;
                    }
                    if (i == 3 && (data = contentIfNotHandled.getData()) != null) {
                        accountViewModel = myTagsFragment.getAccountViewModel();
                        accountViewModel.getAccount();
                        BalanceData data2 = data.getData();
                        if (data2 != null) {
                            fragmentMyTagsBinding6 = myTagsFragment._binding;
                            if (fragmentMyTagsBinding6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                                fragmentMyTagsBinding6 = null;
                            }
                            TextView textView = fragmentMyTagsBinding6.currentlyCreditValue;
                            BalanceDataFormatted formattedBalance = data2.getFormattedBalance();
                            textView.setText(formattedBalance != null ? formattedBalance.getBalance() : null);
                        }
                    }
                }
            }
        }));
        getAccountViewModel().getAccountResource().observe(getViewLifecycleOwner(), new MyTagsFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends AccountResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$onViewCreated$3

            /* compiled from: MyTagsFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends AccountResponse>> event) {
                invoke2((Event<Resource<AccountResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<AccountResponse>> event) {
                AccountResponse data;
                TagsViewModel tagsViewModel;
                TagsViewModel tagsViewModel2;
                TagsViewModel tagsViewModel3;
                Resource<AccountResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    MyTagsFragment myTagsFragment = MyTagsFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 2) {
                        myTagsFragment.endLoadingBehavior();
                        myTagsFragment.showError(myTagsFragment.getErrorMessageFromResource(contentIfNotHandled));
                        return;
                    }
                    if (i == 3 && (data = contentIfNotHandled.getData()) != null) {
                        AccountData data2 = data.getData();
                        myTagsFragment.isAccountIndividual = data2 != null ? data2.getIndividual() : true;
                        tagsViewModel = myTagsFragment.getTagsViewModel();
                        tagsViewModel.setPage("1");
                        tagsViewModel2 = myTagsFragment.getTagsViewModel();
                        Context requireContext = myTagsFragment.requireContext();
                        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                        tagsViewModel2.setQ(new TokenManager(requireContext).getValueStringByKey(Constants.KEY_VALUE_FILTER_MY_TAGS));
                        tagsViewModel3 = myTagsFragment.getTagsViewModel();
                        tagsViewModel3.getTags();
                    }
                }
            }
        }));
        getTagsViewModel().getTagsResource().observe(getViewLifecycleOwner(), new MyTagsFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends TagsResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$onViewCreated$4

            /* compiled from: MyTagsFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends TagsResponse>> event) {
                invoke2((Event<Resource<TagsResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<TagsResponse>> event) {
                TagsViewModel tagsViewModel;
                boolean z;
                InstalattionManualsViewModel instalattionManualsViewModel;
                Resource<TagsResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    MyTagsFragment myTagsFragment = MyTagsFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        tagsViewModel = myTagsFragment.getTagsViewModel();
                        if (Intrinsics.areEqual(tagsViewModel.getPage(), "1")) {
                            return;
                        }
                        myTagsFragment.beginLoadingBehaviorPagination();
                        return;
                    }
                    if (i == 2) {
                        myTagsFragment.endLoadingBehavior();
                        myTagsFragment.endLoadingBehaviorPagination();
                        myTagsFragment.showError(myTagsFragment.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3) {
                            return;
                        }
                        myTagsFragment.endLoadingBehaviorPagination();
                        TagsResponse data = contentIfNotHandled.getData();
                        if (data != null) {
                            TagData data2 = data.getData();
                            z = myTagsFragment.isAccountIndividual;
                            myTagsFragment.initView(data2, z);
                            instalattionManualsViewModel = myTagsFragment.getInstalattionManualsViewModel();
                            instalattionManualsViewModel.getInstalattionManuals();
                        }
                    }
                }
            }
        }));
        getInstalattionManualsViewModel().getInstalattionManualsResource().observe(getViewLifecycleOwner(), new MyTagsFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends InstalattionManualsResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$onViewCreated$5

            /* compiled from: MyTagsFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends InstalattionManualsResponse>> event) {
                invoke2((Event<Resource<InstalattionManualsResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<InstalattionManualsResponse>> event) {
                Resource<InstalattionManualsResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    MyTagsFragment myTagsFragment = MyTagsFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 2) {
                        myTagsFragment.endLoadingBehavior();
                        myTagsFragment.showError(myTagsFragment.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3) {
                            return;
                        }
                        myTagsFragment.endLoadingBehavior();
                        InstalattionManualsResponse data = contentIfNotHandled.getData();
                        if (data != null) {
                            contentIfNotHandled.getData();
                            myTagsFragment.instalattionManualsResponse = data;
                        }
                    }
                }
            }
        }));
        getDesactiveTagViewModel().getDesactiveTagResource().observe(getViewLifecycleOwner(), new MyTagsFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends DesactiveTagResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$onViewCreated$6

            /* compiled from: MyTagsFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends DesactiveTagResponse>> event) {
                invoke2((Event<Resource<DesactiveTagResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<DesactiveTagResponse>> event) {
                TagsViewModel tagsViewModel;
                TagsViewModel tagsViewModel2;
                Resource<DesactiveTagResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    MyTagsFragment myTagsFragment = MyTagsFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        myTagsFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        myTagsFragment.endLoadingBehavior();
                        myTagsFragment.showError(myTagsFragment.getErrorMessageFromResource(contentIfNotHandled));
                        return;
                    }
                    if (i != 3) {
                        return;
                    }
                    myTagsFragment.endLoadingBehavior();
                    DesactiveTagResponse data = contentIfNotHandled.getData();
                    if (data != null) {
                        String message = data.getMessage();
                        if (message == null) {
                            message = myTagsFragment.getString(R.string.message_tag_desactived_success);
                            Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
                        }
                        myTagsFragment.showSuccess(message);
                        String string = myTagsFragment.getString(R.string.message_alert_title_tags_info_tag);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        String string2 = myTagsFragment.getString(R.string.message_alert_info_tags_desactive_tag_success);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        myTagsFragment.showConfirmTitleDialogInfo(string, string2);
                        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(myTagsFragment.requireContext());
                        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
                        ParametersBuilder parametersBuilder = new ParametersBuilder();
                        parametersBuilder.param("tag_deactivated", "Se Desactivo un Tag");
                        firebaseAnalytics.logEvent("tag_deactivated", parametersBuilder.getZza());
                        tagsViewModel = myTagsFragment.getTagsViewModel();
                        tagsViewModel.setPage("1");
                        tagsViewModel2 = myTagsFragment.getTagsViewModel();
                        tagsViewModel2.getTags();
                    }
                }
            }
        }));
        getActiveTagViewModel().getActiveTagResource().observe(getViewLifecycleOwner(), new MyTagsFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends ActiveTagResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$onViewCreated$7

            /* compiled from: MyTagsFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends ActiveTagResponse>> event) {
                invoke2((Event<Resource<ActiveTagResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<ActiveTagResponse>> event) {
                TagsViewModel tagsViewModel;
                TagsViewModel tagsViewModel2;
                Resource<ActiveTagResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    MyTagsFragment myTagsFragment = MyTagsFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        myTagsFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        myTagsFragment.endLoadingBehavior();
                        myTagsFragment.showError(myTagsFragment.getErrorMessageFromResource(contentIfNotHandled));
                        return;
                    }
                    if (i != 3) {
                        return;
                    }
                    myTagsFragment.endLoadingBehavior();
                    ActiveTagResponse data = contentIfNotHandled.getData();
                    if (data != null) {
                        String message = data.getMessage();
                        if (message == null) {
                            message = myTagsFragment.getString(R.string.message_tag_actived_success);
                            Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
                        }
                        myTagsFragment.showSuccess(message);
                        String string = myTagsFragment.getString(R.string.message_alert_title_tags_info_tag);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        String string2 = myTagsFragment.getString(R.string.message_alert_info_tags_desactive_tag_success);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        myTagsFragment.showConfirmTitleDialogInfo(string, string2);
                        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(myTagsFragment.requireContext());
                        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
                        ParametersBuilder parametersBuilder = new ParametersBuilder();
                        parametersBuilder.param("tag_reactivated", "Se Activo un Tag de nuevo");
                        firebaseAnalytics.logEvent("tag_reactivated", parametersBuilder.getZza());
                        tagsViewModel = myTagsFragment.getTagsViewModel();
                        tagsViewModel.setPage("1");
                        tagsViewModel2 = myTagsFragment.getTagsViewModel();
                        tagsViewModel2.getTags();
                    }
                }
            }
        }));
        FragmentMyTagsBinding fragmentMyTagsBinding6 = this._binding;
        if (fragmentMyTagsBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentMyTagsBinding2 = fragmentMyTagsBinding6;
        }
        fragmentMyTagsBinding2.rvTags.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$onViewCreated$8
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
                TagsViewModel tagsViewModel;
                TagsViewModel tagsViewModel2;
                TagsViewModel tagsViewModel3;
                TagsViewModel tagsViewModel4;
                TagData data;
                AccountTagObject accountTagObject;
                TagData data2;
                AccountTagObject accountTagObject2;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrollStateChanged(recyclerView, newState);
                if (recyclerView.canScrollVertically(1) || newState != 0) {
                    return;
                }
                tagsViewModel = MyTagsFragment.this.getTagsViewModel();
                TagsResponse value = tagsViewModel.m3935getTagsResponse().getValue();
                Integer num = null;
                String nextPageUrl = (value == null || (data2 = value.getData()) == null || (accountTagObject2 = data2.getAccountTagObject()) == null) ? null : accountTagObject2.getNextPageUrl();
                if (nextPageUrl == null || nextPageUrl.length() == 0) {
                    return;
                }
                tagsViewModel2 = MyTagsFragment.this.getTagsViewModel();
                tagsViewModel3 = MyTagsFragment.this.getTagsViewModel();
                TagsResponse value2 = tagsViewModel3.m3935getTagsResponse().getValue();
                if (value2 != null && (data = value2.getData()) != null && (accountTagObject = data.getAccountTagObject()) != null) {
                    num = Integer.valueOf(accountTagObject.getCurrentPage() + 1);
                }
                tagsViewModel2.setPage(String.valueOf(num));
                tagsViewModel4 = MyTagsFragment.this.getTagsViewModel();
                tagsViewModel4.getTags();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, dx, dy);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(MyTagsFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getTagsViewModel().setPage("1");
        Context requireContext = this$0.requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        new TokenManager(requireContext).saveStringDataInPreferences(Constants.KEY_VALUE_FILTER_MY_TAGS, "");
        this$0.getBalanceViewModel().getBalance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initView(TagData tagData, boolean isIndividualAccount) {
        if (this.tagsListAdapter == null) {
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            this.tagsListAdapter = new TagsListAdapter(requireContext, isIndividualAccount);
        }
        FragmentMyTagsBinding fragmentMyTagsBinding = this._binding;
        TagsListAdapter tagsListAdapter = null;
        if (fragmentMyTagsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTagsBinding = null;
        }
        RecyclerView recyclerView = fragmentMyTagsBinding.rvTags;
        TagsListAdapter tagsListAdapter2 = this.tagsListAdapter;
        if (tagsListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagsListAdapter");
            tagsListAdapter2 = null;
        }
        recyclerView.setAdapter(tagsListAdapter2);
        FragmentMyTagsBinding fragmentMyTagsBinding2 = this._binding;
        if (fragmentMyTagsBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTagsBinding2 = null;
        }
        fragmentMyTagsBinding2.btnActiveNewTag.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyTagsFragment.initView$lambda$2(MyTagsFragment.this, view);
            }
        });
        FragmentMyTagsBinding fragmentMyTagsBinding3 = this._binding;
        if (fragmentMyTagsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTagsBinding3 = null;
        }
        fragmentMyTagsBinding3.btnTagCalcomanie.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyTagsFragment.initView$lambda$3(MyTagsFragment.this, view);
            }
        });
        FragmentMyTagsBinding fragmentMyTagsBinding4 = this._binding;
        if (fragmentMyTagsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTagsBinding4 = null;
        }
        fragmentMyTagsBinding4.btnActiveTagPortatil.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyTagsFragment.initView$lambda$4(MyTagsFragment.this, view);
            }
        });
        FragmentMyTagsBinding fragmentMyTagsBinding5 = this._binding;
        if (fragmentMyTagsBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTagsBinding5 = null;
        }
        fragmentMyTagsBinding5.btnFilterMyTags.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyTagsFragment.initView$lambda$5(MyTagsFragment.this, view);
            }
        });
        List<AccountTagList> accountTagList = tagData.getAccountTagObject().getAccountTagList();
        if (accountTagList == null || accountTagList.isEmpty()) {
            FragmentMyTagsBinding fragmentMyTagsBinding6 = this._binding;
            if (fragmentMyTagsBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentMyTagsBinding6 = null;
            }
            fragmentMyTagsBinding6.txtLabelTitle.setVisibility(0);
            FragmentMyTagsBinding fragmentMyTagsBinding7 = this._binding;
            if (fragmentMyTagsBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentMyTagsBinding7 = null;
            }
            fragmentMyTagsBinding7.swipeRefreshLayout.setVisibility(4);
        } else {
            FragmentMyTagsBinding fragmentMyTagsBinding8 = this._binding;
            if (fragmentMyTagsBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentMyTagsBinding8 = null;
            }
            fragmentMyTagsBinding8.txtLabelTitle.setVisibility(8);
            FragmentMyTagsBinding fragmentMyTagsBinding9 = this._binding;
            if (fragmentMyTagsBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentMyTagsBinding9 = null;
            }
            fragmentMyTagsBinding9.swipeRefreshLayout.setVisibility(0);
            String prevPageUrl = tagData.getAccountTagObject().getPrevPageUrl();
            if (prevPageUrl == null || prevPageUrl.length() == 0) {
                TagsListAdapter tagsListAdapter3 = this.tagsListAdapter;
                if (tagsListAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tagsListAdapter");
                    tagsListAdapter3 = null;
                }
                tagsListAdapter3.submitList(tagData.getAccountTagObject().getAccountTagList());
            } else {
                TagsListAdapter tagsListAdapter4 = this.tagsListAdapter;
                if (tagsListAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tagsListAdapter");
                    tagsListAdapter4 = null;
                }
                TagsListAdapter tagsListAdapter5 = this.tagsListAdapter;
                if (tagsListAdapter5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tagsListAdapter");
                    tagsListAdapter5 = null;
                }
                List<AccountTagList> currentList = tagsListAdapter5.getCurrentList();
                Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
                tagsListAdapter4.submitList(CollectionsKt.plus((Collection) currentList, (Iterable) tagData.getAccountTagObject().getAccountTagList()));
            }
        }
        TagsListAdapter tagsListAdapter6 = this.tagsListAdapter;
        if (tagsListAdapter6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagsListAdapter");
            tagsListAdapter6 = null;
        }
        tagsListAdapter6.setOnItemClickListener(new Function1<AccountTagList, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$initView$5
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AccountTagList accountTagList2) {
                invoke2(accountTagList2);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(AccountTagList accountTagList2) {
                Intrinsics.checkNotNullParameter(accountTagList2, "accountTagList");
                MyTagsFragment.this.initMenuTag(Intrinsics.areEqual(accountTagList2.getStatus(), "Activated"), accountTagList2);
            }
        });
        TagsListAdapter tagsListAdapter7 = this.tagsListAdapter;
        if (tagsListAdapter7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagsListAdapter");
        } else {
            tagsListAdapter = tagsListAdapter7;
        }
        tagsListAdapter.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$initView$6
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeRemoved(int positionStart, int itemCount) {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeInserted(int positionStart, int itemCount) {
                TagsViewModel tagsViewModel;
                FragmentMyTagsBinding fragmentMyTagsBinding10;
                tagsViewModel = MyTagsFragment.this.getTagsViewModel();
                if (Intrinsics.areEqual(tagsViewModel.getPage(), "1")) {
                    return;
                }
                fragmentMyTagsBinding10 = MyTagsFragment.this._binding;
                if (fragmentMyTagsBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentMyTagsBinding10 = null;
                }
                fragmentMyTagsBinding10.rvTags.smoothScrollBy(0, 600);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$2(MyTagsFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(ActiveNewTagFragmentDirections.INSTANCE.actionGlobalToActiveNewTagFragment());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$3(MyTagsFragment this$0, View view) {
        String str;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        InstalattionManualsResponse instalattionManualsResponse = this$0.instalattionManualsResponse;
        if (instalattionManualsResponse == null || (str = instalattionManualsResponse.getSticker()) == null) {
            str = "";
        }
        this$0.showBottomSheetGenericTooltipInstalattion(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$4(MyTagsFragment this$0, View view) {
        String str;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        InstalattionManualsResponse instalattionManualsResponse = this$0.instalattionManualsResponse;
        if (instalattionManualsResponse == null || (str = instalattionManualsResponse.getPortable()) == null) {
            str = "";
        }
        this$0.showBottomSheetGenericTooltipInstalattion(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$5(MyTagsFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(MyTagsFragmentDirections.INSTANCE.actionNavTagsToFilterMyTagsFragment());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initMenuTag(boolean tagActived, final AccountTagList accountTagList) {
        ExtensionFunctionsKt.hideKeyboard(this);
        CustomSheetTagMenu customSheetTagMenu = new CustomSheetTagMenu(tagActived, this.isAccountIndividual, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$initMenuTag$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MyTagsFragment.this.safeNav(MyTagsFragmentDirections.INSTANCE.actionNavTagsToLimitConsumptionFragment(accountTagList));
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }
        }, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$initMenuTag$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MyTagsFragment.this.showBottomSheetDigitalTag(accountTagList.getTagPan());
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }
        }, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$initMenuTag$3
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MyTagsFragment.this.safeNav(MyTagsFragmentDirections.INSTANCE.actionNavTagsToEditTagFragment(accountTagList));
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }
        }, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$initMenuTag$4
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ActivateTagViewModel activeTagViewModel;
                ActivateTagViewModel activeTagViewModel2;
                activeTagViewModel = MyTagsFragment.this.getActiveTagViewModel();
                activeTagViewModel.setElementTagList(String.valueOf(accountTagList.getTagID()));
                activeTagViewModel2 = MyTagsFragment.this.getActiveTagViewModel();
                activeTagViewModel2.activeTag();
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }
        }, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$initMenuTag$5
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MyTagsFragment myTagsFragment = MyTagsFragment.this;
                String string = myTagsFragment.getString(R.string.message_bottom_sheet_tags_desactive_tag);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = MyTagsFragment.this.getString(R.string.message_alert_info_tags_desactive_tag);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                final MyTagsFragment myTagsFragment2 = MyTagsFragment.this;
                final AccountTagList accountTagList2 = accountTagList;
                myTagsFragment.showConfirmTitleDialog(string, string2, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$initMenuTag$5.1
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
                        DesactiveTagViewModel desactiveTagViewModel;
                        DesactiveTagViewModel desactiveTagViewModel2;
                        desactiveTagViewModel = MyTagsFragment.this.getDesactiveTagViewModel();
                        desactiveTagViewModel.setElementTagList(String.valueOf(accountTagList2.getTagID()));
                        desactiveTagViewModel2 = MyTagsFragment.this.getDesactiveTagViewModel();
                        desactiveTagViewModel2.desactiveTag();
                    }
                });
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }
        }, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$initMenuTag$6
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MyTagsFragment.this.safeNav(MyTagsFragmentDirections.INSTANCE.actionNavTagsToCancelTagFragment(accountTagList));
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }
        });
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        CustomSheetTagMenu.show$default(customSheetTagMenu, requireContext, null, new Function1<CustomSheetTagMenu, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$initMenuTag$7
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CustomSheetTagMenu customSheetTagMenu2) {
                invoke2(customSheetTagMenu2);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CustomSheetTagMenu show) {
                Intrinsics.checkNotNullParameter(show, "$this$show");
                show.onPositiveInVisible();
                show.displayNegativeButton(false);
                show.displayPositiveButton(false);
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentMyTagsBinding fragmentMyTagsBinding = this._binding;
        FragmentMyTagsBinding fragmentMyTagsBinding2 = null;
        if (fragmentMyTagsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTagsBinding = null;
        }
        fragmentMyTagsBinding.swipeRefreshLayout.setRefreshing(false);
        FragmentMyTagsBinding fragmentMyTagsBinding3 = this._binding;
        if (fragmentMyTagsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTagsBinding3 = null;
        }
        fragmentMyTagsBinding3.rvTags.setVisibility(0);
        FragmentMyTagsBinding fragmentMyTagsBinding4 = this._binding;
        if (fragmentMyTagsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTagsBinding4 = null;
        }
        fragmentMyTagsBinding4.linearCurrentBalance.setVisibility(0);
        FragmentMyTagsBinding fragmentMyTagsBinding5 = this._binding;
        if (fragmentMyTagsBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTagsBinding5 = null;
        }
        fragmentMyTagsBinding5.btnActiveNewTag.setVisibility(0);
        FragmentMyTagsBinding fragmentMyTagsBinding6 = this._binding;
        if (fragmentMyTagsBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTagsBinding6 = null;
        }
        fragmentMyTagsBinding6.btnTagCalcomanie.setVisibility(0);
        FragmentMyTagsBinding fragmentMyTagsBinding7 = this._binding;
        if (fragmentMyTagsBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTagsBinding7 = null;
        }
        fragmentMyTagsBinding7.btnActiveTagPortatil.setVisibility(0);
        FragmentMyTagsBinding fragmentMyTagsBinding8 = this._binding;
        if (fragmentMyTagsBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTagsBinding8 = null;
        }
        fragmentMyTagsBinding8.clContainerLoader.setVisibility(8);
        FragmentMyTagsBinding fragmentMyTagsBinding9 = this._binding;
        if (fragmentMyTagsBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentMyTagsBinding2 = fragmentMyTagsBinding9;
        }
        fragmentMyTagsBinding2.btnFilterMyTags.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentMyTagsBinding fragmentMyTagsBinding = this._binding;
        FragmentMyTagsBinding fragmentMyTagsBinding2 = null;
        if (fragmentMyTagsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTagsBinding = null;
        }
        fragmentMyTagsBinding.rvTags.setVisibility(8);
        FragmentMyTagsBinding fragmentMyTagsBinding3 = this._binding;
        if (fragmentMyTagsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTagsBinding3 = null;
        }
        fragmentMyTagsBinding3.swipeRefreshLayout.setRefreshing(true);
        FragmentMyTagsBinding fragmentMyTagsBinding4 = this._binding;
        if (fragmentMyTagsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTagsBinding4 = null;
        }
        fragmentMyTagsBinding4.linearCurrentBalance.setVisibility(8);
        FragmentMyTagsBinding fragmentMyTagsBinding5 = this._binding;
        if (fragmentMyTagsBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTagsBinding5 = null;
        }
        fragmentMyTagsBinding5.btnActiveNewTag.setVisibility(8);
        FragmentMyTagsBinding fragmentMyTagsBinding6 = this._binding;
        if (fragmentMyTagsBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTagsBinding6 = null;
        }
        fragmentMyTagsBinding6.txtLabelTitle.setVisibility(8);
        FragmentMyTagsBinding fragmentMyTagsBinding7 = this._binding;
        if (fragmentMyTagsBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTagsBinding7 = null;
        }
        fragmentMyTagsBinding7.btnTagCalcomanie.setVisibility(8);
        FragmentMyTagsBinding fragmentMyTagsBinding8 = this._binding;
        if (fragmentMyTagsBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTagsBinding8 = null;
        }
        fragmentMyTagsBinding8.btnActiveTagPortatil.setVisibility(8);
        FragmentMyTagsBinding fragmentMyTagsBinding9 = this._binding;
        if (fragmentMyTagsBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTagsBinding9 = null;
        }
        fragmentMyTagsBinding9.clContainerLoader.setVisibility(8);
        FragmentMyTagsBinding fragmentMyTagsBinding10 = this._binding;
        if (fragmentMyTagsBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentMyTagsBinding2 = fragmentMyTagsBinding10;
        }
        fragmentMyTagsBinding2.btnFilterMyTags.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehaviorPagination() {
        FragmentMyTagsBinding fragmentMyTagsBinding = this._binding;
        if (fragmentMyTagsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTagsBinding = null;
        }
        fragmentMyTagsBinding.clContainerLoader.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehaviorPagination() {
        FragmentMyTagsBinding fragmentMyTagsBinding = this._binding;
        if (fragmentMyTagsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyTagsBinding = null;
        }
        fragmentMyTagsBinding.clContainerLoader.setVisibility(8);
    }

    public MyTagsFragment() {
        final MyTagsFragment myTagsFragment = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$balanceViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = MyTagsFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new BalanceViewModelFactory(new TokenManager(requireContext));
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$special$$inlined$viewModels$default$2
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
        this.balanceViewModel = FragmentViewModelLazyKt.createViewModelLazy(myTagsFragment, Reflection.getOrCreateKotlinClass(BalanceViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$special$$inlined$viewModels$default$4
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
        Function0<ViewModelProvider.Factory> function04 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$tagsViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = MyTagsFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new TagsViewModelFactory(new TokenManager(requireContext));
            }
        };
        final Function0<Fragment> function05 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$special$$inlined$viewModels$default$6
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy2 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$special$$inlined$viewModels$default$7
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.tagsViewModel = FragmentViewModelLazyKt.createViewModelLazy(myTagsFragment, Reflection.getOrCreateKotlinClass(TagsViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$special$$inlined$viewModels$default$8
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$special$$inlined$viewModels$default$9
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
        Function0<ViewModelProvider.Factory> function06 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$accountViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = MyTagsFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new AccountViewModelFactory(new TokenManager(requireContext));
            }
        };
        final Function0<Fragment> function07 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$special$$inlined$viewModels$default$11
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy3 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$special$$inlined$viewModels$default$12
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.accountViewModel = FragmentViewModelLazyKt.createViewModelLazy(myTagsFragment, Reflection.getOrCreateKotlinClass(AccountViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$special$$inlined$viewModels$default$13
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$special$$inlined$viewModels$default$14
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
        Function0<ViewModelProvider.Factory> function08 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$desactiveTagViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = MyTagsFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new DesactiveTagViewModelFactory(new TokenManager(requireContext));
            }
        };
        final Function0<Fragment> function09 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$special$$inlined$viewModels$default$16
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy4 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$special$$inlined$viewModels$default$17
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.desactiveTagViewModel = FragmentViewModelLazyKt.createViewModelLazy(myTagsFragment, Reflection.getOrCreateKotlinClass(DesactiveTagViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$special$$inlined$viewModels$default$18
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$special$$inlined$viewModels$default$19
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
        Function0<ViewModelProvider.Factory> function010 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$activeTagViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = MyTagsFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new ActivateTagViewModelFactory(new TokenManager(requireContext));
            }
        };
        final Function0<Fragment> function011 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$special$$inlined$viewModels$default$21
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy5 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$special$$inlined$viewModels$default$22
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.activeTagViewModel = FragmentViewModelLazyKt.createViewModelLazy(myTagsFragment, Reflection.getOrCreateKotlinClass(ActivateTagViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$special$$inlined$viewModels$default$23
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$special$$inlined$viewModels$default$24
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
        Function0<ViewModelProvider.Factory> function012 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$instalattionManualsViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = MyTagsFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new InstalattionManualsViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function013 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$special$$inlined$viewModels$default$26
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy6 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$special$$inlined$viewModels$default$27
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.instalattionManualsViewModel = FragmentViewModelLazyKt.createViewModelLazy(myTagsFragment, Reflection.getOrCreateKotlinClass(InstalattionManualsViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$special$$inlined$viewModels$default$28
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myTags.MyTagsFragment$special$$inlined$viewModels$default$29
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                ViewModelStoreOwner m3794viewModels$lambda1;
                CreationExtras creationExtras;
                Function0 function014 = Function0.this;
                if (function014 != null && (creationExtras = (CreationExtras) function014.invoke()) != null) {
                    return creationExtras;
                }
                m3794viewModels$lambda1 = FragmentViewModelLazyKt.m3794viewModels$lambda1(lazy6);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = m3794viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) m3794viewModels$lambda1 : null;
                return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            }
        }, function012);
        this.isAccountIndividual = true;
    }
}
