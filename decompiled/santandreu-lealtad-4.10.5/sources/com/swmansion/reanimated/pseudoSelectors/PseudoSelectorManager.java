package com.swmansion.reanimated.pseudoSelectors;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.fabric.FabricUIManager;
import com.swmansion.reanimated.nativeProxy.PseudoSelectorCallback;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: PseudoSelectorManager.kt */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u000eJ \u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u000eH\u0002J \u0010#\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u000eH\u0002J \u0010$\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u000eH\u0002J \u0010%\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u000eH\u0002J \u0010&\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u000eH\u0002J\u0010\u0010'\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\rH\u0002J\u0010\u0010(\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\rH\u0002J\u0016\u0010)\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dJ \u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\r2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020.H\u0002J\u0018\u00100\u001a\u00020\u001b2\u0006\u00101\u001a\u00020\r2\u0006\u00102\u001a\u00020+H\u0002J\u0018\u00103\u001a\u00020\u001b2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020.H\u0002J\u0018\u00104\u001a\u00020+2\u0006\u0010!\u001a\u00020\r2\u0006\u0010,\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t`\nX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fj\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fj\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\r0\u0012j\b\u0012\u0004\u0012\u00020\r`\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fj\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\r0\u0016j\b\u0012\u0004\u0012\u00020\r`\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/swmansion/reanimated/pseudoSelectors/PseudoSelectorManager;", "", "fabricUIManager", "Lcom/facebook/react/fabric/FabricUIManager;", "<init>", "(Lcom/facebook/react/fabric/FabricUIManager;)V", "detachActions", "Ljava/util/HashMap;", "", "Ljava/lang/Runnable;", "Lkotlin/collections/HashMap;", "activeCallbacks", "Ljava/util/LinkedHashMap;", "Landroid/view/View;", "Lcom/swmansion/reanimated/nativeProxy/PseudoSelectorCallback;", "Lkotlin/collections/LinkedHashMap;", "deepestCallbacks", "touchListenerViews", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "hoverCallbacks", "hoveredViews", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "hoverLocationBuffer", "", "attach", "", "tag", "", "selector", "callback", "attachFocusWithin", ViewHierarchyConstants.VIEW_KEY, SDKConstants.PARAM_KEY, "attachFocus", "attachHover", "attachActive", "attachActiveDeepest", "ensureTouchListener", "maybeRemoveTouchListener", "detach", "hasDeepestDescendantAt", "", "ancestor", "rawX", "", "rawY", "fireActiveCallbacksUpTree", "source", "isActive", "updateHoverStates", "isDescendantOf", "react-native-reanimated_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class PseudoSelectorManager {
    private final LinkedHashMap<View, PseudoSelectorCallback> activeCallbacks;
    private final LinkedHashMap<View, PseudoSelectorCallback> deepestCallbacks;
    private final HashMap<String, Runnable> detachActions;
    private final FabricUIManager fabricUIManager;
    private final LinkedHashMap<View, PseudoSelectorCallback> hoverCallbacks;
    private final int[] hoverLocationBuffer;
    private final LinkedHashSet<View> hoveredViews;
    private final HashSet<View> touchListenerViews;

    public PseudoSelectorManager(FabricUIManager fabricUIManager) {
        Intrinsics.checkNotNullParameter(fabricUIManager, "fabricUIManager");
        this.fabricUIManager = fabricUIManager;
        this.detachActions = new HashMap<>();
        this.activeCallbacks = new LinkedHashMap<>();
        this.deepestCallbacks = new LinkedHashMap<>();
        this.touchListenerViews = new HashSet<>();
        this.hoverCallbacks = new LinkedHashMap<>();
        this.hoveredViews = new LinkedHashSet<>();
        this.hoverLocationBuffer = new int[2];
    }

    public final void attach(final int tag, final int selector, final PseudoSelectorCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.swmansion.reanimated.pseudoSelectors.PseudoSelectorManager$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                PseudoSelectorManager.attach$lambda$0(PseudoSelectorManager.this, tag, selector, callback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attach$lambda$0(PseudoSelectorManager pseudoSelectorManager, int i, int i2, PseudoSelectorCallback pseudoSelectorCallback) {
        View resolveView = pseudoSelectorManager.fabricUIManager.resolveView(i);
        if (resolveView == null) {
            return;
        }
        String str = i + ":" + i2;
        if (i2 == 0) {
            pseudoSelectorManager.attachFocusWithin(resolveView, str, pseudoSelectorCallback);
            return;
        }
        if (i2 == 1) {
            pseudoSelectorManager.attachFocus(resolveView, str, pseudoSelectorCallback);
            return;
        }
        if (i2 == 2) {
            pseudoSelectorManager.attachHover(resolveView, str, pseudoSelectorCallback);
        } else if (i2 == 3) {
            pseudoSelectorManager.attachActive(resolveView, str, pseudoSelectorCallback);
        } else {
            if (i2 != 4) {
                return;
            }
            pseudoSelectorManager.attachActiveDeepest(resolveView, str, pseudoSelectorCallback);
        }
    }

    private final void attachFocusWithin(final View view, String key, final PseudoSelectorCallback callback) {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final ViewTreeObserver.OnGlobalFocusChangeListener onGlobalFocusChangeListener = new ViewTreeObserver.OnGlobalFocusChangeListener() { // from class: com.swmansion.reanimated.pseudoSelectors.PseudoSelectorManager$$ExternalSyntheticLambda9
            @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
            public final void onGlobalFocusChanged(View view2, View view3) {
                PseudoSelectorManager.attachFocusWithin$lambda$1(view, booleanRef, callback, view2, view3);
            }
        };
        view.getViewTreeObserver().addOnGlobalFocusChangeListener(onGlobalFocusChangeListener);
        this.detachActions.put(key, new Runnable() { // from class: com.swmansion.reanimated.pseudoSelectors.PseudoSelectorManager$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                PseudoSelectorManager.attachFocusWithin$lambda$2(view, onGlobalFocusChangeListener);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attachFocusWithin$lambda$1(View view, Ref.BooleanRef booleanRef, PseudoSelectorCallback pseudoSelectorCallback, View view2, View view3) {
        boolean hasFocus = view.hasFocus();
        if (hasFocus && !booleanRef.element) {
            booleanRef.element = true;
            pseudoSelectorCallback.onSelectorStateChanged(true);
        } else {
            if (hasFocus || !booleanRef.element) {
                return;
            }
            booleanRef.element = false;
            pseudoSelectorCallback.onSelectorStateChanged(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attachFocusWithin$lambda$2(View view, ViewTreeObserver.OnGlobalFocusChangeListener onGlobalFocusChangeListener) {
        view.getViewTreeObserver().removeOnGlobalFocusChangeListener(onGlobalFocusChangeListener);
    }

    private final void attachFocus(final View view, String key, final PseudoSelectorCallback callback) {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final ViewTreeObserver.OnGlobalFocusChangeListener onGlobalFocusChangeListener = new ViewTreeObserver.OnGlobalFocusChangeListener() { // from class: com.swmansion.reanimated.pseudoSelectors.PseudoSelectorManager$$ExternalSyntheticLambda6
            @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
            public final void onGlobalFocusChanged(View view2, View view3) {
                PseudoSelectorManager.attachFocus$lambda$3(view, booleanRef, callback, view2, view3);
            }
        };
        view.getViewTreeObserver().addOnGlobalFocusChangeListener(onGlobalFocusChangeListener);
        this.detachActions.put(key, new Runnable() { // from class: com.swmansion.reanimated.pseudoSelectors.PseudoSelectorManager$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                PseudoSelectorManager.attachFocus$lambda$4(view, onGlobalFocusChangeListener);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attachFocus$lambda$3(View view, Ref.BooleanRef booleanRef, PseudoSelectorCallback pseudoSelectorCallback, View view2, View view3) {
        boolean areEqual = Intrinsics.areEqual(view3, view);
        if (areEqual && !booleanRef.element) {
            booleanRef.element = true;
            pseudoSelectorCallback.onSelectorStateChanged(true);
        } else {
            if (areEqual || !booleanRef.element) {
                return;
            }
            booleanRef.element = false;
            pseudoSelectorCallback.onSelectorStateChanged(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attachFocus$lambda$4(View view, ViewTreeObserver.OnGlobalFocusChangeListener onGlobalFocusChangeListener) {
        view.getViewTreeObserver().removeOnGlobalFocusChangeListener(onGlobalFocusChangeListener);
    }

    private final void attachHover(final View view, String key, final PseudoSelectorCallback callback) {
        this.hoverCallbacks.put(view, callback);
        view.setOnHoverListener(new View.OnHoverListener() { // from class: com.swmansion.reanimated.pseudoSelectors.PseudoSelectorManager$$ExternalSyntheticLambda2
            @Override // android.view.View.OnHoverListener
            public final boolean onHover(View view2, MotionEvent motionEvent) {
                boolean attachHover$lambda$5;
                attachHover$lambda$5 = PseudoSelectorManager.attachHover$lambda$5(PseudoSelectorManager.this, view2, motionEvent);
                return attachHover$lambda$5;
            }
        });
        this.detachActions.put(key, new Runnable() { // from class: com.swmansion.reanimated.pseudoSelectors.PseudoSelectorManager$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                PseudoSelectorManager.attachHover$lambda$6(PseudoSelectorManager.this, view, callback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean attachHover$lambda$5(PseudoSelectorManager pseudoSelectorManager, View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 9 && actionMasked != 10) {
            return false;
        }
        pseudoSelectorManager.updateHoverStates(motionEvent.getRawX(), motionEvent.getRawY());
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attachHover$lambda$6(PseudoSelectorManager pseudoSelectorManager, View view, PseudoSelectorCallback pseudoSelectorCallback) {
        pseudoSelectorManager.hoverCallbacks.remove(view);
        if (pseudoSelectorManager.hoveredViews.remove(view)) {
            pseudoSelectorCallback.onSelectorStateChanged(false);
        }
        view.setOnHoverListener(null);
    }

    private final void attachActive(final View view, String key, PseudoSelectorCallback callback) {
        this.activeCallbacks.put(view, callback);
        ensureTouchListener(view);
        this.detachActions.put(key, new Runnable() { // from class: com.swmansion.reanimated.pseudoSelectors.PseudoSelectorManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                PseudoSelectorManager.attachActive$lambda$7(PseudoSelectorManager.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attachActive$lambda$7(PseudoSelectorManager pseudoSelectorManager, View view) {
        pseudoSelectorManager.activeCallbacks.remove(view);
        pseudoSelectorManager.maybeRemoveTouchListener(view);
    }

    private final void attachActiveDeepest(final View view, String key, PseudoSelectorCallback callback) {
        this.deepestCallbacks.put(view, callback);
        ensureTouchListener(view);
        this.detachActions.put(key, new Runnable() { // from class: com.swmansion.reanimated.pseudoSelectors.PseudoSelectorManager$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                PseudoSelectorManager.attachActiveDeepest$lambda$8(PseudoSelectorManager.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attachActiveDeepest$lambda$8(PseudoSelectorManager pseudoSelectorManager, View view) {
        pseudoSelectorManager.deepestCallbacks.remove(view);
        pseudoSelectorManager.maybeRemoveTouchListener(view);
    }

    private final void ensureTouchListener(final View view) {
        if (this.touchListenerViews.add(view)) {
            view.setOnTouchListener(new View.OnTouchListener() { // from class: com.swmansion.reanimated.pseudoSelectors.PseudoSelectorManager$$ExternalSyntheticLambda1
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    boolean ensureTouchListener$lambda$10;
                    ensureTouchListener$lambda$10 = PseudoSelectorManager.ensureTouchListener$lambda$10(PseudoSelectorManager.this, view, view2, motionEvent);
                    return ensureTouchListener$lambda$10;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ensureTouchListener$lambda$10(PseudoSelectorManager pseudoSelectorManager, View view, View view2, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            pseudoSelectorManager.fireActiveCallbacksUpTree(view, true);
            PseudoSelectorCallback pseudoSelectorCallback = pseudoSelectorManager.deepestCallbacks.get(view);
            if (pseudoSelectorCallback != null && !pseudoSelectorManager.hasDeepestDescendantAt(view, motionEvent.getRawX(), motionEvent.getRawY())) {
                pseudoSelectorCallback.onSelectorStateChanged(true);
            }
        } else if (actionMasked == 1 || actionMasked == 3) {
            pseudoSelectorManager.fireActiveCallbacksUpTree(view, false);
            PseudoSelectorCallback pseudoSelectorCallback2 = pseudoSelectorManager.deepestCallbacks.get(view);
            if (pseudoSelectorCallback2 != null) {
                pseudoSelectorCallback2.onSelectorStateChanged(false);
            }
        }
        return false;
    }

    private final void maybeRemoveTouchListener(View view) {
        if (this.activeCallbacks.containsKey(view) || this.deepestCallbacks.containsKey(view)) {
            return;
        }
        this.touchListenerViews.remove(view);
        view.setOnTouchListener(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void detach$lambda$11(PseudoSelectorManager pseudoSelectorManager, int i, int i2) {
        Runnable remove = pseudoSelectorManager.detachActions.remove(i + ":" + i2);
        if (remove != null) {
            remove.run();
        }
    }

    public final void detach(final int tag, final int selector) {
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.swmansion.reanimated.pseudoSelectors.PseudoSelectorManager$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                PseudoSelectorManager.detach$lambda$11(PseudoSelectorManager.this, tag, selector);
            }
        });
    }

    private final boolean hasDeepestDescendantAt(View ancestor, float rawX, float rawY) {
        if (this.deepestCallbacks.size() < 2) {
            return false;
        }
        int[] iArr = new int[2];
        for (View view : this.deepestCallbacks.keySet()) {
            Intrinsics.checkNotNullExpressionValue(view, "next(...)");
            View view2 = view;
            if (view2 != ancestor && isDescendantOf(view2, ancestor)) {
                view2.getLocationOnScreen(iArr);
                if (rawX >= iArr[0] && rawX <= r4 + view2.getWidth()) {
                    if (rawY >= iArr[1] && rawY <= r5 + view2.getHeight()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private final void fireActiveCallbacksUpTree(View source, boolean isActive) {
        PseudoSelectorCallback pseudoSelectorCallback;
        PseudoSelectorCallback pseudoSelectorCallback2 = this.activeCallbacks.get(source);
        if (pseudoSelectorCallback2 != null) {
            pseudoSelectorCallback2.onSelectorStateChanged(isActive);
        }
        for (ViewParent parent = source.getParent(); parent != null; parent = parent.getParent()) {
            if ((parent instanceof View) && (pseudoSelectorCallback = this.activeCallbacks.get(parent)) != null) {
                pseudoSelectorCallback.onSelectorStateChanged(isActive);
            }
        }
    }

    private final void updateHoverStates(float rawX, float rawY) {
        boolean z;
        int[] iArr = this.hoverLocationBuffer;
        for (Map.Entry<View, PseudoSelectorCallback> entry : this.hoverCallbacks.entrySet()) {
            View key = entry.getKey();
            PseudoSelectorCallback value = entry.getValue();
            key.getLocationOnScreen(iArr);
            if (rawX >= iArr[0] && rawX <= r5 + key.getWidth()) {
                if (rawY >= iArr[1] && rawY <= r5 + key.getHeight()) {
                    z = true;
                    boolean contains = this.hoveredViews.contains(key);
                    if (!z && !contains) {
                        this.hoveredViews.add(key);
                        value.onSelectorStateChanged(true);
                    } else if (!z && contains) {
                        this.hoveredViews.remove(key);
                        value.onSelectorStateChanged(false);
                    }
                }
            }
            z = false;
            boolean contains2 = this.hoveredViews.contains(key);
            if (!z) {
            }
            if (!z) {
                this.hoveredViews.remove(key);
                value.onSelectorStateChanged(false);
            }
        }
    }

    private final boolean isDescendantOf(View view, View ancestor) {
        Object parent = view.getParent();
        while (parent != null) {
            if (parent == ancestor) {
                return true;
            }
            View view2 = parent instanceof View ? (View) parent : null;
            parent = view2 != null ? view2.getParent() : null;
        }
        return false;
    }
}
