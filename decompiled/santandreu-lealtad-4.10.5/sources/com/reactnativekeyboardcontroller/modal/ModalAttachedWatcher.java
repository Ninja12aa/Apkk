package com.reactnativekeyboardcontroller.modal;

import android.content.DialogInterface;
import androidx.core.app.NotificationCompat;
import com.brentvatne.exoplayer.ReactExoplayerView;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.events.EventDispatcherListener;
import com.facebook.react.views.view.ReactViewGroup;
import com.onesignal.core.internal.config.ConfigModelStoreKt;
import com.reactnativekeyboardcontroller.extensions.ReactContextKt;
import com.reactnativekeyboardcontroller.extensions.ViewGroupKt;
import com.reactnativekeyboardcontroller.listeners.KeyboardAnimationCallback;
import com.reactnativekeyboardcontroller.listeners.KeyboardAnimationCallbackConfig;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ModalAttachedWatcher.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u0014\u0010\u0011\u001a\u00020\u00122\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0014H\u0016J\u0006\u0010\u0015\u001a\u00020\u0012J\u0006\u0010\u0016\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/reactnativekeyboardcontroller/modal/ModalAttachedWatcher;", "Lcom/facebook/react/uimanager/events/EventDispatcherListener;", ViewHierarchyConstants.VIEW_KEY, "Lcom/facebook/react/views/view/ReactViewGroup;", "reactContext", "Lcom/facebook/react/uimanager/ThemedReactContext;", ConfigModelStoreKt.CONFIG_NAME_SPACE, "Lcom/reactnativekeyboardcontroller/listeners/KeyboardAnimationCallbackConfig;", "callback", "Lkotlin/Function0;", "Lcom/reactnativekeyboardcontroller/listeners/KeyboardAnimationCallback;", "<init>", "(Lcom/facebook/react/views/view/ReactViewGroup;Lcom/facebook/react/uimanager/ThemedReactContext;Lcom/reactnativekeyboardcontroller/listeners/KeyboardAnimationCallbackConfig;Lkotlin/jvm/functions/Function0;)V", "uiManager", "Lcom/facebook/react/bridge/UIManager;", "eventDispatcher", "Lcom/facebook/react/uimanager/events/EventDispatcher;", "onEventDispatch", "", NotificationCompat.CATEGORY_EVENT, "Lcom/facebook/react/uimanager/events/Event;", "enable", "disable", "Companion", "react-native-keyboard-controller_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ModalAttachedWatcher implements EventDispatcherListener {
    private static final String MODAL_SHOW_EVENT = "topShow";
    private Function0<KeyboardAnimationCallback> callback;
    private final KeyboardAnimationCallbackConfig config;
    private final EventDispatcher eventDispatcher;
    private final ThemedReactContext reactContext;
    private final UIManager uiManager;
    private final ReactViewGroup view;

    public ModalAttachedWatcher(ReactViewGroup view, ThemedReactContext reactContext, KeyboardAnimationCallbackConfig config, Function0<KeyboardAnimationCallback> callback) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.view = view;
        this.reactContext = reactContext;
        this.config = config;
        this.callback = callback;
        this.uiManager = ReactContextKt.getUiManager(reactContext);
        this.eventDispatcher = ReactContextKt.getEventDispatcher(reactContext);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // com.facebook.react.uimanager.events.EventDispatcherListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onEventDispatch(com.facebook.react.uimanager.events.Event<?> r9) {
        /*
            r8 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = r9.internal_getEventNameCompat()
            java.lang.String r1 = "topShow"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L13
            goto Lca
        L13:
            r0 = 0
            com.facebook.react.bridge.UIManager r1 = r8.uiManager     // Catch: java.lang.Exception -> L29
            if (r1 == 0) goto L21
            int r2 = r9.getViewTag()     // Catch: java.lang.Exception -> L29
            android.view.View r1 = r1.resolveView(r2)     // Catch: java.lang.Exception -> L29
            goto L22
        L21:
            r1 = r0
        L22:
            boolean r2 = r1 instanceof com.facebook.react.views.modal.ReactModalHostView     // Catch: java.lang.Exception -> L29
            if (r2 == 0) goto L48
            com.facebook.react.views.modal.ReactModalHostView r1 = (com.facebook.react.views.modal.ReactModalHostView) r1     // Catch: java.lang.Exception -> L29
            goto L49
        L29:
            r1 = move-exception
            com.reactnativekeyboardcontroller.log.Logger r2 = com.reactnativekeyboardcontroller.log.Logger.INSTANCE
            java.lang.String r3 = com.reactnativekeyboardcontroller.modal.ModalAttachedWatcherKt.access$getTAG$p()
            int r9 = r9.getViewTag()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Can not resolve view for Modal#"
            r4.<init>(r5)
            java.lang.StringBuilder r9 = r4.append(r9)
            java.lang.String r9 = r9.toString()
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            r2.w(r3, r9, r1)
        L48:
            r1 = r0
        L49:
            if (r1 != 0) goto L4d
            goto Lca
        L4d:
            androidx.activity.ComponentDialog r9 = r1.getDialog()
            if (r9 == 0) goto L58
            android.view.Window r1 = r9.getWindow()
            goto L59
        L58:
            r1 = r0
        L59:
            if (r1 == 0) goto L65
            android.view.View r2 = r1.getDecorView()
            if (r2 == 0) goto L65
            android.view.View r0 = r2.getRootView()
        L65:
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            if (r0 == 0) goto Lca
            com.facebook.react.views.view.ReactViewGroup r2 = new com.facebook.react.views.view.ReactViewGroup
            com.facebook.react.uimanager.ThemedReactContext r3 = r8.reactContext
            android.content.Context r3 = (android.content.Context) r3
            r2.<init>(r3)
            android.view.ViewGroup$LayoutParams r3 = new android.view.ViewGroup$LayoutParams
            r4 = 0
            r3.<init>(r4, r4)
            r2.setLayoutParams(r3)
            com.facebook.react.views.view.ReactViewGroup r3 = r8.view
            com.facebook.react.uimanager.ThemedReactContext r4 = r8.reactContext
            com.reactnativekeyboardcontroller.listeners.KeyboardAnimationCallbackConfig r5 = r8.config
            com.reactnativekeyboardcontroller.listeners.KeyboardAnimationCallback r6 = new com.reactnativekeyboardcontroller.listeners.KeyboardAnimationCallback
            r7 = r0
            android.view.View r7 = (android.view.View) r7
            r6.<init>(r3, r7, r4, r5)
            r3 = r2
            android.view.View r3 = (android.view.View) r3
            r0.addView(r3)
            boolean r0 = com.reactnativekeyboardcontroller.modal.ModalAttachedWatcherKt.access$getAreEventsComingFromOwnWindow$p()
            if (r0 == 0) goto Lb9
            kotlin.jvm.functions.Function0<com.reactnativekeyboardcontroller.listeners.KeyboardAnimationCallback> r0 = r8.callback
            java.lang.Object r0 = r0.invoke()
            com.reactnativekeyboardcontroller.listeners.KeyboardAnimationCallback r0 = (com.reactnativekeyboardcontroller.listeners.KeyboardAnimationCallback) r0
            if (r0 == 0) goto La3
            r4 = 1
            r0.suspend(r4)
        La3:
            r0 = r6
            androidx.core.view.WindowInsetsAnimationCompat$Callback r0 = (androidx.core.view.WindowInsetsAnimationCompat.Callback) r0
            androidx.core.view.ViewCompat.setWindowInsetsAnimationCallback(r7, r0)
            r0 = r6
            androidx.core.view.OnApplyWindowInsetsListener r0 = (androidx.core.view.OnApplyWindowInsetsListener) r0
            androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(r3, r0)
            com.facebook.react.views.view.ReactViewGroup r0 = r8.view
            com.reactnativekeyboardcontroller.modal.ModalAttachedWatcher$$ExternalSyntheticLambda1 r3 = new com.reactnativekeyboardcontroller.modal.ModalAttachedWatcher$$ExternalSyntheticLambda1
            r3.<init>()
            r0.post(r3)
        Lb9:
            if (r9 == 0) goto Lc3
            com.reactnativekeyboardcontroller.modal.ModalAttachedWatcher$$ExternalSyntheticLambda2 r0 = new com.reactnativekeyboardcontroller.modal.ModalAttachedWatcher$$ExternalSyntheticLambda2
            r0.<init>()
            r9.setOnDismissListener(r0)
        Lc3:
            if (r1 == 0) goto Lca
            r9 = 48
            r1.setSoftInputMode(r9)
        Lca:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.reactnativekeyboardcontroller.modal.ModalAttachedWatcher.onEventDispatch(com.facebook.react.uimanager.events.Event):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onEventDispatch$lambda$1(KeyboardAnimationCallback keyboardAnimationCallback) {
        keyboardAnimationCallback.syncKeyboardPosition(Double.valueOf(ReactExoplayerView.DEFAULT_MIN_BUFFER_MEMORY_RESERVE), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onEventDispatch$lambda$3(KeyboardAnimationCallback keyboardAnimationCallback, ReactViewGroup reactViewGroup, final ModalAttachedWatcher modalAttachedWatcher, DialogInterface dialogInterface) {
        KeyboardAnimationCallback.syncKeyboardPosition$default(keyboardAnimationCallback, null, null, 3, null);
        keyboardAnimationCallback.destroy();
        ViewGroupKt.removeSelf(reactViewGroup);
        modalAttachedWatcher.view.post(new Runnable() { // from class: com.reactnativekeyboardcontroller.modal.ModalAttachedWatcher$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ModalAttachedWatcher.onEventDispatch$lambda$3$lambda$2(ModalAttachedWatcher.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onEventDispatch$lambda$3$lambda$2(ModalAttachedWatcher modalAttachedWatcher) {
        KeyboardAnimationCallback invoke = modalAttachedWatcher.callback.invoke();
        if (invoke != null) {
            invoke.suspend(false);
        }
    }

    public final void enable() {
        EventDispatcher eventDispatcher = this.eventDispatcher;
        if (eventDispatcher != null) {
            eventDispatcher.addListener(this);
        }
    }

    public final void disable() {
        EventDispatcher eventDispatcher = this.eventDispatcher;
        if (eventDispatcher != null) {
            eventDispatcher.removeListener(this);
        }
    }
}
