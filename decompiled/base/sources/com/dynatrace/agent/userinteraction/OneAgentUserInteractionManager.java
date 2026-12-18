package com.dynatrace.agent.userinteraction;

import android.view.MotionEvent;
import android.view.View;

/* compiled from: OneAgentUserInteractionManager.kt */
/* loaded from: classes.dex */
public interface OneAgentUserInteractionManager {
    void onMotionEvent(View view, MotionEvent motionEvent);

    void onViewClick(View view);
}
