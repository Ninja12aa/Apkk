package com.dynatrace.agent.userinteraction;

import android.view.MotionEvent;
import android.view.View;
import com.dynatrace.android.agent.useraction.OneAgentUserInteractionManagerBridge;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OneAgentUserInteractionManagerBridgeImpl.kt */
/* loaded from: classes.dex */
public final class OneAgentUserInteractionManagerBridgeImpl implements OneAgentUserInteractionManagerBridge {
    private final OneAgentUserInteractionManager oneAgentUserInteractionManager;

    public OneAgentUserInteractionManagerBridgeImpl(OneAgentUserInteractionManager oneAgentUserInteractionManager) {
        Intrinsics.checkNotNullParameter(oneAgentUserInteractionManager, "oneAgentUserInteractionManager");
        this.oneAgentUserInteractionManager = oneAgentUserInteractionManager;
    }

    @Override // com.dynatrace.android.agent.useraction.OneAgentUserInteractionManagerBridge
    public void onMotionEvent(View rootView, MotionEvent event) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(event, "event");
        this.oneAgentUserInteractionManager.onMotionEvent(rootView, event);
    }

    @Override // com.dynatrace.android.agent.useraction.OneAgentUserInteractionManagerBridge
    public void onViewClick(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.oneAgentUserInteractionManager.onViewClick(view);
    }
}
