package com.swmansion.rnscreens.gamma.modals.formsheet;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.react.uimanager.PointerEvents;
import com.facebook.react.uimanager.ReactPointerEventsView;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewProps;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.swmansion.rnscreens.gamma.common.ShadowStateProxy;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FormSheetHost.kt */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010.\u001a\u00020/H\u0000¢\u0006\u0002\b0J\u001d\u00101\u001a\u00020/2\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u000205H\u0000¢\u0006\u0002\b6J\u0015\u00107\u001a\u00020/2\u0006\u00102\u001a\u000203H\u0000¢\u0006\u0002\b8J\u0015\u00109\u001a\u00020/2\u0006\u00104\u001a\u000205H\u0000¢\u0006\u0002\b:J\r\u0010;\u001a\u00020/H\u0000¢\u0006\u0002\b<J\r\u0010=\u001a\u000205H\u0000¢\u0006\u0002\b>J\u0017\u0010?\u001a\u0004\u0018\u0001032\u0006\u00104\u001a\u000205H\u0000¢\u0006\u0002\b@J0\u0010E\u001a\u00020/2\u0006\u0010F\u001a\u00020\u001b2\u0006\u0010G\u001a\u0002052\u0006\u0010H\u001a\u0002052\u0006\u0010I\u001a\u0002052\u0006\u0010J\u001a\u000205H\u0014J\r\u0010K\u001a\u00020/H\u0000¢\u0006\u0002\bLJ\r\u0010M\u001a\u00020/H\u0000¢\u0006\u0002\bNJ\u001d\u0010O\u001a\u00020/2\u0006\u0010P\u001a\u0002052\u0006\u0010Q\u001a\u000205H\u0000¢\u0006\u0002\bRJ\b\u0010S\u001a\u00020/H\u0002J\r\u0010T\u001a\u00020/H\u0000¢\u0006\u0002\bUR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R/\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f8@@@X\u0080\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013*\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0014\u001a\u00020\u0015X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u001bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020\u001bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR \u0010#\u001a\b\u0012\u0004\u0012\u00020%0$X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u000e\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010A\u001a\u00020BX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010D¨\u0006V"}, d2 = {"Lcom/swmansion/rnscreens/gamma/modals/formsheet/FormSheetHost;", "Landroid/view/ViewGroup;", "Lcom/facebook/react/uimanager/ReactPointerEventsView;", "reactContext", "Lcom/facebook/react/uimanager/ThemedReactContext;", "<init>", "(Lcom/facebook/react/uimanager/ThemedReactContext;)V", "getReactContext", "()Lcom/facebook/react/uimanager/ThemedReactContext;", "shadowStateProxy", "Lcom/swmansion/rnscreens/gamma/common/ShadowStateProxy;", "<set-?>", "Lcom/facebook/react/uimanager/StateWrapper;", "stateWrapper", "getStateWrapper$react_native_screens_release$delegate", "(Lcom/swmansion/rnscreens/gamma/modals/formsheet/FormSheetHost;)Ljava/lang/Object;", "getStateWrapper$react_native_screens_release", "()Lcom/facebook/react/uimanager/StateWrapper;", "setStateWrapper$react_native_screens_release", "(Lcom/facebook/react/uimanager/StateWrapper;)V", "eventEmitter", "Lcom/swmansion/rnscreens/gamma/modals/formsheet/FormSheetHostEventEmitter;", "getEventEmitter$react_native_screens_release", "()Lcom/swmansion/rnscreens/gamma/modals/formsheet/FormSheetHostEventEmitter;", "setEventEmitter$react_native_screens_release", "(Lcom/swmansion/rnscreens/gamma/modals/formsheet/FormSheetHostEventEmitter;)V", "isOpen", "", "isOpen$react_native_screens_release", "()Z", "setOpen$react_native_screens_release", "(Z)V", "prefersGrabberVisible", "getPrefersGrabberVisible$react_native_screens_release", "setPrefersGrabberVisible$react_native_screens_release", "detents", "", "", "getDetents$react_native_screens_release", "()Ljava/util/List;", "setDetents$react_native_screens_release", "(Ljava/util/List;)V", "sheetContentView", "Lcom/swmansion/rnscreens/gamma/modals/formsheet/FormSheetContentView;", "dialogManager", "Lcom/swmansion/rnscreens/gamma/modals/formsheet/FormSheetDialogManager;", FormSheetNativeDismissEvent.EVENT_REGISTRATION_NAME, "", "onNativeDismiss$react_native_screens_release", "mountReactSubviewAt", "child", "Landroid/view/View;", FirebaseAnalytics.Param.INDEX, "", "mountReactSubviewAt$react_native_screens_release", "unmountReactSubview", "unmountReactSubview$react_native_screens_release", "unmountReactSubviewAt", "unmountReactSubviewAt$react_native_screens_release", "unmountAllReactSubviews", "unmountAllReactSubviews$react_native_screens_release", "getReactSubviewCount", "getReactSubviewCount$react_native_screens_release", "getReactSubviewAt", "getReactSubviewAt$react_native_screens_release", ViewProps.POINTER_EVENTS, "Lcom/facebook/react/uimanager/PointerEvents;", "getPointerEvents", "()Lcom/facebook/react/uimanager/PointerEvents;", "onLayout", "changed", CmcdData.STREAM_TYPE_LIVE, "t", "r", "b", "onViewManagerAddEventEmitters", "onViewManagerAddEventEmitters$react_native_screens_release", "onAfterUpdateTransaction", "onAfterUpdateTransaction$react_native_screens_release", "updateStateIfNeeded", "width", "height", "updateStateIfNeeded$react_native_screens_release", "flushPendingStateUpdates", "destroy", "destroy$react_native_screens_release", "react-native-screens_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class FormSheetHost extends ViewGroup implements ReactPointerEventsView {
    private List<Double> detents;
    private final FormSheetDialogManager dialogManager;
    public FormSheetHostEventEmitter eventEmitter;
    private boolean isOpen;
    private final PointerEvents pointerEvents;
    private boolean prefersGrabberVisible;
    private final ThemedReactContext reactContext;
    private final ShadowStateProxy shadowStateProxy;
    private final FormSheetContentView sheetContentView;

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l, int t, int r, int b) {
    }

    public final ThemedReactContext getReactContext() {
        return this.reactContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormSheetHost(ThemedReactContext reactContext) {
        super(reactContext);
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        this.reactContext = reactContext;
        this.shadowStateProxy = new ShadowStateProxy(false, 1, null);
        this.detents = CollectionsKt.emptyList();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        FormSheetContentView formSheetContentView = new FormSheetContentView(context, new Function2() { // from class: com.swmansion.rnscreens.gamma.modals.formsheet.FormSheetHost$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit sheetContentView$lambda$0;
                sheetContentView$lambda$0 = FormSheetHost.sheetContentView$lambda$0(FormSheetHost.this, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                return sheetContentView$lambda$0;
            }
        });
        this.sheetContentView = formSheetContentView;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        FormSheetDialogManager formSheetDialogManager = new FormSheetDialogManager(context2, formSheetContentView, new FormSheetHost$dialogManager$1(this));
        this.dialogManager = formSheetDialogManager;
        formSheetContentView.setContentSizeChangeDelegate$react_native_screens_release(formSheetDialogManager.getContentSizeChangeDelegate$react_native_screens_release());
        this.pointerEvents = PointerEvents.NONE;
    }

    public final StateWrapper getStateWrapper$react_native_screens_release() {
        return this.shadowStateProxy.getStateWrapper();
    }

    public final void setStateWrapper$react_native_screens_release(StateWrapper stateWrapper) {
        this.shadowStateProxy.setStateWrapper$react_native_screens_release(stateWrapper);
    }

    public final FormSheetHostEventEmitter getEventEmitter$react_native_screens_release() {
        FormSheetHostEventEmitter formSheetHostEventEmitter = this.eventEmitter;
        if (formSheetHostEventEmitter != null) {
            return formSheetHostEventEmitter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eventEmitter");
        return null;
    }

    public final void setEventEmitter$react_native_screens_release(FormSheetHostEventEmitter formSheetHostEventEmitter) {
        Intrinsics.checkNotNullParameter(formSheetHostEventEmitter, "<set-?>");
        this.eventEmitter = formSheetHostEventEmitter;
    }

    /* renamed from: isOpen$react_native_screens_release, reason: from getter */
    public final boolean getIsOpen() {
        return this.isOpen;
    }

    public final void setOpen$react_native_screens_release(boolean z) {
        this.isOpen = z;
    }

    /* renamed from: getPrefersGrabberVisible$react_native_screens_release, reason: from getter */
    public final boolean getPrefersGrabberVisible() {
        return this.prefersGrabberVisible;
    }

    public final void setPrefersGrabberVisible$react_native_screens_release(boolean z) {
        this.prefersGrabberVisible = z;
    }

    public final List<Double> getDetents$react_native_screens_release() {
        return this.detents;
    }

    public final void setDetents$react_native_screens_release(List<Double> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.detents = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sheetContentView$lambda$0(FormSheetHost formSheetHost, int i, int i2) {
        formSheetHost.updateStateIfNeeded$react_native_screens_release(i, i2);
        return Unit.INSTANCE;
    }

    public final void onNativeDismiss$react_native_screens_release() {
        getEventEmitter$react_native_screens_release().emitOnNativeDismissEvent();
    }

    public final void mountReactSubviewAt$react_native_screens_release(View child, int index) {
        Intrinsics.checkNotNullParameter(child, "child");
        this.sheetContentView.addView(child, index);
    }

    public final void unmountReactSubview$react_native_screens_release(View child) {
        Intrinsics.checkNotNullParameter(child, "child");
        this.sheetContentView.removeView(child);
    }

    public final void unmountReactSubviewAt$react_native_screens_release(int index) {
        this.sheetContentView.removeViewAt(index);
    }

    public final void unmountAllReactSubviews$react_native_screens_release() {
        this.sheetContentView.removeAllViews();
    }

    public final int getReactSubviewCount$react_native_screens_release() {
        return this.sheetContentView.getChildCount();
    }

    public final View getReactSubviewAt$react_native_screens_release(int index) {
        return this.sheetContentView.getChildAt(index);
    }

    @Override // com.facebook.react.uimanager.ReactPointerEventsView
    public PointerEvents getPointerEvents() {
        return this.pointerEvents;
    }

    public final void onViewManagerAddEventEmitters$react_native_screens_release() {
        if (getId() == -1) {
            throw new IllegalStateException("[RNScreens] FormSheetHost must have its tag set when registering event emitters".toString());
        }
        setEventEmitter$react_native_screens_release(new FormSheetHostEventEmitter(this.reactContext, getId()));
    }

    public final void onAfterUpdateTransaction$react_native_screens_release() {
        this.dialogManager.applyConfig$react_native_screens_release(new FormSheetConfig(this.isOpen, this.detents, this.prefersGrabberVisible));
    }

    public final void updateStateIfNeeded$react_native_screens_release(int width, int height) {
        ShadowStateProxy.updateStateIfNeeded$default(this.shadowStateProxy, getResources().getDisplayMetrics().density, Integer.valueOf(width), Integer.valueOf(height), null, null, 24, null);
        flushPendingStateUpdates();
    }

    private final void flushPendingStateUpdates() {
        getEventEmitter$react_native_screens_release().emitOnSyncFlushEvent();
    }

    public final void destroy$react_native_screens_release() {
        this.dialogManager.destroy$react_native_screens_release();
    }
}
