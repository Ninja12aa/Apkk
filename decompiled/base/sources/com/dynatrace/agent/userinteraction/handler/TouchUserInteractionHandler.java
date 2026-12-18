package com.dynatrace.agent.userinteraction.handler;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.dynatrace.agent.compose.userinteraction.model.ComposeTouchEvent;
import com.dynatrace.agent.storage.preference.ServerConfigurationDataSource;
import com.dynatrace.agent.userinteraction.model.TouchEvent;
import com.dynatrace.agent.userinteraction.model.TouchUserInteraction;
import com.dynatrace.agent.userinteraction.model.TouchUserInteractionGenerator;
import com.dynatrace.agent.userinteraction.model.TouchUserInteractionKt;
import com.dynatrace.agent.userinteraction.util.UserInteractionLogger;
import com.dynatrace.agent.userinteraction.util.UserInteractionTracker;
import com.dynatrace.agent.userinteraction.util.UserInteractionUtilKt;
import com.dynatrace.agent.util.CoroutineHandler;
import com.dynatrace.android.agent.util.Utility;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: TouchUserInteractionHandler.kt */
/* loaded from: classes.dex */
public final class TouchUserInteractionHandler extends CoroutineHandler implements UserInteractionHandler {
    public static final Companion Companion = new Companion(null);
    private ComposeTouchEvent composeTouchEvent;
    private final ServerConfigurationDataSource serverConfigurationDataSource;
    private Job touchEventJob;
    private final TouchUserInteractionGenerator touchUserInteractionGenerator;
    private TouchEvent upTouchEvent;
    private final UserInteractionLogger userInteractionLogger;
    private final UserInteractionTracker userInteractionTracker;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TouchUserInteractionHandler(CoroutineScope coroutineScope, UserInteractionLogger userInteractionLogger, UserInteractionTracker userInteractionTracker, TouchUserInteractionGenerator touchUserInteractionGenerator, ServerConfigurationDataSource serverConfigurationDataSource) {
        super(coroutineScope);
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(userInteractionLogger, "userInteractionLogger");
        Intrinsics.checkNotNullParameter(userInteractionTracker, "userInteractionTracker");
        Intrinsics.checkNotNullParameter(touchUserInteractionGenerator, "touchUserInteractionGenerator");
        Intrinsics.checkNotNullParameter(serverConfigurationDataSource, "serverConfigurationDataSource");
        this.userInteractionLogger = userInteractionLogger;
        this.userInteractionTracker = userInteractionTracker;
        this.touchUserInteractionGenerator = touchUserInteractionGenerator;
        this.serverConfigurationDataSource = serverConfigurationDataSource;
    }

    public final void onMotionEvent$com_dynatrace_agent_release(final View rootView, MotionEvent event) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(event, "event");
        if (rootView instanceof ViewGroup) {
            Job job = this.touchEventJob;
            if (job != null && job.isActive()) {
                processTouchEvents((ViewGroup) rootView, null);
            }
            TouchEvent touchEvent = new TouchEvent(UserInteractionUtilKt.getActionName(event), event.getX(0), event.getY(0));
            this.userInteractionLogger.logTouchEvent$com_dynatrace_agent_release(touchEvent);
            if (event.getAction() == 1) {
                this.upTouchEvent = touchEvent;
                this.touchEventJob = launchWithDelay(500L, new Function0() { // from class: com.dynatrace.agent.userinteraction.handler.TouchUserInteractionHandler$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onMotionEvent$lambda$0;
                        onMotionEvent$lambda$0 = TouchUserInteractionHandler.onMotionEvent$lambda$0(TouchUserInteractionHandler.this, rootView);
                        return onMotionEvent$lambda$0;
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMotionEvent$lambda$0(TouchUserInteractionHandler touchUserInteractionHandler, View view) {
        touchUserInteractionHandler.processTouchEvents((ViewGroup) view, null);
        return Unit.INSTANCE;
    }

    public final void onViewClick$com_dynatrace_agent_release(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View rootView = view.getRootView();
        ViewGroup viewGroup = rootView instanceof ViewGroup ? (ViewGroup) rootView : null;
        if (viewGroup == null) {
            return;
        }
        processTouchEvents(viewGroup, view);
    }

    public final void onComposeTouch$com_dynatrace_agent_release(ComposeTouchEvent composeTouchEvent) {
        Intrinsics.checkNotNullParameter(composeTouchEvent, "composeTouchEvent");
        this.composeTouchEvent = composeTouchEvent;
    }

    private final void processTouchEvents(ViewGroup viewGroup, View view) {
        TouchUserInteraction generateNative;
        if (!this.serverConfigurationDataSource.getServerConfiguration().isTouchUserInteractionEnabled()) {
            Utility.devLog("dtxUserInteraction", "Touch User Interaction cannot be tracked, userInteractions config disabled for touches");
            return;
        }
        Job job = this.touchEventJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
        if (viewGroup != null) {
            TouchEvent touchEvent = this.upTouchEvent;
            if (touchEvent == null) {
                return;
            }
            ComposeTouchEvent composeTouchEvent = this.composeTouchEvent;
            if (composeTouchEvent == null || (generateNative = this.touchUserInteractionGenerator.generateCompose(touchEvent, composeTouchEvent)) == null) {
                generateNative = this.touchUserInteractionGenerator.generateNative(CollectionsKt.listOf(touchEvent), viewGroup, view);
            }
            if (generateNative != null) {
                this.userInteractionLogger.logTouchUserInteraction$com_dynatrace_agent_release(generateNative);
                this.userInteractionTracker.track$com_dynatrace_agent_release(TouchUserInteractionKt.toJSONObject(generateNative));
            }
        }
        this.upTouchEvent = null;
        this.composeTouchEvent = null;
    }

    /* compiled from: TouchUserInteractionHandler.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
