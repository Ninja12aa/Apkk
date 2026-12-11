package com.reactnativekeyboardcontroller.listeners;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.core.view.WindowInsetsCompat;
import com.brentvatne.exoplayer.ReactExoplayerView;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.views.view.ReactViewGroup;
import com.onesignal.core.internal.config.ConfigModelStoreKt;
import com.reactnativekeyboardcontroller.constants.UIThread;
import com.reactnativekeyboardcontroller.events.KeyboardTransitionEvent;
import com.reactnativekeyboardcontroller.extensions.EditTextKt;
import com.reactnativekeyboardcontroller.extensions.FloatKt;
import com.reactnativekeyboardcontroller.extensions.ThemedReactContextKt;
import com.reactnativekeyboardcontroller.extensions.WindowInsetsAnimationCompatKt;
import com.reactnativekeyboardcontroller.interactive.InteractiveKeyboardProvider;
import com.reactnativekeyboardcontroller.listeners.Suspendable;
import com.reactnativekeyboardcontroller.log.Logger;
import com.reactnativekeyboardcontroller.traversal.FocusedInputHolder;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: KeyboardAnimationCallback.kt */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B)\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0018\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u00072\u0006\u00104\u001a\u000202H\u0016J\u0010\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\"H\u0016J\u0018\u00108\u001a\u0002092\u0006\u00107\u001a\u00020\"2\u0006\u0010:\u001a\u000209H\u0016J\u001e\u0010;\u001a\u0002022\u0006\u00104\u001a\u0002022\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\"0=H\u0016J\u0010\u0010>\u001a\u0002062\u0006\u00107\u001a\u00020\"H\u0016J#\u0010?\u001a\u0002062\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u001a¢\u0006\u0002\u0010BJ\u0006\u0010C\u001a\u000206J\u0010\u0010D\u001a\u0002062\u0006\u0010E\u001a\u00020\u0017H\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\u0014\u0010F\u001a\u00020\u00172\n\b\u0002\u00104\u001a\u0004\u0018\u000102H\u0002J\b\u0010G\u001a\u000206H\u0002J\u0010\u0010H\u001a\u00020I2\u0006\u0010@\u001a\u00020\u0017H\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\"0!j\b\u0012\u0004\u0012\u00020\"`#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010$\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u001a\u0010&\u001a\u00020\u001aX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010%\"\u0004\b'\u0010(R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010+\u001a\u0004\u0018\u00010,X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u0006J"}, d2 = {"Lcom/reactnativekeyboardcontroller/listeners/KeyboardAnimationCallback;", "Landroidx/core/view/WindowInsetsAnimationCompat$Callback;", "Landroidx/core/view/OnApplyWindowInsetsListener;", "Lcom/reactnativekeyboardcontroller/listeners/Suspendable;", "eventPropagationView", "Lcom/facebook/react/views/view/ReactViewGroup;", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "context", "Lcom/facebook/react/uimanager/ThemedReactContext;", ConfigModelStoreKt.CONFIG_NAME_SPACE, "Lcom/reactnativekeyboardcontroller/listeners/KeyboardAnimationCallbackConfig;", "<init>", "(Lcom/facebook/react/views/view/ReactViewGroup;Landroid/view/View;Lcom/facebook/react/uimanager/ThemedReactContext;Lcom/reactnativekeyboardcontroller/listeners/KeyboardAnimationCallbackConfig;)V", "getEventPropagationView", "()Lcom/facebook/react/views/view/ReactViewGroup;", "getView", "()Landroid/view/View;", "getContext", "()Lcom/facebook/react/uimanager/ThemedReactContext;", "surfaceId", "", "persistentKeyboardHeight", "", "prevKeyboardHeight", "isKeyboardVisible", "", "isTransitioning", "duration", "viewTagFocused", "pendingStartEvent", "Lcom/reactnativekeyboardcontroller/listeners/PendingKeyboardStartEvent;", "animationsToSkip", "Ljava/util/HashSet;", "Landroidx/core/view/WindowInsetsAnimationCompat;", "Lkotlin/collections/HashSet;", "isKeyboardInteractive", "()Z", "isSuspended", "setSuspended", "(Z)V", "focusListener", "Landroid/view/ViewTreeObserver$OnGlobalFocusChangeListener;", "layoutObserver", "Lcom/reactnativekeyboardcontroller/listeners/FocusedInputObserver;", "getLayoutObserver$react_native_keyboard_controller_release", "()Lcom/reactnativekeyboardcontroller/listeners/FocusedInputObserver;", "setLayoutObserver$react_native_keyboard_controller_release", "(Lcom/reactnativekeyboardcontroller/listeners/FocusedInputObserver;)V", "onApplyWindowInsets", "Landroidx/core/view/WindowInsetsCompat;", "v", "insets", "onPrepare", "", "animation", "onStart", "Landroidx/core/view/WindowInsetsAnimationCompat$BoundsCompat;", "bounds", "onProgress", "runningAnimations", "", "onEnd", "syncKeyboardPosition", "height", "isVisible", "(Ljava/lang/Double;Ljava/lang/Boolean;)V", "destroy", "onKeyboardResized", "keyboardHeight", "getCurrentKeyboardHeight", "flushPendingStartEvent", "getEventParams", "Lcom/facebook/react/bridge/WritableMap;", "react-native-keyboard-controller_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class KeyboardAnimationCallback extends WindowInsetsAnimationCompat.Callback implements OnApplyWindowInsetsListener, Suspendable {
    private HashSet<WindowInsetsAnimationCompat> animationsToSkip;
    private final KeyboardAnimationCallbackConfig config;
    private final ThemedReactContext context;
    private int duration;
    private final ReactViewGroup eventPropagationView;
    private final ViewTreeObserver.OnGlobalFocusChangeListener focusListener;
    private boolean isKeyboardVisible;
    private boolean isSuspended;
    private boolean isTransitioning;
    private FocusedInputObserver layoutObserver;
    private PendingKeyboardStartEvent pendingStartEvent;
    private double persistentKeyboardHeight;
    private double prevKeyboardHeight;
    private final int surfaceId;
    private final View view;
    private int viewTagFocused;

    @Override // com.reactnativekeyboardcontroller.listeners.Suspendable
    public void suspend(boolean z) {
        Suspendable.DefaultImpls.suspend(this, z);
    }

    public final ReactViewGroup getEventPropagationView() {
        return this.eventPropagationView;
    }

    public final View getView() {
        return this.view;
    }

    public final ThemedReactContext getContext() {
        return this.context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyboardAnimationCallback(ReactViewGroup eventPropagationView, View view, ThemedReactContext themedReactContext, KeyboardAnimationCallbackConfig config) {
        super(config.getDispatchMode());
        Intrinsics.checkNotNullParameter(eventPropagationView, "eventPropagationView");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        this.eventPropagationView = eventPropagationView;
        this.view = view;
        this.context = themedReactContext;
        this.config = config;
        this.surfaceId = UIManagerHelper.getSurfaceId(eventPropagationView);
        this.persistentKeyboardHeight = getCurrentKeyboardHeight$default(this, null, 1, null);
        this.prevKeyboardHeight = getCurrentKeyboardHeight$default(this, null, 1, null);
        this.viewTagFocused = -1;
        this.animationsToSkip = new HashSet<>();
        ViewTreeObserver.OnGlobalFocusChangeListener onGlobalFocusChangeListener = new ViewTreeObserver.OnGlobalFocusChangeListener() { // from class: com.reactnativekeyboardcontroller.listeners.KeyboardAnimationCallback$$ExternalSyntheticLambda1
            @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
            public final void onGlobalFocusChanged(View view2, View view3) {
                KeyboardAnimationCallback.focusListener$lambda$0(KeyboardAnimationCallback.this, view2, view3);
            }
        };
        this.focusListener = onGlobalFocusChangeListener;
        if ((config.getDeferredInsetTypes() & config.getPersistentInsetTypes()) != 0) {
            throw new IllegalArgumentException("persistentInsetTypes and deferredInsetTypes can not contain any of  same WindowInsetsCompat.Type values".toString());
        }
        this.layoutObserver = new FocusedInputObserver(view, eventPropagationView, themedReactContext);
        view.getViewTreeObserver().addOnGlobalFocusChangeListener(onGlobalFocusChangeListener);
    }

    private final boolean isKeyboardInteractive() {
        return this.duration == -1;
    }

    @Override // com.reactnativekeyboardcontroller.listeners.Suspendable
    /* renamed from: isSuspended, reason: from getter */
    public boolean getIsSuspended() {
        return this.isSuspended;
    }

    @Override // com.reactnativekeyboardcontroller.listeners.Suspendable
    public void setSuspended(boolean z) {
        this.isSuspended = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void focusListener$lambda$0(KeyboardAnimationCallback keyboardAnimationCallback, View view, View view2) {
        if (view2 instanceof EditText) {
            keyboardAnimationCallback.viewTagFocused = ((EditText) view2).getId();
            if (!keyboardAnimationCallback.isKeyboardVisible || view == null) {
                return;
            }
            ThemedReactContextKt.dispatchEvent(keyboardAnimationCallback.context, keyboardAnimationCallback.eventPropagationView.getId(), new KeyboardTransitionEvent(keyboardAnimationCallback.surfaceId, keyboardAnimationCallback.eventPropagationView.getId(), KeyboardTransitionEvent.INSTANCE.getStart(), keyboardAnimationCallback.persistentKeyboardHeight, 1.0d, 0, keyboardAnimationCallback.viewTagFocused));
            ThemedReactContextKt.dispatchEvent(keyboardAnimationCallback.context, keyboardAnimationCallback.eventPropagationView.getId(), new KeyboardTransitionEvent(keyboardAnimationCallback.surfaceId, keyboardAnimationCallback.eventPropagationView.getId(), KeyboardTransitionEvent.INSTANCE.getEnd(), keyboardAnimationCallback.persistentKeyboardHeight, 1.0d, 0, keyboardAnimationCallback.viewTagFocused));
            ThemedReactContextKt.emitEvent(keyboardAnimationCallback.context, "KeyboardController::keyboardWillShow", keyboardAnimationCallback.getEventParams(keyboardAnimationCallback.persistentKeyboardHeight));
            ThemedReactContextKt.emitEvent(keyboardAnimationCallback.context, "KeyboardController::keyboardDidShow", keyboardAnimationCallback.getEventParams(keyboardAnimationCallback.persistentKeyboardHeight));
        }
    }

    /* renamed from: getLayoutObserver$react_native_keyboard_controller_release, reason: from getter */
    public final FocusedInputObserver getLayoutObserver() {
        return this.layoutObserver;
    }

    public final void setLayoutObserver$react_native_keyboard_controller_release(FocusedInputObserver focusedInputObserver) {
        this.layoutObserver = focusedInputObserver;
    }

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public WindowInsetsCompat onApplyWindowInsets(View v, WindowInsetsCompat insets) {
        String str;
        boolean z;
        String str2;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        double currentKeyboardHeight$default = getCurrentKeyboardHeight$default(this, null, 1, null);
        boolean z2 = this.isKeyboardVisible && isKeyboardVisible();
        boolean z3 = this.isTransitioning || InteractiveKeyboardProvider.INSTANCE.isInteractive();
        boolean z4 = z2 && !z3;
        boolean z5 = this.persistentKeyboardHeight == currentKeyboardHeight$default;
        if (z4 && !z5) {
            z = KeyboardAnimationCallbackKt.isResizeHandledInCallbackMethods;
            if (!z) {
                Logger logger = Logger.INSTANCE;
                str2 = KeyboardAnimationCallbackKt.TAG;
                Logger.i$default(logger, str2, "onApplyWindowInsets: " + this.persistentKeyboardHeight + " -> " + currentKeyboardHeight$default, null, 4, null);
                onKeyboardResized(currentKeyboardHeight$default);
                return insets;
            }
        }
        double currentKeyboardHeight = getCurrentKeyboardHeight(insets);
        if (this.prevKeyboardHeight != currentKeyboardHeight && !z3 && !getIsSuspended()) {
            Logger logger2 = Logger.INSTANCE;
            str = KeyboardAnimationCallbackKt.TAG;
            Logger.w$default(logger2, str, "detected desynchronized state - force updating it: " + currentKeyboardHeight, null, 4, null);
            syncKeyboardPosition(Double.valueOf(currentKeyboardHeight), Boolean.valueOf(currentKeyboardHeight > ReactExoplayerView.DEFAULT_MIN_BUFFER_MEMORY_RESERVE));
        }
        return insets;
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public void onPrepare(WindowInsetsAnimationCompat animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        super.onPrepare(animation);
        if (!WindowInsetsAnimationCompatKt.isKeyboardAnimation(animation) || getIsSuspended()) {
            return;
        }
        this.isTransitioning = true;
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public WindowInsetsAnimationCompat.BoundsCompat onStart(WindowInsetsAnimationCompat animation, WindowInsetsAnimationCompat.BoundsCompat bounds) {
        String str;
        boolean z;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        if (!WindowInsetsAnimationCompatKt.isKeyboardAnimation(animation) || getIsSuspended()) {
            return bounds;
        }
        this.pendingStartEvent = null;
        this.isKeyboardVisible = isKeyboardVisible();
        this.duration = (int) animation.getDurationMillis();
        double currentKeyboardHeight$default = getCurrentKeyboardHeight$default(this, null, 1, null);
        boolean z2 = this.isKeyboardVisible;
        if (z2) {
            this.persistentKeyboardHeight = currentKeyboardHeight$default;
        }
        double d = ReactExoplayerView.DEFAULT_MIN_BUFFER_MEMORY_RESERVE;
        boolean z3 = (currentKeyboardHeight$default == ReactExoplayerView.DEFAULT_MIN_BUFFER_MEMORY_RESERVE || this.prevKeyboardHeight == currentKeyboardHeight$default) ? false : true;
        boolean z4 = z2 && this.prevKeyboardHeight != ReactExoplayerView.DEFAULT_MIN_BUFFER_MEMORY_RESERVE;
        if (z3 && z4) {
            z = KeyboardAnimationCallbackKt.isResizeHandledInCallbackMethods;
            if (z) {
                onKeyboardResized(currentKeyboardHeight$default);
                this.animationsToSkip.add(animation);
                return bounds;
            }
        }
        ThemedReactContextKt.emitEvent(this.context, "KeyboardController::".concat(!this.isKeyboardVisible ? "keyboardWillHide" : "keyboardWillShow"), getEventParams(currentKeyboardHeight$default));
        Logger logger = Logger.INSTANCE;
        str = KeyboardAnimationCallbackKt.TAG;
        Logger.i$default(logger, str, "HEIGHT:: " + currentKeyboardHeight$default + " TAG:: " + this.viewTagFocused, null, 4, null);
        if (this.isKeyboardVisible) {
            d = 1.0d;
        }
        this.pendingStartEvent = new PendingKeyboardStartEvent(currentKeyboardHeight$default, d, this.duration, this.viewTagFocused);
        WindowInsetsAnimationCompat.BoundsCompat onStart = super.onStart(animation, bounds);
        Intrinsics.checkNotNullExpressionValue(onStart, "onStart(...)");
        return onStart;
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public WindowInsetsCompat onProgress(WindowInsetsCompat insets, List<WindowInsetsAnimationCompat> runningAnimations) {
        Object obj;
        String str;
        String str2;
        KeyboardTransitionEvent.Companion.EventName move;
        Intrinsics.checkNotNullParameter(insets, "insets");
        Intrinsics.checkNotNullParameter(runningAnimations, "runningAnimations");
        Iterator<T> it = runningAnimations.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            WindowInsetsAnimationCompat windowInsetsAnimationCompat = (WindowInsetsAnimationCompat) obj;
            if (WindowInsetsAnimationCompatKt.isKeyboardAnimation(windowInsetsAnimationCompat) && !this.animationsToSkip.contains(windowInsetsAnimationCompat)) {
                break;
            }
        }
        boolean z = obj == null;
        if (!getIsSuspended() && !z) {
            Insets insets2 = insets.getInsets(this.config.getDeferredInsetTypes());
            Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
            Insets NONE = insets.getInsets(this.config.getPersistentInsetTypes());
            Intrinsics.checkNotNullExpressionValue(NONE, "getInsets(...)");
            if (this.config.getHasTranslucentNavigationBar()) {
                NONE = Insets.NONE;
                Intrinsics.checkNotNullExpressionValue(NONE, "NONE");
            }
            Insets max = Insets.max(Insets.subtract(insets2, NONE), Insets.NONE);
            Intrinsics.checkNotNullExpressionValue(max, "let(...)");
            float f = max.bottom - max.top;
            double dp = FloatKt.getDp(f);
            double d = ReactExoplayerView.DEFAULT_MIN_BUFFER_MEMORY_RESERVE;
            try {
                double abs = Math.abs(dp / this.persistentKeyboardHeight);
                if (!Double.isNaN(abs)) {
                    if (!Double.isInfinite(abs)) {
                        d = abs;
                    }
                }
            } catch (ArithmeticException e) {
                Logger logger = Logger.INSTANCE;
                str = KeyboardAnimationCallbackKt.TAG;
                Logger.w$default(logger, str, "Caught arithmetic exception during `progress` calculation: " + e, null, 4, null);
            }
            double d2 = d;
            Logger logger2 = Logger.INSTANCE;
            str2 = KeyboardAnimationCallbackKt.TAG;
            Logger.i$default(logger2, str2, "DiffY: " + f + " " + dp + " " + d2 + " " + InteractiveKeyboardProvider.INSTANCE.isInteractive() + " " + this.viewTagFocused, null, 4, null);
            flushPendingStartEvent();
            if (this.isTransitioning) {
                if (InteractiveKeyboardProvider.INSTANCE.isInteractive()) {
                    move = KeyboardTransitionEvent.INSTANCE.getInteractive();
                } else {
                    move = KeyboardTransitionEvent.INSTANCE.getMove();
                }
                ThemedReactContextKt.dispatchEvent(this.context, this.eventPropagationView.getId(), new KeyboardTransitionEvent(this.surfaceId, this.eventPropagationView.getId(), move, dp, d2, this.duration, this.viewTagFocused));
            }
        }
        return insets;
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public void onEnd(final WindowInsetsAnimationCompat animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        super.onEnd(animation);
        if (!WindowInsetsAnimationCompatKt.isKeyboardAnimation(animation) || getIsSuspended()) {
            return;
        }
        this.isTransitioning = false;
        this.duration = (int) animation.getDurationMillis();
        Runnable runnable = new Runnable() { // from class: com.reactnativekeyboardcontroller.listeners.KeyboardAnimationCallback$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                KeyboardAnimationCallback.onEnd$lambda$5(KeyboardAnimationCallback.this, animation);
            }
        };
        if (isKeyboardInteractive()) {
            this.view.postDelayed(runnable, UIThread.INSTANCE.getNEXT_FRAME());
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onEnd$lambda$5(KeyboardAnimationCallback keyboardAnimationCallback, WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        double currentKeyboardHeight$default = getCurrentKeyboardHeight$default(keyboardAnimationCallback, null, 1, null);
        keyboardAnimationCallback.isKeyboardVisible = keyboardAnimationCallback.isKeyboardVisible();
        keyboardAnimationCallback.prevKeyboardHeight = currentKeyboardHeight$default;
        if (keyboardAnimationCallback.animationsToSkip.contains(windowInsetsAnimationCompat)) {
            keyboardAnimationCallback.duration = 0;
            keyboardAnimationCallback.pendingStartEvent = null;
            keyboardAnimationCallback.animationsToSkip.remove(windowInsetsAnimationCompat);
        } else {
            keyboardAnimationCallback.flushPendingStartEvent();
            ThemedReactContextKt.emitEvent(keyboardAnimationCallback.context, "KeyboardController::".concat(!keyboardAnimationCallback.isKeyboardVisible ? "keyboardDidHide" : "keyboardDidShow"), keyboardAnimationCallback.getEventParams(currentKeyboardHeight$default));
            ThemedReactContextKt.dispatchEvent(keyboardAnimationCallback.context, keyboardAnimationCallback.eventPropagationView.getId(), new KeyboardTransitionEvent(keyboardAnimationCallback.surfaceId, keyboardAnimationCallback.eventPropagationView.getId(), KeyboardTransitionEvent.INSTANCE.getEnd(), currentKeyboardHeight$default, !keyboardAnimationCallback.isKeyboardVisible ? ReactExoplayerView.DEFAULT_MIN_BUFFER_MEMORY_RESERVE : 1.0d, keyboardAnimationCallback.duration, keyboardAnimationCallback.viewTagFocused));
            keyboardAnimationCallback.duration = 0;
            ThemedReactContextKt.keepShadowNodesInSync(keyboardAnimationCallback.context, keyboardAnimationCallback.eventPropagationView.getId());
        }
    }

    public static /* synthetic */ void syncKeyboardPosition$default(KeyboardAnimationCallback keyboardAnimationCallback, Double d, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            d = null;
        }
        if ((i & 2) != 0) {
            bool = null;
        }
        keyboardAnimationCallback.syncKeyboardPosition(d, bool);
    }

    public final void syncKeyboardPosition(Double height, Boolean isVisible) {
        double doubleValue = height != null ? height.doubleValue() : getCurrentKeyboardHeight$default(this, null, 1, null);
        boolean booleanValue = isVisible != null ? isVisible.booleanValue() : isKeyboardVisible();
        this.isKeyboardVisible = booleanValue;
        this.prevKeyboardHeight = doubleValue;
        this.isTransitioning = false;
        this.duration = 0;
        this.pendingStartEvent = null;
        ThemedReactContextKt.emitEvent(this.context, "KeyboardController::".concat(!booleanValue ? "keyboardDidHide" : "keyboardDidShow"), getEventParams(doubleValue));
        Iterator it = CollectionsKt.listOf((Object[]) new KeyboardTransitionEvent.Companion.EventName[]{KeyboardTransitionEvent.INSTANCE.getStart(), KeyboardTransitionEvent.INSTANCE.getMove(), KeyboardTransitionEvent.INSTANCE.getEnd()}).iterator();
        while (it.hasNext()) {
            ThemedReactContextKt.dispatchEvent(this.context, this.eventPropagationView.getId(), new KeyboardTransitionEvent(this.surfaceId, this.eventPropagationView.getId(), (KeyboardTransitionEvent.Companion.EventName) it.next(), doubleValue, !this.isKeyboardVisible ? ReactExoplayerView.DEFAULT_MIN_BUFFER_MEMORY_RESERVE : 1.0d, this.duration, this.viewTagFocused));
        }
    }

    public final void destroy() {
        this.pendingStartEvent = null;
        this.view.getViewTreeObserver().removeOnGlobalFocusChangeListener(this.focusListener);
        FocusedInputObserver focusedInputObserver = this.layoutObserver;
        if (focusedInputObserver != null) {
            focusedInputObserver.destroy();
        }
    }

    private final void onKeyboardResized(double keyboardHeight) {
        this.duration = 0;
        FocusedInputObserver focusedInputObserver = this.layoutObserver;
        if (focusedInputObserver != null) {
            focusedInputObserver.syncUpLayout();
        }
        ThemedReactContextKt.emitEvent(this.context, "KeyboardController::keyboardWillShow", getEventParams(keyboardHeight));
        Iterator it = CollectionsKt.listOf((Object[]) new KeyboardTransitionEvent.Companion.EventName[]{KeyboardTransitionEvent.INSTANCE.getStart(), KeyboardTransitionEvent.INSTANCE.getMove(), KeyboardTransitionEvent.INSTANCE.getEnd()}).iterator();
        while (it.hasNext()) {
            ThemedReactContextKt.dispatchEvent(this.context, this.eventPropagationView.getId(), new KeyboardTransitionEvent(this.surfaceId, this.eventPropagationView.getId(), (KeyboardTransitionEvent.Companion.EventName) it.next(), keyboardHeight, 1.0d, 0, this.viewTagFocused));
        }
        ThemedReactContextKt.emitEvent(this.context, "KeyboardController::keyboardDidShow", getEventParams(keyboardHeight));
        ThemedReactContextKt.keepShadowNodesInSync(this.context, this.eventPropagationView.getId());
        this.persistentKeyboardHeight = keyboardHeight;
    }

    private final boolean isKeyboardVisible() {
        WindowInsetsCompat rootWindowInsets = ViewCompat.getRootWindowInsets(this.view);
        if (rootWindowInsets != null) {
            return rootWindowInsets.isVisible(WindowInsetsCompat.Type.ime());
        }
        return false;
    }

    static /* synthetic */ double getCurrentKeyboardHeight$default(KeyboardAnimationCallback keyboardAnimationCallback, WindowInsetsCompat windowInsetsCompat, int i, Object obj) {
        if ((i & 1) != 0) {
            windowInsetsCompat = null;
        }
        return keyboardAnimationCallback.getCurrentKeyboardHeight(windowInsetsCompat);
    }

    private final double getCurrentKeyboardHeight(WindowInsetsCompat insets) {
        Insets insets2;
        Insets insets3;
        WindowInsetsCompat rootWindowInsets = ViewCompat.getRootWindowInsets(this.view);
        if (insets == null) {
            insets = rootWindowInsets;
        }
        int i = 0;
        int i2 = (insets == null || (insets3 = insets.getInsets(WindowInsetsCompat.Type.ime())) == null) ? 0 : insets3.bottom;
        if (!this.config.getHasTranslucentNavigationBar() && rootWindowInsets != null && (insets2 = rootWindowInsets.getInsets(WindowInsetsCompat.Type.navigationBars())) != null) {
            i = insets2.bottom;
        }
        return RangesKt.coerceAtLeast(FloatKt.getDp(i2 - i), ReactExoplayerView.DEFAULT_MIN_BUFFER_MEMORY_RESERVE);
    }

    private final void flushPendingStartEvent() {
        PendingKeyboardStartEvent pendingKeyboardStartEvent = this.pendingStartEvent;
        if (pendingKeyboardStartEvent == null) {
            return;
        }
        this.pendingStartEvent = null;
        FocusedInputObserver focusedInputObserver = this.layoutObserver;
        if (focusedInputObserver != null) {
            focusedInputObserver.syncUpLayout();
        }
        ThemedReactContextKt.dispatchEvent(this.context, this.eventPropagationView.getId(), new KeyboardTransitionEvent(this.surfaceId, this.eventPropagationView.getId(), KeyboardTransitionEvent.INSTANCE.getStart(), pendingKeyboardStartEvent.getKeyboardHeight(), pendingKeyboardStartEvent.getProgress(), pendingKeyboardStartEvent.getDuration(), pendingKeyboardStartEvent.getTarget()));
    }

    private final WritableMap getEventParams(double height) {
        WritableMap createMap = Arguments.createMap();
        createMap.putDouble("height", height);
        createMap.putInt("duration", this.duration);
        createMap.putDouble("timestamp", System.currentTimeMillis());
        createMap.putInt(TypedValues.AttributesType.S_TARGET, this.viewTagFocused);
        EditText editText = FocusedInputHolder.INSTANCE.get();
        createMap.putString("type", editText != null ? EditTextKt.getKeyboardType(editText) : null);
        createMap.putString("appearance", ThemedReactContextKt.getAppearance(this.context));
        return createMap;
    }
}
