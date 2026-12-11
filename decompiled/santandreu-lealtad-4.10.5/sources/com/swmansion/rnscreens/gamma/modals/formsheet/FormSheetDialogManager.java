package com.swmansion.rnscreens.gamma.modals.formsheet;

import android.content.Context;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.R;
import com.swmansion.rnscreens.gamma.modals.dimmingview.DimmingViewManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FormSheetDialogManager.kt */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\b\u0004\u0018\u0000 +2\u00020\u0001:\u0001+B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010!\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\fH\u0000¢\u0006\u0002\b#J\u0016\u0010$\u001a\u00020%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'H\u0002J\r\u0010)\u001a\u00020\bH\u0000¢\u0006\u0002\b*R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\u00020\u001e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006,"}, d2 = {"Lcom/swmansion/rnscreens/gamma/modals/formsheet/FormSheetDialogManager;", "", "context", "Landroid/content/Context;", "contentView", "Landroid/view/View;", "onDismissRequest", "Lkotlin/Function0;", "", "<init>", "(Landroid/content/Context;Landroid/view/View;Lkotlin/jvm/functions/Function0;)V", "formSheetConfig", "Lcom/swmansion/rnscreens/gamma/modals/formsheet/FormSheetConfig;", "themedContext", "Landroid/view/ContextThemeWrapper;", "container", "Lcom/swmansion/rnscreens/gamma/modals/formsheet/FormSheetContainer;", "dialog", "Lcom/swmansion/rnscreens/gamma/modals/formsheet/FormSheetDialog;", "bottomSheetView", "Landroid/widget/FrameLayout;", "behaviorController", "Lcom/swmansion/rnscreens/gamma/modals/formsheet/FormSheetBehaviorController;", "dimmingManager", "Lcom/swmansion/rnscreens/gamma/modals/dimmingview/DimmingViewManager;", "dimensionsCoordinator", "Lcom/swmansion/rnscreens/gamma/modals/formsheet/FormSheetDimensionsCoordinator;", "presentationManager", "Lcom/swmansion/rnscreens/gamma/modals/formsheet/FormSheetPresentationManager;", "contentSizeChangeDelegate", "Lcom/swmansion/rnscreens/gamma/modals/formsheet/FormSheetContentSizeChangeDelegate;", "getContentSizeChangeDelegate$react_native_screens_release", "()Lcom/swmansion/rnscreens/gamma/modals/formsheet/FormSheetContentSizeChangeDelegate;", "applyConfig", "newConfig", "applyConfig$react_native_screens_release", "resolveDetents", "Lcom/swmansion/rnscreens/gamma/modals/formsheet/FormSheetDetents;", "rawDetents", "", "", "destroy", "destroy$react_native_screens_release", "Companion", "react-native-screens_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class FormSheetDialogManager {
    private static final double LARGE_DETENT_FRACTION = 1.0d;
    private final FormSheetBehaviorController behaviorController;
    private final FrameLayout bottomSheetView;
    private final FormSheetContainer container;
    private final View contentView;
    private final FormSheetDialog dialog;
    private final FormSheetDimensionsCoordinator dimensionsCoordinator;
    private final DimmingViewManager dimmingManager;
    private FormSheetConfig formSheetConfig;
    private final Function0<Unit> onDismissRequest;
    private final FormSheetPresentationManager presentationManager;
    private final ContextThemeWrapper themedContext;

    public FormSheetDialogManager(Context context, View contentView, Function0<Unit> onDismissRequest) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Intrinsics.checkNotNullParameter(onDismissRequest, "onDismissRequest");
        this.contentView = contentView;
        this.onDismissRequest = onDismissRequest;
        this.formSheetConfig = new FormSheetConfig(false, null, false, 7, null);
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, R.style.Theme_Material3_DayNight_NoActionBar);
        this.themedContext = contextThemeWrapper;
        FormSheetContainer formSheetContainer = new FormSheetContainer(contextThemeWrapper, contentView);
        this.container = formSheetContainer;
        FormSheetDialog formSheetDialog = new FormSheetDialog(contextThemeWrapper);
        formSheetDialog.setContentView(formSheetContainer);
        formSheetDialog.setCanceledOnTouchOutside(false);
        this.dialog = formSheetDialog;
        FrameLayout frameLayout = (FrameLayout) formSheetDialog.findViewById(R.id.design_bottom_sheet);
        this.bottomSheetView = frameLayout;
        FormSheetBehaviorController formSheetBehaviorController = frameLayout != null ? new FormSheetBehaviorController(frameLayout) : null;
        this.behaviorController = formSheetBehaviorController;
        DimmingViewManager dimmingViewManager = new DimmingViewManager(context, formSheetDialog);
        this.dimmingManager = dimmingViewManager;
        FormSheetDimensionsCoordinator formSheetDimensionsCoordinator = new FormSheetDimensionsCoordinator(formSheetDialog, formSheetContainer, frameLayout, formSheetBehaviorController);
        this.dimensionsCoordinator = formSheetDimensionsCoordinator;
        FormSheetPresentationManager formSheetPresentationManager = new FormSheetPresentationManager(formSheetDialog, frameLayout, dimmingViewManager, onDismissRequest);
        this.presentationManager = formSheetPresentationManager;
        formSheetPresentationManager.setup$react_native_screens_release();
        formSheetDimensionsCoordinator.setup$react_native_screens_release();
    }

    public final FormSheetContentSizeChangeDelegate getContentSizeChangeDelegate$react_native_screens_release() {
        return this.dimensionsCoordinator;
    }

    public final void applyConfig$react_native_screens_release(FormSheetConfig newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        FormSheetConfig formSheetConfig = this.formSheetConfig;
        this.formSheetConfig = newConfig;
        boolean z = !formSheetConfig.isOpen() && newConfig.isOpen();
        if (!Intrinsics.areEqual(formSheetConfig.getDetents(), newConfig.getDetents()) || z) {
            this.dimensionsCoordinator.updateFormSheetDimensions$react_native_screens_release(resolveDetents(newConfig.getDetents()));
        }
        if (formSheetConfig.getPrefersGrabberVisible() != newConfig.getPrefersGrabberVisible()) {
            this.container.setGrabberVisible$react_native_screens_release(newConfig.getPrefersGrabberVisible());
        }
        if (formSheetConfig.isOpen() != newConfig.isOpen()) {
            this.presentationManager.updatePresentationState$react_native_screens_release(newConfig.isOpen());
        }
    }

    private final FormSheetDetents resolveDetents(List<Double> rawDetents) {
        boolean isEmpty = rawDetents.isEmpty();
        Double valueOf = Double.valueOf(1.0d);
        if (isEmpty) {
            return new FormSheetDetents(CollectionsKt.listOf(valueOf));
        }
        try {
            return new FormSheetDetents(rawDetents);
        } catch (IllegalArgumentException e) {
            Log.e("[RNScreens]", "Invalid FormSheet detents: " + rawDetents + ". Falling back to large detent.", e);
            return new FormSheetDetents(CollectionsKt.listOf(valueOf));
        }
    }

    public final void destroy$react_native_screens_release() {
        this.presentationManager.destroy$react_native_screens_release();
        this.dimensionsCoordinator.destroy$react_native_screens_release();
        this.dialog.dismiss();
    }
}
