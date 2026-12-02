package com.easytrip.user.ui.activities;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.ActivityKt;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavControllerKt;
import androidx.navigation.ui.NavigationViewKt;
import com.bugsnag.android.Bugsnag;
import com.easytrip.user.R;
import com.easytrip.user.cases.account.AccountViewModel;
import com.easytrip.user.cases.account.AccountViewModelFactory;
import com.easytrip.user.cases.logout.LogoutViewModel;
import com.easytrip.user.cases.logout.LogoutViewModelFactory;
import com.easytrip.user.cases.removeDevice.RemoveDeviceViewModel;
import com.easytrip.user.cases.removeDevice.RemoveDeviceViewModelFactory;
import com.easytrip.user.cases.tags.TagsViewModel;
import com.easytrip.user.cases.tags.TagsViewModelFactory;
import com.easytrip.user.core.Constants;
import com.easytrip.user.core.ExtensionFunctionsKt;
import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.core.models.AccountData;
import com.easytrip.user.core.models.LogoutResponse;
import com.easytrip.user.core.models.removeDevice.RemoveDeviceResponse;
import com.easytrip.user.core.models.tags.AccountTagList;
import com.easytrip.user.core.models.tags.TagData;
import com.easytrip.user.core.models.tags.TagsResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.ActivityHomeBinding;
import com.freshchat.consumer.sdk.Freshchat;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationView;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: HomeActivity.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010#\u001a\u00020$H\u0002J\b\u0010%\u001a\u00020$H\u0002J\b\u0010&\u001a\u00020$H\u0002J\b\u0010'\u001a\u00020$H\u0002J\b\u0010(\u001a\u00020$H\u0002J\b\u0010)\u001a\u00020$H\u0002J\b\u0010*\u001a\u00020$H\u0002J\u0012\u0010+\u001a\u00020$2\b\u0010,\u001a\u0004\u0018\u00010-H\u0014J\b\u0010.\u001a\u00020\"H\u0016J\b\u0010/\u001a\u00020$H\u0002J\u0010\u00100\u001a\u00020$2\u0006\u00101\u001a\u000202H\u0002J\b\u00103\u001a\u00020$H\u0002J\b\u00104\u001a\u00020$H\u0002J\b\u00105\u001a\u00020$H\u0002J\u0010\u00106\u001a\u00020$2\u0006\u00107\u001a\u000208H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\b\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\b\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\b\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\b\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/easytrip/user/ui/activities/HomeActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "accountViewModel", "Lcom/easytrip/user/cases/account/AccountViewModel;", "getAccountViewModel", "()Lcom/easytrip/user/cases/account/AccountViewModel;", "accountViewModel$delegate", "Lkotlin/Lazy;", "appBarConfiguration", "Landroidx/navigation/ui/AppBarConfiguration;", "binding", "Lcom/easytrip/user/databinding/ActivityHomeBinding;", "logoutViewModel", "Lcom/easytrip/user/cases/logout/LogoutViewModel;", "getLogoutViewModel", "()Lcom/easytrip/user/cases/logout/LogoutViewModel;", "logoutViewModel$delegate", "navController", "Landroidx/navigation/NavController;", "getNavController", "()Landroidx/navigation/NavController;", "navController$delegate", "removeDeviceViewModel", "Lcom/easytrip/user/cases/removeDevice/RemoveDeviceViewModel;", "getRemoveDeviceViewModel", "()Lcom/easytrip/user/cases/removeDevice/RemoveDeviceViewModel;", "removeDeviceViewModel$delegate", "tagsViewModel", "Lcom/easytrip/user/cases/tags/TagsViewModel;", "getTagsViewModel", "()Lcom/easytrip/user/cases/tags/TagsViewModel;", "tagsViewModel$delegate", "userHaveTags", "", "hideBottomBar", "", "hideBubbleChat", "hideTextsToolBar", "initBottomBar", "initBubbleChat", "initDestinationChangedListener", "initMenuDrawerItemSelected", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onSupportNavigateUp", "openUrlEnterprise", "safeNav", HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, "", "setBugsnagCredentials", "showBottomBar", "showBubbleChat", "validateUserHaveTags", "data", "Lcom/easytrip/user/core/models/tags/TagData;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class HomeActivity extends AppCompatActivity {

    /* renamed from: accountViewModel$delegate, reason: from kotlin metadata */
    private final Lazy accountViewModel;
    private AppBarConfiguration appBarConfiguration;
    private ActivityHomeBinding binding;

    /* renamed from: logoutViewModel$delegate, reason: from kotlin metadata */
    private final Lazy logoutViewModel;

    /* renamed from: navController$delegate, reason: from kotlin metadata */
    private final Lazy navController = LazyKt.lazy(new Function0<NavController>() { // from class: com.easytrip.user.ui.activities.HomeActivity$navController$2
        /* JADX INFO: Access modifiers changed from: package-private */
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final NavController invoke() {
            return ActivityKt.findNavController(HomeActivity.this, R.id.nav_host_fragment_content_home);
        }
    });

    /* renamed from: removeDeviceViewModel$delegate, reason: from kotlin metadata */
    private final Lazy removeDeviceViewModel;

    /* renamed from: tagsViewModel$delegate, reason: from kotlin metadata */
    private final Lazy tagsViewModel;
    private boolean userHaveTags;

    public HomeActivity() {
        final HomeActivity homeActivity = this;
        final Function0 function0 = null;
        this.accountViewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(AccountViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.activities.HomeActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return ComponentActivity.this.getViewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.activities.HomeActivity$accountViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return new AccountViewModelFactory(new TokenManager(HomeActivity.this));
            }
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.activities.HomeActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function02 = Function0.this;
                return (function02 == null || (creationExtras = (CreationExtras) function02.invoke()) == null) ? homeActivity.getDefaultViewModelCreationExtras() : creationExtras;
            }
        });
        this.logoutViewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(LogoutViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.activities.HomeActivity$special$$inlined$viewModels$default$5
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return ComponentActivity.this.getViewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.activities.HomeActivity$logoutViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return new LogoutViewModelFactory(new TokenManager(HomeActivity.this));
            }
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.activities.HomeActivity$special$$inlined$viewModels$default$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function02 = Function0.this;
                return (function02 == null || (creationExtras = (CreationExtras) function02.invoke()) == null) ? homeActivity.getDefaultViewModelCreationExtras() : creationExtras;
            }
        });
        this.removeDeviceViewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(RemoveDeviceViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.activities.HomeActivity$special$$inlined$viewModels$default$8
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return ComponentActivity.this.getViewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.activities.HomeActivity$removeDeviceViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return new RemoveDeviceViewModelFactory(HomeActivity.this);
            }
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.activities.HomeActivity$special$$inlined$viewModels$default$9
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function02 = Function0.this;
                return (function02 == null || (creationExtras = (CreationExtras) function02.invoke()) == null) ? homeActivity.getDefaultViewModelCreationExtras() : creationExtras;
            }
        });
        this.tagsViewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(TagsViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.activities.HomeActivity$special$$inlined$viewModels$default$11
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return ComponentActivity.this.getViewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.activities.HomeActivity$tagsViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return new TagsViewModelFactory(new TokenManager(HomeActivity.this));
            }
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.activities.HomeActivity$special$$inlined$viewModels$default$12
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function02 = Function0.this;
                return (function02 == null || (creationExtras = (CreationExtras) function02.invoke()) == null) ? homeActivity.getDefaultViewModelCreationExtras() : creationExtras;
            }
        });
    }

    private final AccountViewModel getAccountViewModel() {
        return (AccountViewModel) this.accountViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LogoutViewModel getLogoutViewModel() {
        return (LogoutViewModel) this.logoutViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RemoveDeviceViewModel getRemoveDeviceViewModel() {
        return (RemoveDeviceViewModel) this.removeDeviceViewModel.getValue();
    }

    private final TagsViewModel getTagsViewModel() {
        return (TagsViewModel) this.tagsViewModel.getValue();
    }

    private final NavController getNavController() {
        return (NavController) this.navController.getValue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityHomeBinding inflate = ActivityHomeBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        ActivityHomeBinding activityHomeBinding = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        ActivityHomeBinding activityHomeBinding2 = this.binding;
        if (activityHomeBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHomeBinding2 = null;
        }
        setSupportActionBar(activityHomeBinding2.appBarHome.toolbar);
        Set of = SetsKt.setOf((Object[]) new Integer[]{Integer.valueOf(R.id.nav_home), Integer.valueOf(R.id.nav_account), Integer.valueOf(R.id.nav_tags), Integer.valueOf(R.id.nav_trips), Integer.valueOf(R.id.nav_purchases_recharges), Integer.valueOf(R.id.nav_my_billing), Integer.valueOf(R.id.nav_my_billing_history), Integer.valueOf(R.id.nav_my_route), Integer.valueOf(R.id.nav_customer_enterprises), Integer.valueOf(R.id.nav_customer_service), Integer.valueOf(R.id.nav_logout)});
        ActivityHomeBinding activityHomeBinding3 = this.binding;
        if (activityHomeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHomeBinding3 = null;
        }
        this.appBarConfiguration = new AppBarConfiguration.Builder((Set<Integer>) of).setOpenableLayout(activityHomeBinding3.drawerLayout).setFallbackOnNavigateUpListener(new HomeActivity$inlined$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0(new Function0<Boolean>() { // from class: com.easytrip.user.ui.activities.HomeActivity$onCreate$$inlined$AppBarConfiguration$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return false;
            }
        })).build();
        HomeActivity homeActivity = this;
        NavController navController = getNavController();
        AppBarConfiguration appBarConfiguration = this.appBarConfiguration;
        if (appBarConfiguration == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appBarConfiguration");
            appBarConfiguration = null;
        }
        androidx.navigation.ui.ActivityKt.setupActionBarWithNavController(homeActivity, navController, appBarConfiguration);
        ActivityHomeBinding activityHomeBinding4 = this.binding;
        if (activityHomeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHomeBinding4 = null;
        }
        NavigationView navView = activityHomeBinding4.navView;
        Intrinsics.checkNotNullExpressionValue(navView, "navView");
        NavigationViewKt.setupWithNavController(navView, getNavController());
        ActivityHomeBinding activityHomeBinding5 = this.binding;
        if (activityHomeBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityHomeBinding = activityHomeBinding5;
        }
        activityHomeBinding.appBarHome.imgMyAccount.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.activities.HomeActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeActivity.onCreate$lambda$0(HomeActivity.this, view);
            }
        });
        initMenuDrawerItemSelected();
        initDestinationChangedListener();
        initBottomBar();
        initBubbleChat();
        getAccountViewModel().getAccount();
        HomeActivity homeActivity2 = this;
        new TokenManager(homeActivity2).saveStringDataInPreferences(Constants.KEY_VALUE_FILTER_MY_TAGS, "");
        getTagsViewModel().setQ(new TokenManager(homeActivity2).getValueStringByKey(Constants.KEY_VALUE_FILTER_MY_TAGS));
        getTagsViewModel().getTags();
        HomeActivity homeActivity3 = this;
        getAccountViewModel().getAccountData().observe(homeActivity3, new HomeActivity$sam$androidx_lifecycle_Observer$0(new Function1<AccountData, Unit>() { // from class: com.easytrip.user.ui.activities.HomeActivity$onCreate$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AccountData accountData) {
                invoke2(accountData);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Code restructure failed: missing block: B:25:0x0040, code lost:
            
                if (r3 == null) goto L14;
             */
            /* JADX WARN: Code restructure failed: missing block: B:7:0x002d, code lost:
            
                if (r3 == null) goto L14;
             */
            /* JADX WARN: Code restructure failed: missing block: B:8:0x0043, code lost:
            
                r4 = r3;
             */
            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void invoke2(AccountData accountData) {
                ActivityHomeBinding activityHomeBinding6;
                String str;
                ActivityHomeBinding activityHomeBinding7;
                ActivityHomeBinding activityHomeBinding8;
                activityHomeBinding6 = HomeActivity.this.binding;
                ActivityHomeBinding activityHomeBinding9 = null;
                if (activityHomeBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityHomeBinding6 = null;
                }
                TextView textView = activityHomeBinding6.appBarHome.txtValueAccountFirstname;
                String str2 = "";
                if (accountData.getIndividual()) {
                    str = " " + accountData.getForename();
                } else {
                    str = " " + accountData.getDesignation();
                }
                textView.setText(str2);
                if (accountData.getIndividual()) {
                    activityHomeBinding8 = HomeActivity.this.binding;
                    if (activityHomeBinding8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityHomeBinding9 = activityHomeBinding8;
                    }
                    Menu menu = activityHomeBinding9.navView.getMenu();
                    Intrinsics.checkNotNullExpressionValue(menu, "getMenu(...)");
                    menu.getItem(0).setIcon(R.drawable.ic_home_24);
                    return;
                }
                activityHomeBinding7 = HomeActivity.this.binding;
                if (activityHomeBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityHomeBinding9 = activityHomeBinding7;
                }
                Menu menu2 = activityHomeBinding9.navView.getMenu();
                Intrinsics.checkNotNullExpressionValue(menu2, "getMenu(...)");
                menu2.getItem(0).setIcon(R.drawable.ic_icon_enterprises_drawer);
            }
        }));
        getLogoutViewModel().getLogoutResource().observe(homeActivity3, new HomeActivity$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends LogoutResponse>>, Unit>() { // from class: com.easytrip.user.ui.activities.HomeActivity$onCreate$3

            /* compiled from: HomeActivity.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends LogoutResponse>> event) {
                invoke2((Event<Resource<LogoutResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<LogoutResponse>> event) {
                Resource<LogoutResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    HomeActivity homeActivity4 = HomeActivity.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 2) {
                        HomeActivity homeActivity5 = homeActivity4;
                        ExtensionFunctionsKt.showError(homeActivity5, ExtensionFunctionsKt.getErrorMessageFromResource(homeActivity5, contentIfNotHandled));
                    } else if (i == 3 && contentIfNotHandled.getData() != null) {
                        homeActivity4.setBugsnagCredentials();
                        homeActivity4.startActivity(new Intent(homeActivity4, (Class<?>) OnboardingActivity.class));
                        homeActivity4.finish();
                    }
                }
            }
        }));
        getTagsViewModel().getTagsResource().observe(homeActivity3, new HomeActivity$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends TagsResponse>>, Unit>() { // from class: com.easytrip.user.ui.activities.HomeActivity$onCreate$4

            /* compiled from: HomeActivity.kt */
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
                TagsResponse data;
                Resource<TagsResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    HomeActivity homeActivity4 = HomeActivity.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 2) {
                        HomeActivity homeActivity5 = homeActivity4;
                        ExtensionFunctionsKt.showError(homeActivity5, ExtensionFunctionsKt.getErrorMessageFromResource(homeActivity5, contentIfNotHandled));
                    } else if (i == 3 && (data = contentIfNotHandled.getData()) != null) {
                        homeActivity4.validateUserHaveTags(data.getData());
                    }
                }
            }
        }));
        getRemoveDeviceViewModel().getRemoveDeviceResource().observe(homeActivity3, new HomeActivity$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends RemoveDeviceResponse>>, Unit>() { // from class: com.easytrip.user.ui.activities.HomeActivity$onCreate$5

            /* compiled from: HomeActivity.kt */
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
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends RemoveDeviceResponse>> event) {
                invoke2((Event<Resource<RemoveDeviceResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<RemoveDeviceResponse>> event) {
                LogoutViewModel logoutViewModel;
                Resource<RemoveDeviceResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    HomeActivity homeActivity4 = HomeActivity.this;
                    if (WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()] != 1) {
                        logoutViewModel = homeActivity4.getLogoutViewModel();
                        logoutViewModel.logout();
                    }
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(HomeActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(R.id.nav_account);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void validateUserHaveTags(TagData data) {
        List<AccountTagList> accountTagList = data.getAccountTagObject().getAccountTagList();
        ActivityHomeBinding activityHomeBinding = null;
        if (accountTagList == null || accountTagList.isEmpty()) {
            this.userHaveTags = false;
            ActivityHomeBinding activityHomeBinding2 = this.binding;
            if (activityHomeBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityHomeBinding2 = null;
            }
            activityHomeBinding2.appBarHome.bottomNavView.getMenu().getItem(0).setIcon(R.drawable.ic_chevron_circle);
            ActivityHomeBinding activityHomeBinding3 = this.binding;
            if (activityHomeBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityHomeBinding = activityHomeBinding3;
            }
            activityHomeBinding.appBarHome.bottomNavView.getMenu().getItem(0).setTitle(R.string.activar_tu_tag);
            return;
        }
        this.userHaveTags = true;
        ActivityHomeBinding activityHomeBinding4 = this.binding;
        if (activityHomeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHomeBinding4 = null;
        }
        activityHomeBinding4.appBarHome.bottomNavView.getMenu().getItem(0).setIcon(R.drawable.ic_icon_sell_orange);
        ActivityHomeBinding activityHomeBinding5 = this.binding;
        if (activityHomeBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityHomeBinding = activityHomeBinding5;
        }
        activityHomeBinding.appBarHome.bottomNavView.getMenu().getItem(0).setTitle(R.string.mis_tags);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setBugsnagCredentials() {
        Bugsnag.setUser(null, "logged Out", "logged Out");
    }

    private final void initMenuDrawerItemSelected() {
        ActivityHomeBinding activityHomeBinding = this.binding;
        if (activityHomeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHomeBinding = null;
        }
        activityHomeBinding.navView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() { // from class: com.easytrip.user.ui.activities.HomeActivity$$ExternalSyntheticLambda0
            @Override // com.google.android.material.navigation.NavigationView.OnNavigationItemSelectedListener
            public final boolean onNavigationItemSelected(MenuItem menuItem) {
                boolean initMenuDrawerItemSelected$lambda$1;
                initMenuDrawerItemSelected$lambda$1 = HomeActivity.initMenuDrawerItemSelected$lambda$1(HomeActivity.this, menuItem);
                return initMenuDrawerItemSelected$lambda$1;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initMenuDrawerItemSelected$lambda$1(final HomeActivity this$0, MenuItem item) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(item, "item");
        ActivityHomeBinding activityHomeBinding = null;
        switch (item.getItemId()) {
            case R.id.nav_account /* 2131362948 */:
                ActivityHomeBinding activityHomeBinding2 = this$0.binding;
                if (activityHomeBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityHomeBinding = activityHomeBinding2;
                }
                activityHomeBinding.drawerLayout.close();
                this$0.safeNav(R.id.nav_account);
                return item.isChecked();
            case R.id.nav_aux_space_one /* 2131362949 */:
            case R.id.nav_controller_view_tag /* 2131362950 */:
            case R.id.nav_host_fragment_container /* 2131362954 */:
            case R.id.nav_host_fragment_content_home /* 2131362955 */:
            case R.id.nav_host_fragment_onboarding /* 2131362956 */:
            case R.id.nav_host_fragment_terms_and_conditions /* 2131362957 */:
            case R.id.nav_notifications /* 2131362962 */:
            default:
                return item.isChecked();
            case R.id.nav_customer_enterprises /* 2131362951 */:
                ActivityHomeBinding activityHomeBinding3 = this$0.binding;
                if (activityHomeBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityHomeBinding = activityHomeBinding3;
                }
                activityHomeBinding.drawerLayout.close();
                this$0.openUrlEnterprise();
                return item.isChecked();
            case R.id.nav_customer_service /* 2131362952 */:
                ActivityHomeBinding activityHomeBinding4 = this$0.binding;
                if (activityHomeBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityHomeBinding = activityHomeBinding4;
                }
                activityHomeBinding.drawerLayout.close();
                this$0.safeNav(R.id.nav_customer_service);
                return item.isChecked();
            case R.id.nav_home /* 2131362953 */:
                ActivityHomeBinding activityHomeBinding5 = this$0.binding;
                if (activityHomeBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityHomeBinding = activityHomeBinding5;
                }
                activityHomeBinding.drawerLayout.close();
                this$0.safeNav(R.id.nav_home);
                return item.isChecked();
            case R.id.nav_logout /* 2131362958 */:
                ExtensionFunctionsKt.showConfirmDialogWithTitleLogout(this$0, new Function0<Unit>() { // from class: com.easytrip.user.ui.activities.HomeActivity$initMenuDrawerItemSelected$1$1
                    /* JADX INFO: Access modifiers changed from: package-private */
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
                        ActivityHomeBinding activityHomeBinding6;
                        RemoveDeviceViewModel removeDeviceViewModel;
                        activityHomeBinding6 = HomeActivity.this.binding;
                        if (activityHomeBinding6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityHomeBinding6 = null;
                        }
                        activityHomeBinding6.drawerLayout.close();
                        removeDeviceViewModel = HomeActivity.this.getRemoveDeviceViewModel();
                        removeDeviceViewModel.removeDevice();
                    }
                });
                return item.isChecked();
            case R.id.nav_my_billing /* 2131362959 */:
                ActivityHomeBinding activityHomeBinding6 = this$0.binding;
                if (activityHomeBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityHomeBinding = activityHomeBinding6;
                }
                activityHomeBinding.drawerLayout.close();
                this$0.safeNav(R.id.nav_my_billing);
                return item.isChecked();
            case R.id.nav_my_billing_history /* 2131362960 */:
                ActivityHomeBinding activityHomeBinding7 = this$0.binding;
                if (activityHomeBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityHomeBinding = activityHomeBinding7;
                }
                activityHomeBinding.drawerLayout.close();
                this$0.safeNav(R.id.nav_my_billing_history);
                return item.isChecked();
            case R.id.nav_my_route /* 2131362961 */:
                ActivityHomeBinding activityHomeBinding8 = this$0.binding;
                if (activityHomeBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityHomeBinding = activityHomeBinding8;
                }
                activityHomeBinding.drawerLayout.close();
                this$0.safeNav(R.id.nav_my_route);
                return item.isChecked();
            case R.id.nav_purchases_recharges /* 2131362963 */:
                ActivityHomeBinding activityHomeBinding9 = this$0.binding;
                if (activityHomeBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityHomeBinding = activityHomeBinding9;
                }
                activityHomeBinding.drawerLayout.close();
                this$0.safeNav(R.id.nav_purchases_recharges);
                return item.isChecked();
            case R.id.nav_tags /* 2131362964 */:
                ActivityHomeBinding activityHomeBinding10 = this$0.binding;
                if (activityHomeBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityHomeBinding = activityHomeBinding10;
                }
                activityHomeBinding.drawerLayout.close();
                this$0.safeNav(R.id.nav_tags);
                return item.isChecked();
            case R.id.nav_trips /* 2131362965 */:
                ActivityHomeBinding activityHomeBinding11 = this$0.binding;
                if (activityHomeBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityHomeBinding = activityHomeBinding11;
                }
                activityHomeBinding.drawerLayout.close();
                this$0.safeNav(R.id.nav_trips);
                return item.isChecked();
        }
    }

    private final void initDestinationChangedListener() {
        getNavController().addOnDestinationChangedListener(new NavController.OnDestinationChangedListener() { // from class: com.easytrip.user.ui.activities.HomeActivity$$ExternalSyntheticLambda3
            @Override // androidx.navigation.NavController.OnDestinationChangedListener
            public final void onDestinationChanged(NavController navController, NavDestination navDestination, Bundle bundle) {
                HomeActivity.initDestinationChangedListener$lambda$2(HomeActivity.this, navController, navDestination, bundle);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initDestinationChangedListener$lambda$2(HomeActivity this$0, NavController controller, NavDestination destination, Bundle bundle) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(destination, "destination");
        ActivityHomeBinding activityHomeBinding = null;
        switch (destination.getId()) {
            case R.id.nav_account /* 2131362948 */:
                ActivityHomeBinding activityHomeBinding2 = this$0.binding;
                if (activityHomeBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityHomeBinding = activityHomeBinding2;
                }
                activityHomeBinding.appBarHome.imgMyAccount.setVisibility(8);
                this$0.hideTextsToolBar();
                this$0.showBubbleChat();
                this$0.showBottomBar();
                return;
            case R.id.nav_customer_service /* 2131362952 */:
                ActivityHomeBinding activityHomeBinding3 = this$0.binding;
                if (activityHomeBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityHomeBinding = activityHomeBinding3;
                }
                activityHomeBinding.appBarHome.imgMyAccount.setVisibility(0);
                this$0.hideTextsToolBar();
                this$0.showBubbleChat();
                this$0.showBottomBar();
                return;
            case R.id.nav_home /* 2131362953 */:
                ActivityHomeBinding activityHomeBinding4 = this$0.binding;
                if (activityHomeBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityHomeBinding4 = null;
                }
                activityHomeBinding4.appBarHome.imgMyAccount.setVisibility(0);
                this$0.showBottomBar();
                this$0.showBubbleChat();
                ActivityHomeBinding activityHomeBinding5 = this$0.binding;
                if (activityHomeBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityHomeBinding5 = null;
                }
                activityHomeBinding5.appBarHome.toolbar.setTitle("");
                ActivityHomeBinding activityHomeBinding6 = this$0.binding;
                if (activityHomeBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityHomeBinding6 = null;
                }
                activityHomeBinding6.appBarHome.txtLabelAccount.setVisibility(0);
                ActivityHomeBinding activityHomeBinding7 = this$0.binding;
                if (activityHomeBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityHomeBinding = activityHomeBinding7;
                }
                activityHomeBinding.appBarHome.txtValueAccountFirstname.setVisibility(0);
                return;
            case R.id.nav_my_billing /* 2131362959 */:
                ActivityHomeBinding activityHomeBinding8 = this$0.binding;
                if (activityHomeBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityHomeBinding = activityHomeBinding8;
                }
                activityHomeBinding.appBarHome.imgMyAccount.setVisibility(0);
                this$0.hideTextsToolBar();
                this$0.showBubbleChat();
                this$0.showBottomBar();
                return;
            case R.id.nav_my_billing_history /* 2131362960 */:
                ActivityHomeBinding activityHomeBinding9 = this$0.binding;
                if (activityHomeBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityHomeBinding = activityHomeBinding9;
                }
                activityHomeBinding.appBarHome.imgMyAccount.setVisibility(0);
                this$0.hideTextsToolBar();
                this$0.showBubbleChat();
                this$0.showBottomBar();
                return;
            case R.id.nav_my_route /* 2131362961 */:
                ActivityHomeBinding activityHomeBinding10 = this$0.binding;
                if (activityHomeBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityHomeBinding = activityHomeBinding10;
                }
                activityHomeBinding.appBarHome.imgMyAccount.setVisibility(0);
                this$0.hideTextsToolBar();
                this$0.hideBottomBar();
                this$0.showBubbleChat();
                return;
            case R.id.nav_purchases_recharges /* 2131362963 */:
                ActivityHomeBinding activityHomeBinding11 = this$0.binding;
                if (activityHomeBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityHomeBinding = activityHomeBinding11;
                }
                activityHomeBinding.appBarHome.imgMyAccount.setVisibility(0);
                this$0.hideTextsToolBar();
                this$0.showBubbleChat();
                this$0.showBottomBar();
                return;
            case R.id.nav_tags /* 2131362964 */:
                ActivityHomeBinding activityHomeBinding12 = this$0.binding;
                if (activityHomeBinding12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityHomeBinding = activityHomeBinding12;
                }
                activityHomeBinding.appBarHome.imgMyAccount.setVisibility(0);
                this$0.hideTextsToolBar();
                this$0.showBubbleChat();
                this$0.showBottomBar();
                return;
            case R.id.nav_trips /* 2131362965 */:
                ActivityHomeBinding activityHomeBinding13 = this$0.binding;
                if (activityHomeBinding13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityHomeBinding = activityHomeBinding13;
                }
                activityHomeBinding.appBarHome.imgMyAccount.setVisibility(0);
                this$0.hideTextsToolBar();
                this$0.showBubbleChat();
                this$0.showBottomBar();
                return;
            case R.id.paymentMethodsFragment /* 2131363053 */:
                ActivityHomeBinding activityHomeBinding14 = this$0.binding;
                if (activityHomeBinding14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityHomeBinding = activityHomeBinding14;
                }
                activityHomeBinding.appBarHome.imgMyAccount.setVisibility(8);
                this$0.hideTextsToolBar();
                this$0.hideBottomBar();
                this$0.showBubbleChat();
                return;
            default:
                ActivityHomeBinding activityHomeBinding15 = this$0.binding;
                if (activityHomeBinding15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityHomeBinding = activityHomeBinding15;
                }
                activityHomeBinding.appBarHome.imgMyAccount.setVisibility(8);
                this$0.hideTextsToolBar();
                this$0.hideBottomBar();
                this$0.hideBubbleChat();
                return;
        }
    }

    private final void openUrlEnterprise() {
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(Constants.URL_ENTERPRISES)));
        } catch (Exception unused) {
            String string = getString(R.string.error_request);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            ExtensionFunctionsKt.showError(this, string);
        }
    }

    private final void initBottomBar() {
        ActivityHomeBinding activityHomeBinding = this.binding;
        if (activityHomeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHomeBinding = null;
        }
        activityHomeBinding.appBarHome.bottomNavView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() { // from class: com.easytrip.user.ui.activities.HomeActivity$$ExternalSyntheticLambda2
            @Override // com.google.android.material.navigation.NavigationBarView.OnItemSelectedListener
            public final boolean onNavigationItemSelected(MenuItem menuItem) {
                boolean initBottomBar$lambda$3;
                initBottomBar$lambda$3 = HomeActivity.initBottomBar$lambda$3(HomeActivity.this, menuItem);
                return initBottomBar$lambda$3;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initBottomBar$lambda$3(HomeActivity this$0, MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        int itemId = menuItem.getItemId();
        if (itemId == R.id.navigation_bottom_active_tag) {
            this$0.safeNav(R.id.nav_trips);
            return true;
        }
        if (itemId != R.id.navigation_bottom_store) {
            return true;
        }
        if (this$0.userHaveTags) {
            this$0.safeNav(R.id.nav_tags);
            return true;
        }
        this$0.safeNav(R.id.action_global_to_activeNewTagFragment);
        return true;
    }

    private final void initBubbleChat() {
        ActivityHomeBinding activityHomeBinding = this.binding;
        if (activityHomeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHomeBinding = null;
        }
        activityHomeBinding.appBarHome.bubbleChat.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.activities.HomeActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeActivity.initBubbleChat$lambda$4(HomeActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initBubbleChat$lambda$4(HomeActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Freshchat.showConversations(this$0);
    }

    private final void hideTextsToolBar() {
        ActivityHomeBinding activityHomeBinding = this.binding;
        ActivityHomeBinding activityHomeBinding2 = null;
        if (activityHomeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHomeBinding = null;
        }
        activityHomeBinding.appBarHome.txtValueAccountFirstname.setVisibility(8);
        ActivityHomeBinding activityHomeBinding3 = this.binding;
        if (activityHomeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityHomeBinding2 = activityHomeBinding3;
        }
        activityHomeBinding2.appBarHome.txtLabelAccount.setVisibility(8);
    }

    private final void hideBottomBar() {
        ActivityHomeBinding activityHomeBinding = this.binding;
        ActivityHomeBinding activityHomeBinding2 = null;
        if (activityHomeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHomeBinding = null;
        }
        activityHomeBinding.appBarHome.bottomAppBar.setVisibility(8);
        ActivityHomeBinding activityHomeBinding3 = this.binding;
        if (activityHomeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHomeBinding3 = null;
        }
        activityHomeBinding3.appBarHome.bottomNavView.setVisibility(8);
        ActivityHomeBinding activityHomeBinding4 = this.binding;
        if (activityHomeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHomeBinding4 = null;
        }
        activityHomeBinding4.appBarHome.fab.setVisibility(8);
        ActivityHomeBinding activityHomeBinding5 = this.binding;
        if (activityHomeBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityHomeBinding2 = activityHomeBinding5;
        }
        activityHomeBinding2.appBarHome.fab.setEnabled(false);
    }

    private final void hideBubbleChat() {
        ActivityHomeBinding activityHomeBinding = this.binding;
        if (activityHomeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHomeBinding = null;
        }
        activityHomeBinding.appBarHome.bubbleChat.setVisibility(8);
    }

    private final void showBottomBar() {
        ActivityHomeBinding activityHomeBinding = this.binding;
        ActivityHomeBinding activityHomeBinding2 = null;
        if (activityHomeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHomeBinding = null;
        }
        activityHomeBinding.appBarHome.bottomAppBar.setVisibility(0);
        ActivityHomeBinding activityHomeBinding3 = this.binding;
        if (activityHomeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHomeBinding3 = null;
        }
        activityHomeBinding3.appBarHome.bottomNavView.setVisibility(0);
        ActivityHomeBinding activityHomeBinding4 = this.binding;
        if (activityHomeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHomeBinding4 = null;
        }
        activityHomeBinding4.appBarHome.bottomNavView.setBackground(AppCompatResources.getDrawable(this, R.drawable.md_transparent));
        ActivityHomeBinding activityHomeBinding5 = this.binding;
        if (activityHomeBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHomeBinding5 = null;
        }
        activityHomeBinding5.appBarHome.fab.setVisibility(0);
        ActivityHomeBinding activityHomeBinding6 = this.binding;
        if (activityHomeBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHomeBinding6 = null;
        }
        activityHomeBinding6.appBarHome.fab.setEnabled(true);
        ActivityHomeBinding activityHomeBinding7 = this.binding;
        if (activityHomeBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityHomeBinding2 = activityHomeBinding7;
        }
        activityHomeBinding2.appBarHome.fab.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.activities.HomeActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeActivity.showBottomBar$lambda$5(HomeActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showBottomBar$lambda$5(HomeActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(R.id.action_global_nav_to_payment_methods_fragment);
    }

    private final void showBubbleChat() {
        ActivityHomeBinding activityHomeBinding = this.binding;
        if (activityHomeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHomeBinding = null;
        }
        activityHomeBinding.appBarHome.bubbleChat.setVisibility(0);
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        NavController findNavController = ActivityKt.findNavController(this, R.id.nav_host_fragment_content_home);
        AppBarConfiguration appBarConfiguration = this.appBarConfiguration;
        if (appBarConfiguration == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appBarConfiguration");
            appBarConfiguration = null;
        }
        return NavControllerKt.navigateUp(findNavController, appBarConfiguration) || super.onSupportNavigateUp();
    }

    private final void safeNav(int direction) {
        try {
            getNavController().navigate(direction);
        } catch (Exception unused) {
        }
    }
}
