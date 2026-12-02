package com.easytrip.user.ui.fragments.home.notifications;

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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.easytrip.user.R;
import com.easytrip.user.cases.notifications.NotificationsViewModel;
import com.easytrip.user.cases.notifications.NotificationsViewModelFactory;
import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.core.models.notifications.NotificationsData;
import com.easytrip.user.core.models.notifications.NotificationsObject;
import com.easytrip.user.core.models.notifications.NotificationsResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentNotificationsBinding;
import com.easytrip.user.ui.adapter.NotificationsAdapter;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.easytrip.user.ui.fragments.home.notifications.listeners.IListenerNotificationsAdapter;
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

/* compiled from: NotificationsFragment.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0014\u001a\u00020\u0013H\u0002J\b\u0010\u0015\u001a\u00020\u0013H\u0002J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u000bH\u0016J\u0012\u0010\u001a\u001a\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J&\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u001a\u0010#\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u001e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000f¨\u0006%"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/notifications/NotificationsFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "Lcom/easytrip/user/ui/fragments/home/notifications/listeners/IListenerNotificationsAdapter;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentNotificationsBinding;", "currentPage", "", "lastPage", "listNotificationsAux", "", "Lcom/easytrip/user/core/models/notifications/NotificationsObject;", "notificationsViewModel", "Lcom/easytrip/user/cases/notifications/NotificationsViewModel;", "getNotificationsViewModel", "()Lcom/easytrip/user/cases/notifications/NotificationsViewModel;", "notificationsViewModel$delegate", "Lkotlin/Lazy;", "beginLoadingBehavior", "", "endLoadingBehavior", "getNotificationsOfService", "initView", "notificationsData", "Lcom/easytrip/user/core/models/notifications/NotificationsData;", "notificationsSelected", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class NotificationsFragment extends BaseFragment implements IListenerNotificationsAdapter {
    private FragmentNotificationsBinding _binding;
    private int currentPage;
    private int lastPage;
    private List<NotificationsObject> listNotificationsAux;

    /* renamed from: notificationsViewModel$delegate, reason: from kotlin metadata */
    private final Lazy notificationsViewModel;

    @Override // com.easytrip.user.ui.fragments.home.notifications.listeners.IListenerNotificationsAdapter
    public void notificationsSelected(NotificationsObject notificationsSelected) {
        Intrinsics.checkNotNullParameter(notificationsSelected, "notificationsSelected");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NotificationsViewModel getNotificationsViewModel() {
        return (NotificationsViewModel) this.notificationsViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(requireContext());
        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
        ParametersBuilder parametersBuilder = new ParametersBuilder();
        parametersBuilder.param(FirebaseAnalytics.Param.SCREEN_NAME, "Notificaciones");
        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, parametersBuilder.getZza());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_notifications, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentNotificationsBinding fragmentNotificationsBinding = (FragmentNotificationsBinding) inflate;
        this._binding = fragmentNotificationsBinding;
        if (fragmentNotificationsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentNotificationsBinding = null;
        }
        return fragmentNotificationsBinding.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentNotificationsBinding fragmentNotificationsBinding = this._binding;
        FragmentNotificationsBinding fragmentNotificationsBinding2 = null;
        if (fragmentNotificationsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentNotificationsBinding = null;
        }
        fragmentNotificationsBinding.rvNotifications.setLayoutManager(new LinearLayoutManager(requireContext()));
        FragmentNotificationsBinding fragmentNotificationsBinding3 = this._binding;
        if (fragmentNotificationsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentNotificationsBinding3 = null;
        }
        fragmentNotificationsBinding3.swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.easytrip.user.ui.fragments.home.notifications.NotificationsFragment$$ExternalSyntheticLambda0
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                NotificationsFragment.onViewCreated$lambda$1(NotificationsFragment.this);
            }
        });
        getNotificationsOfService();
        getNotificationsViewModel().getNotificationsResource().observe(getViewLifecycleOwner(), new NotificationsFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends NotificationsResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.notifications.NotificationsFragment$onViewCreated$2

            /* compiled from: NotificationsFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends NotificationsResponse>> event) {
                invoke2((Event<Resource<NotificationsResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<NotificationsResponse>> event) {
                Resource<NotificationsResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    NotificationsFragment notificationsFragment = NotificationsFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        notificationsFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        notificationsFragment.endLoadingBehavior();
                        notificationsFragment.showError(notificationsFragment.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3) {
                            return;
                        }
                        notificationsFragment.endLoadingBehavior();
                        NotificationsResponse data = contentIfNotHandled.getData();
                        if (data != null) {
                            notificationsFragment.initView(data.getData());
                        }
                    }
                }
            }
        }));
        FragmentNotificationsBinding fragmentNotificationsBinding4 = this._binding;
        if (fragmentNotificationsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentNotificationsBinding2 = fragmentNotificationsBinding4;
        }
        fragmentNotificationsBinding2.rvNotifications.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.easytrip.user.ui.fragments.home.notifications.NotificationsFragment$onViewCreated$3
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                int i;
                int i2;
                int i3;
                NotificationsViewModel notificationsViewModel;
                int i4;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                int findLastCompletelyVisibleItemPosition = ((LinearLayoutManager) layoutManager).findLastCompletelyVisibleItemPosition();
                RecyclerView.Adapter adapter = recyclerView.getAdapter();
                Intrinsics.checkNotNull(adapter != null ? Integer.valueOf(adapter.getItemCount()) : null);
                if (findLastCompletelyVisibleItemPosition >= r1.intValue() - 1) {
                    i = NotificationsFragment.this.currentPage;
                    i2 = NotificationsFragment.this.lastPage;
                    if (i != i2) {
                        NotificationsFragment notificationsFragment = NotificationsFragment.this;
                        i3 = notificationsFragment.currentPage;
                        notificationsFragment.currentPage = i3 + 1;
                        notificationsViewModel = NotificationsFragment.this.getNotificationsViewModel();
                        i4 = NotificationsFragment.this.currentPage;
                        notificationsViewModel.getNotifications(String.valueOf(i4));
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(NotificationsFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.listNotificationsAux = new ArrayList();
        this$0.getNotificationsViewModel().getNotifications("1");
    }

    private final void getNotificationsOfService() {
        this.listNotificationsAux = new ArrayList();
        getNotificationsViewModel().getNotifications("1");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initView(NotificationsData notificationsData) {
        FragmentNotificationsBinding fragmentNotificationsBinding = this._binding;
        FragmentNotificationsBinding fragmentNotificationsBinding2 = null;
        if (fragmentNotificationsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentNotificationsBinding = null;
        }
        fragmentNotificationsBinding.swipeRefreshLayout.setRefreshing(false);
        Integer currentPage = notificationsData.getCurrentPage();
        this.currentPage = currentPage != null ? currentPage.intValue() : 1;
        Integer lastPage = notificationsData.getLastPage();
        this.lastPage = lastPage != null ? lastPage.intValue() : 1;
        List<NotificationsObject> listNotifications = notificationsData.getListNotifications();
        if (listNotifications != null && !listNotifications.isEmpty()) {
            FragmentNotificationsBinding fragmentNotificationsBinding3 = this._binding;
            if (fragmentNotificationsBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentNotificationsBinding3 = null;
            }
            fragmentNotificationsBinding3.clContainerWithNotifications.setVisibility(0);
            FragmentNotificationsBinding fragmentNotificationsBinding4 = this._binding;
            if (fragmentNotificationsBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentNotificationsBinding4 = null;
            }
            fragmentNotificationsBinding4.clContainerWithOutNotifications.setVisibility(8);
            Iterator<NotificationsObject> it = notificationsData.getListNotifications().iterator();
            while (it.hasNext()) {
                this.listNotificationsAux.add(it.next());
            }
            FragmentNotificationsBinding fragmentNotificationsBinding5 = this._binding;
            if (fragmentNotificationsBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentNotificationsBinding2 = fragmentNotificationsBinding5;
            }
            RecyclerView recyclerView = fragmentNotificationsBinding2.rvNotifications;
            List<NotificationsObject> list = this.listNotificationsAux;
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            recyclerView.setAdapter(new NotificationsAdapter(list, requireContext, this));
            return;
        }
        FragmentNotificationsBinding fragmentNotificationsBinding6 = this._binding;
        if (fragmentNotificationsBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentNotificationsBinding6 = null;
        }
        fragmentNotificationsBinding6.clContainerWithNotifications.setVisibility(8);
        FragmentNotificationsBinding fragmentNotificationsBinding7 = this._binding;
        if (fragmentNotificationsBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentNotificationsBinding2 = fragmentNotificationsBinding7;
        }
        fragmentNotificationsBinding2.clContainerWithOutNotifications.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentNotificationsBinding fragmentNotificationsBinding = this._binding;
        FragmentNotificationsBinding fragmentNotificationsBinding2 = null;
        if (fragmentNotificationsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentNotificationsBinding = null;
        }
        fragmentNotificationsBinding.swipeRefreshLayout.setRefreshing(true);
        FragmentNotificationsBinding fragmentNotificationsBinding3 = this._binding;
        if (fragmentNotificationsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentNotificationsBinding2 = fragmentNotificationsBinding3;
        }
        fragmentNotificationsBinding2.clMainContainer.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentNotificationsBinding fragmentNotificationsBinding = this._binding;
        FragmentNotificationsBinding fragmentNotificationsBinding2 = null;
        if (fragmentNotificationsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentNotificationsBinding = null;
        }
        fragmentNotificationsBinding.swipeRefreshLayout.setRefreshing(false);
        FragmentNotificationsBinding fragmentNotificationsBinding3 = this._binding;
        if (fragmentNotificationsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentNotificationsBinding2 = fragmentNotificationsBinding3;
        }
        fragmentNotificationsBinding2.clMainContainer.setVisibility(0);
    }

    public NotificationsFragment() {
        final NotificationsFragment notificationsFragment = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.notifications.NotificationsFragment$notificationsViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = NotificationsFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new NotificationsViewModelFactory(new TokenManager(requireContext));
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.notifications.NotificationsFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.notifications.NotificationsFragment$special$$inlined$viewModels$default$2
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
        this.notificationsViewModel = FragmentViewModelLazyKt.createViewModelLazy(notificationsFragment, Reflection.getOrCreateKotlinClass(NotificationsViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.notifications.NotificationsFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.notifications.NotificationsFragment$special$$inlined$viewModels$default$4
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
        this.currentPage = 1;
        this.listNotificationsAux = new ArrayList();
    }
}
