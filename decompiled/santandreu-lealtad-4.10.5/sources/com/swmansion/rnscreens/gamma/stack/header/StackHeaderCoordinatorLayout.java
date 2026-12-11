package com.swmansion.rnscreens.gamma.stack.header;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.OnBackPressedDispatcherOwner;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.facebook.react.bridge.ReactContext;
import com.google.android.material.R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.onesignal.core.internal.config.ConfigModelStoreKt;
import com.swmansion.rnscreens.gamma.stack.header.config.OnHeaderConfigurationAttachListener;
import com.swmansion.rnscreens.gamma.stack.header.config.StackHeaderConfigurationObserver;
import com.swmansion.rnscreens.gamma.stack.header.config.StackHeaderConfigurationProviding;
import com.swmansion.rnscreens.gamma.stack.header.config.StackHeaderDelegate;
import com.swmansion.rnscreens.gamma.stack.header.config.StackHeaderInvalidationFlags;
import com.swmansion.rnscreens.gamma.stack.header.subview.StackHeaderSubviewProviding;
import com.swmansion.rnscreens.gamma.stack.header.toolbar.StackHeaderToolbarMenuElementOptions;
import com.swmansion.rnscreens.gamma.stack.header.toolbar.StackHeaderToolbarMenuGroupMetadata;
import com.swmansion.rnscreens.gamma.stack.screen.StackScreen;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StackHeaderCoordinatorLayout.kt */
@Metadata(d1 = {"\u0000\u009d\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0017\b\u0001\u0018\u0000 L2\u00020\u0001:\u0001LB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000fH\u0002J\u0010\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010 \u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010!\u001a\u00020\u0013H\u0002J\u0018\u0010\"\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\rH\u0002J\u0018\u0010$\u001a\u00020\u00132\u0006\u0010%\u001a\u00020&2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u00104\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\rH\u0002J)\u00105\u001a\u00020\u00132\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u00020.2\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0002\u0010:J\u001e\u0010;\u001a\b\u0012\u0004\u0012\u00020.0<2\u0006\u00106\u001a\u0002072\u0006\u0010=\u001a\u00020.H\u0002J\b\u0010>\u001a\u00020\u0013H\u0002J\b\u0010?\u001a\u00020\u0013H\u0002J\r\u0010@\u001a\u00020\u0013H\u0000¢\u0006\u0002\bAJ\r\u0010B\u001a\u00020\u0013H\u0000¢\u0006\u0002\bCJ\r\u0010J\u001a\u00020\u0013H\u0000¢\u0006\u0002\bKR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010,\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020/0-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00102\u001a\b\u0012\u0004\u0012\u00020\u001303X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010D\u001a\u00020EX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010G\"\u0004\bH\u0010I¨\u0006M"}, d2 = {"Lcom/swmansion/rnscreens/gamma/stack/header/StackHeaderCoordinatorLayout;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "context", "Landroid/content/Context;", "stackScreen", "Lcom/swmansion/rnscreens/gamma/stack/screen/StackScreen;", "canNavigateBack", "", "<init>", "(Landroid/content/Context;Lcom/swmansion/rnscreens/gamma/stack/screen/StackScreen;Z)V", "getStackScreen$react_native_screens_release", "()Lcom/swmansion/rnscreens/gamma/stack/screen/StackScreen;", "currentProvider", "Lcom/swmansion/rnscreens/gamma/stack/header/config/StackHeaderConfigurationProviding;", "currentDelegate", "Lcom/swmansion/rnscreens/gamma/stack/header/config/StackHeaderDelegate;", "onHeaderConfigAttached", "Lcom/swmansion/rnscreens/gamma/stack/header/config/OnHeaderConfigurationAttachListener;", "handleHeaderConfigAttach", "", "provider", "delegate", "configObserver", "com/swmansion/rnscreens/gamma/stack/header/StackHeaderCoordinatorLayout$configObserver$1", "Lcom/swmansion/rnscreens/gamma/stack/header/StackHeaderCoordinatorLayout$configObserver$1;", "appBarOffsetListener", "Lcom/google/android/material/appbar/AppBarLayout$OnOffsetChangedListener;", "appBarLayoutChangeListener", "Landroid/view/View$OnLayoutChangeListener;", "attachAppBarListeners", "appBar", "Lcom/swmansion/rnscreens/gamma/stack/header/StackHeaderAppBarLayout;", "detachAppBarListeners", "onMaybeHeaderLayoutChanged", "updateSubviewOffsets", ConfigModelStoreKt.CONFIG_NAME_SPACE, "updateSubviewOffset", "subview", "Lcom/swmansion/rnscreens/gamma/stack/header/subview/StackHeaderSubviewProviding;", "wrappedContext", "Landroidx/appcompat/view/ContextThemeWrapper;", "applicator", "Lcom/swmansion/rnscreens/gamma/stack/header/StackHeaderApplicator;", "appBarLayout", "toolbarMenuForwardIdMap", "", "", "", "toolbarMenuGroupMetadata", "Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarMenuGroupMetadata;", "onNavigationIconClick", "Lkotlin/Function0;", "processUpdate", "handleGroupItemStateChange", "toolbar", "Lcom/google/android/material/appbar/MaterialToolbar;", "itemId", "explicitCheckedValue", "(Lcom/google/android/material/appbar/MaterialToolbar;Ljava/lang/String;Ljava/lang/Boolean;)V", "collectSelectedIds", "", "groupId", "resetHeader", "removeHeader", "setContentBehavior", "setContentBehavior$react_native_screens_release", "removeContentBehavior", "removeContentBehavior$react_native_screens_release", "stackScreenWrapper", "Landroid/widget/FrameLayout;", "getStackScreenWrapper$react_native_screens_release", "()Landroid/widget/FrameLayout;", "setStackScreenWrapper$react_native_screens_release", "(Landroid/widget/FrameLayout;)V", "tearDown", "tearDown$react_native_screens_release", "Companion", "react-native-screens_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class StackHeaderCoordinatorLayout extends CoordinatorLayout {
    private static final String TAG = "StackHeaderCoordinatorLayout";
    private StackHeaderAppBarLayout appBarLayout;
    private final View.OnLayoutChangeListener appBarLayoutChangeListener;
    private final AppBarLayout.OnOffsetChangedListener appBarOffsetListener;
    private final StackHeaderApplicator applicator;
    private final boolean canNavigateBack;
    private final StackHeaderCoordinatorLayout$configObserver$1 configObserver;
    private StackHeaderDelegate currentDelegate;
    private StackHeaderConfigurationProviding currentProvider;
    private final OnHeaderConfigurationAttachListener onHeaderConfigAttached;
    private final Function0<Unit> onNavigationIconClick;
    private final StackScreen stackScreen;
    private FrameLayout stackScreenWrapper;
    private Map<String, Integer> toolbarMenuForwardIdMap;
    private StackHeaderToolbarMenuGroupMetadata toolbarMenuGroupMetadata;
    private final ContextThemeWrapper wrappedContext;

    /* renamed from: getStackScreen$react_native_screens_release, reason: from getter */
    public final StackScreen getStackScreen() {
        return this.stackScreen;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.swmansion.rnscreens.gamma.stack.header.StackHeaderCoordinatorLayout$configObserver$1] */
    public StackHeaderCoordinatorLayout(Context context, StackScreen stackScreen, boolean z) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stackScreen, "stackScreen");
        this.stackScreen = stackScreen;
        this.canNavigateBack = z;
        OnHeaderConfigurationAttachListener onHeaderConfigurationAttachListener = new OnHeaderConfigurationAttachListener() { // from class: com.swmansion.rnscreens.gamma.stack.header.StackHeaderCoordinatorLayout$$ExternalSyntheticLambda2
            @Override // com.swmansion.rnscreens.gamma.stack.header.config.OnHeaderConfigurationAttachListener
            public final void onHeaderConfigAttached(StackHeaderConfigurationProviding stackHeaderConfigurationProviding, StackHeaderDelegate stackHeaderDelegate) {
                StackHeaderCoordinatorLayout.this.handleHeaderConfigAttach(stackHeaderConfigurationProviding, stackHeaderDelegate);
            }
        };
        this.onHeaderConfigAttached = onHeaderConfigurationAttachListener;
        this.configObserver = new StackHeaderConfigurationObserver() { // from class: com.swmansion.rnscreens.gamma.stack.header.StackHeaderCoordinatorLayout$configObserver$1
            @Override // com.swmansion.rnscreens.gamma.stack.header.config.StackHeaderConfigurationObserver
            public void onConfigChanged(StackHeaderConfigurationProviding config) {
                Intrinsics.checkNotNullParameter(config, "config");
                StackHeaderCoordinatorLayout.this.processUpdate(config);
            }

            @Override // com.swmansion.rnscreens.gamma.stack.header.config.StackHeaderConfigurationObserver
            public void onMenuElementUpdated(String id, StackHeaderToolbarMenuElementOptions options) {
                StackHeaderAppBarLayout stackHeaderAppBarLayout;
                MaterialToolbar toolbar;
                StackHeaderApplicator stackHeaderApplicator;
                Map<String, Integer> map;
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(options, "options");
                stackHeaderAppBarLayout = StackHeaderCoordinatorLayout.this.appBarLayout;
                if (stackHeaderAppBarLayout == null || (toolbar = stackHeaderAppBarLayout.getToolbar()) == null) {
                    return;
                }
                stackHeaderApplicator = StackHeaderCoordinatorLayout.this.applicator;
                map = StackHeaderCoordinatorLayout.this.toolbarMenuForwardIdMap;
                stackHeaderApplicator.updateToolbarMenuElement(toolbar, map, id, options);
                if (options.getChecked() != null) {
                    StackHeaderCoordinatorLayout.this.handleGroupItemStateChange(toolbar, id, options.getChecked());
                }
            }
        };
        this.appBarOffsetListener = new AppBarLayout.OnOffsetChangedListener() { // from class: com.swmansion.rnscreens.gamma.stack.header.StackHeaderCoordinatorLayout$$ExternalSyntheticLambda3
            @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
            public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
                StackHeaderCoordinatorLayout.this.onMaybeHeaderLayoutChanged();
            }
        };
        this.appBarLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: com.swmansion.rnscreens.gamma.stack.header.StackHeaderCoordinatorLayout$$ExternalSyntheticLambda4
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                StackHeaderCoordinatorLayout.this.onMaybeHeaderLayoutChanged();
            }
        };
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, R.style.Theme_Material3_DayNight_NoActionBar);
        this.wrappedContext = contextThemeWrapper;
        this.applicator = new StackHeaderApplicator(contextThemeWrapper);
        this.toolbarMenuForwardIdMap = MapsKt.emptyMap();
        this.toolbarMenuGroupMetadata = StackHeaderToolbarMenuGroupMetadata.INSTANCE.getEMPTY();
        this.onNavigationIconClick = new Function0() { // from class: com.swmansion.rnscreens.gamma.stack.header.StackHeaderCoordinatorLayout$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit onNavigationIconClick$lambda$7;
                onNavigationIconClick$lambda$7 = StackHeaderCoordinatorLayout.onNavigationIconClick$lambda$7(StackHeaderCoordinatorLayout.this);
                return onNavigationIconClick$lambda$7;
            }
        };
        setTransitionGroup(true);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(stackScreen);
        this.stackScreenWrapper = frameLayout;
        addView(frameLayout, new CoordinatorLayout.LayoutParams(-1, -1));
        stackScreen.registerHeaderConfigAttachListener$react_native_screens_release(onHeaderConfigurationAttachListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleHeaderConfigAttach(StackHeaderConfigurationProviding provider, StackHeaderDelegate delegate) {
        StackHeaderConfigurationProviding stackHeaderConfigurationProviding = this.currentProvider;
        if (stackHeaderConfigurationProviding != null) {
            stackHeaderConfigurationProviding.setConfigurationObserver(null);
        }
        this.currentProvider = provider;
        this.currentDelegate = delegate;
        if (provider != null) {
            provider.setConfigurationObserver(this.configObserver);
            processUpdate(provider);
        } else {
            removeHeader();
        }
    }

    private final void attachAppBarListeners(StackHeaderAppBarLayout appBar) {
        appBar.addOnOffsetChangedListener(this.appBarOffsetListener);
        appBar.addOnLayoutChangeListener(this.appBarLayoutChangeListener);
    }

    private final void detachAppBarListeners(StackHeaderAppBarLayout appBar) {
        appBar.removeOnOffsetChangedListener(this.appBarOffsetListener);
        appBar.removeOnLayoutChangeListener(this.appBarLayoutChangeListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onMaybeHeaderLayoutChanged() {
        StackHeaderConfigurationProviding stackHeaderConfigurationProviding;
        StackHeaderAppBarLayout stackHeaderAppBarLayout;
        StackHeaderDelegate stackHeaderDelegate = this.currentDelegate;
        if (stackHeaderDelegate == null || (stackHeaderConfigurationProviding = this.currentProvider) == null || (stackHeaderAppBarLayout = this.appBarLayout) == null) {
            return;
        }
        stackHeaderDelegate.onHeaderFrameChanged(stackHeaderAppBarLayout.getWidth(), stackHeaderAppBarLayout.getHeight(), stackHeaderConfigurationProviding.getTransparent() ? stackHeaderAppBarLayout.getTop() : stackHeaderAppBarLayout.getTop() - stackHeaderAppBarLayout.getBottom());
        updateSubviewOffsets(stackHeaderAppBarLayout, stackHeaderConfigurationProviding);
    }

    private final void updateSubviewOffsets(StackHeaderAppBarLayout appBar, StackHeaderConfigurationProviding config) {
        StackHeaderSubviewProviding leadingSubview = config.getLeadingSubview();
        if (leadingSubview != null) {
            updateSubviewOffset(leadingSubview, appBar);
        }
        StackHeaderSubviewProviding centerSubview = config.getCenterSubview();
        if (centerSubview != null) {
            updateSubviewOffset(centerSubview, appBar);
        }
        StackHeaderSubviewProviding trailingSubview = config.getTrailingSubview();
        if (trailingSubview != null) {
            updateSubviewOffset(trailingSubview, appBar);
        }
        StackHeaderSubviewProviding backgroundSubview = config.getBackgroundSubview();
        if (backgroundSubview != null) {
            updateSubviewOffset(backgroundSubview, appBar);
        }
    }

    private final void updateSubviewOffset(StackHeaderSubviewProviding subview, StackHeaderAppBarLayout appBar) {
        View view = subview.getView();
        if (view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        appBar.getLocationInWindow(iArr);
        view.getLocationInWindow(iArr2);
        StackHeaderDelegate stackHeaderDelegate = this.currentDelegate;
        if (stackHeaderDelegate != null) {
            stackHeaderDelegate.onSubviewOriginChanged(subview.getType(), iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onNavigationIconClick$lambda$7(StackHeaderCoordinatorLayout stackHeaderCoordinatorLayout) {
        OnBackPressedDispatcher onBackPressedDispatcher;
        Context context = stackHeaderCoordinatorLayout.stackScreen.getContext();
        ReactContext reactContext = context instanceof ReactContext ? (ReactContext) context : null;
        Object currentActivity = reactContext != null ? reactContext.getCurrentActivity() : null;
        OnBackPressedDispatcherOwner onBackPressedDispatcherOwner = currentActivity instanceof OnBackPressedDispatcherOwner ? (OnBackPressedDispatcherOwner) currentActivity : null;
        if (onBackPressedDispatcherOwner != null && (onBackPressedDispatcher = onBackPressedDispatcherOwner.getOnBackPressedDispatcher()) != null) {
            onBackPressedDispatcher.onBackPressed();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processUpdate(StackHeaderConfigurationProviding provider) {
        boolean m1490getNeedsRebuildimpl = StackHeaderInvalidationFlags.m1490getNeedsRebuildimpl(provider.getInvalidationFlags());
        if (m1490getNeedsRebuildimpl) {
            resetHeader();
            if (provider.getHidden()) {
                removeContentBehavior$react_native_screens_release();
                requestLayout();
                provider.mo1481clearInvalidationFlagsgLpVZxs(StackHeaderInvalidationFlags.INSTANCE.m1497getALL2a6ZA60());
                return;
            } else {
                StackHeaderAppBarLayout rebuild = this.applicator.rebuild(this, provider);
                this.appBarLayout = rebuild;
                attachAppBarListeners(rebuild);
                provider.mo1481clearInvalidationFlagsgLpVZxs(StackHeaderInvalidationFlags.m1494or7cgdpso(StackHeaderInvalidationFlags.INSTANCE.m1502getSTRUCTURE2a6ZA60(), StackHeaderInvalidationFlags.INSTANCE.m1503getSUBVIEWS2a6ZA60()));
            }
        }
        final StackHeaderAppBarLayout stackHeaderAppBarLayout = this.appBarLayout;
        if (stackHeaderAppBarLayout != null) {
            if (m1490getNeedsRebuildimpl || StackHeaderInvalidationFlags.m1487containsAnygLpVZxs(provider.getInvalidationFlags(), StackHeaderInvalidationFlags.INSTANCE.m1504getTITLE2a6ZA60())) {
                this.applicator.applyTitle(stackHeaderAppBarLayout, provider);
                provider.mo1481clearInvalidationFlagsgLpVZxs(StackHeaderInvalidationFlags.INSTANCE.m1504getTITLE2a6ZA60());
            }
            if (m1490getNeedsRebuildimpl || StackHeaderInvalidationFlags.m1487containsAnygLpVZxs(provider.getInvalidationFlags(), StackHeaderInvalidationFlags.INSTANCE.m1499getBACK_BUTTON2a6ZA60())) {
                this.applicator.applyBackButton(stackHeaderAppBarLayout.getToolbar(), provider, this.canNavigateBack, this.onNavigationIconClick);
                provider.mo1481clearInvalidationFlagsgLpVZxs(StackHeaderInvalidationFlags.INSTANCE.m1499getBACK_BUTTON2a6ZA60());
            }
            if (m1490getNeedsRebuildimpl || StackHeaderInvalidationFlags.m1487containsAnygLpVZxs(provider.getInvalidationFlags(), StackHeaderInvalidationFlags.INSTANCE.m1501getSCROLL_FLAGS2a6ZA60())) {
                this.applicator.applyScrollFlags(stackHeaderAppBarLayout, provider);
                provider.mo1481clearInvalidationFlagsgLpVZxs(StackHeaderInvalidationFlags.INSTANCE.m1501getSCROLL_FLAGS2a6ZA60());
            }
            if (StackHeaderInvalidationFlags.m1487containsAnygLpVZxs(provider.getInvalidationFlags(), StackHeaderInvalidationFlags.INSTANCE.m1505getTOOLBAR_MENU2a6ZA60())) {
                Pair<Map<String, Integer>, Map<Integer, String>> generateToolbarMenuItemMappings = this.applicator.generateToolbarMenuItemMappings(provider.getToolbarMenu());
                Map<String, Integer> component1 = generateToolbarMenuItemMappings.component1();
                Map<Integer, String> component2 = generateToolbarMenuItemMappings.component2();
                Map<String, Integer> generateToolbarMenuGroupMappings = this.applicator.generateToolbarMenuGroupMappings(provider.getToolbarMenu());
                StackHeaderToolbarMenuGroupMetadata computeGroupMetadata = this.applicator.computeGroupMetadata(provider.getToolbarMenu());
                this.applicator.validateRadioInitialSelection(provider.getToolbarMenu());
                this.toolbarMenuForwardIdMap = component1;
                this.toolbarMenuGroupMetadata = computeGroupMetadata;
                this.applicator.rebuildToolbarMenu(stackHeaderAppBarLayout.getToolbar(), provider.getToolbarMenu(), component1, component2, generateToolbarMenuGroupMappings, provider.getToolbarMenuGroupDividerEnabled(), new Function2() { // from class: com.swmansion.rnscreens.gamma.stack.header.StackHeaderCoordinatorLayout$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit processUpdate$lambda$8;
                        processUpdate$lambda$8 = StackHeaderCoordinatorLayout.processUpdate$lambda$8(StackHeaderCoordinatorLayout.this, stackHeaderAppBarLayout, (String) obj, (MenuItem) obj2);
                        return processUpdate$lambda$8;
                    }
                });
                provider.mo1481clearInvalidationFlagsgLpVZxs(StackHeaderInvalidationFlags.INSTANCE.m1505getTOOLBAR_MENU2a6ZA60());
            }
        }
        onMaybeHeaderLayoutChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit processUpdate$lambda$8(StackHeaderCoordinatorLayout stackHeaderCoordinatorLayout, StackHeaderAppBarLayout stackHeaderAppBarLayout, String id, MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        if (menuItem.isCheckable()) {
            handleGroupItemStateChange$default(stackHeaderCoordinatorLayout, stackHeaderAppBarLayout.getToolbar(), id, null, 4, null);
        } else {
            StackHeaderDelegate stackHeaderDelegate = stackHeaderCoordinatorLayout.currentDelegate;
            if (stackHeaderDelegate != null) {
                stackHeaderDelegate.onMenuItemClicked(id);
            }
        }
        return Unit.INSTANCE;
    }

    static /* synthetic */ void handleGroupItemStateChange$default(StackHeaderCoordinatorLayout stackHeaderCoordinatorLayout, MaterialToolbar materialToolbar, String str, Boolean bool, int i, Object obj) {
        if ((i & 4) != 0) {
            bool = null;
        }
        stackHeaderCoordinatorLayout.handleGroupItemStateChange(materialToolbar, str, bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007d, code lost:
    
        if (r2.isChecked() == false) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleGroupItemStateChange(com.google.android.material.appbar.MaterialToolbar r6, java.lang.String r7, java.lang.Boolean r8) {
        /*
            r5 = this;
            com.swmansion.rnscreens.gamma.stack.header.toolbar.StackHeaderToolbarMenuGroupMetadata r0 = r5.toolbarMenuGroupMetadata
            java.util.Map r0 = r0.getItemGroupMap()
            java.lang.Object r0 = r0.get(r7)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L10
            goto L95
        L10:
            com.swmansion.rnscreens.gamma.stack.header.toolbar.StackHeaderToolbarMenuGroupMetadata r1 = r5.toolbarMenuGroupMetadata
            java.util.Map r1 = r1.getGroupSingleSelection()
            java.lang.Object r1 = r1.get(r0)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            if (r1 == 0) goto L95
            boolean r1 = r1.booleanValue()
            java.util.Map<java.lang.String, java.lang.Integer> r2 = r5.toolbarMenuForwardIdMap
            java.lang.Object r2 = r2.get(r7)
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto L95
            int r2 = r2.intValue()
            android.view.Menu r3 = r6.getMenu()
            android.view.MenuItem r2 = r3.findItem(r2)
            if (r2 != 0) goto L3b
            goto L95
        L3b:
            r3 = 0
            if (r1 == 0) goto L6d
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r3)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r4)
            if (r4 == 0) goto L6d
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r8 = "[RNScreens] Cannot uncheck item '"
            r6.<init>(r8)
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r7 = "' in single-selection group '"
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r6 = r6.append(r0)
            java.lang.String r7 = "'. Check a different item instead."
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            java.lang.String r7 = "StackHeaderCoordinatorLayout"
            android.util.Log.w(r7, r6)
            return
        L6d:
            r7 = 1
            if (r1 == 0) goto L72
        L70:
            r3 = r7
            goto L80
        L72:
            if (r8 == 0) goto L79
            boolean r3 = r8.booleanValue()
            goto L80
        L79:
            boolean r8 = r2.isChecked()
            if (r8 != 0) goto L80
            goto L70
        L80:
            boolean r7 = r2.isChecked()
            if (r7 != r3) goto L87
            goto L95
        L87:
            r2.setChecked(r3)
            java.util.List r6 = r5.collectSelectedIds(r6, r0)
            com.swmansion.rnscreens.gamma.stack.header.config.StackHeaderDelegate r7 = r5.currentDelegate
            if (r7 == 0) goto L95
            r7.onGroupSelectionChanged(r0, r6)
        L95:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swmansion.rnscreens.gamma.stack.header.StackHeaderCoordinatorLayout.handleGroupItemStateChange(com.google.android.material.appbar.MaterialToolbar, java.lang.String, java.lang.Boolean):void");
    }

    private final List<String> collectSelectedIds(MaterialToolbar toolbar, String groupId) {
        List<String> list = this.toolbarMenuGroupMetadata.getGroupMemberItems().get(groupId);
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Integer num = this.toolbarMenuForwardIdMap.get((String) obj);
            if (num != null) {
                MenuItem findItem = toolbar.getMenu().findItem(num.intValue());
                if (findItem != null && findItem.isChecked()) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    private final void resetHeader() {
        StackHeaderAppBarLayout stackHeaderAppBarLayout = this.appBarLayout;
        if (stackHeaderAppBarLayout != null) {
            detachAppBarListeners(stackHeaderAppBarLayout);
            removeView(stackHeaderAppBarLayout);
        }
        this.appBarLayout = null;
        this.toolbarMenuForwardIdMap = MapsKt.emptyMap();
        this.toolbarMenuGroupMetadata = StackHeaderToolbarMenuGroupMetadata.INSTANCE.getEMPTY();
    }

    private final void removeHeader() {
        resetHeader();
        removeContentBehavior$react_native_screens_release();
        requestLayout();
    }

    public final void setContentBehavior$react_native_screens_release() {
        ViewGroup.LayoutParams layoutParams = this.stackScreenWrapper.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        CoordinatorLayout.LayoutParams layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
        if (layoutParams2.getBehavior() == null) {
            layoutParams2.setBehavior(new StackHeaderScrollingViewBehavior(new Function2() { // from class: com.swmansion.rnscreens.gamma.stack.header.StackHeaderCoordinatorLayout$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit contentBehavior$lambda$11;
                    contentBehavior$lambda$11 = StackHeaderCoordinatorLayout.setContentBehavior$lambda$11(StackHeaderCoordinatorLayout.this, ((Integer) obj).intValue(), (View) obj2);
                    return contentBehavior$lambda$11;
                }
            }));
            this.stackScreenWrapper.setLayoutParams(layoutParams2);
            this.stackScreenWrapper.requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setContentBehavior$lambda$11(StackHeaderCoordinatorLayout stackHeaderCoordinatorLayout, int i, View view) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        stackHeaderCoordinatorLayout.stackScreen.onContentYOriginChanged$react_native_screens_release(i);
        return Unit.INSTANCE;
    }

    public final void removeContentBehavior$react_native_screens_release() {
        ViewGroup.LayoutParams layoutParams = this.stackScreenWrapper.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        CoordinatorLayout.LayoutParams layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
        if (layoutParams2.getBehavior() != null) {
            layoutParams2.setBehavior(null);
            this.stackScreenWrapper.setLayoutParams(layoutParams2);
            this.stackScreen.onContentYOriginChanged$react_native_screens_release(0);
            this.stackScreenWrapper.requestLayout();
        }
    }

    /* renamed from: getStackScreenWrapper$react_native_screens_release, reason: from getter */
    public final FrameLayout getStackScreenWrapper() {
        return this.stackScreenWrapper;
    }

    public final void setStackScreenWrapper$react_native_screens_release(FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.stackScreenWrapper = frameLayout;
    }

    public final void tearDown$react_native_screens_release() {
        removeHeader();
        this.stackScreenWrapper.removeView(this.stackScreen);
        StackHeaderConfigurationProviding stackHeaderConfigurationProviding = this.currentProvider;
        if (stackHeaderConfigurationProviding != null) {
            stackHeaderConfigurationProviding.setConfigurationObserver(null);
        }
        this.currentProvider = null;
        this.currentDelegate = null;
        this.stackScreen.clearHeaderConfigAttachListener$react_native_screens_release();
    }
}
