package com.dynatrace.android.agent.useraction;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes.dex */
public interface OneAgentUserInteractionManagerBridge {
    void onMotionEvent(View view, MotionEvent motionEvent);

    void onViewClick(View view);
}
