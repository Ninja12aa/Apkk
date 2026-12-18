package com.dynatrace.agent.userinteraction.model;

import android.view.View;
import android.view.ViewGroup;
import com.dynatrace.agent.compose.userinteraction.model.ComposeTouchEvent;
import java.util.List;

/* compiled from: TouchUserInteractionGenerator.kt */
/* loaded from: classes.dex */
public interface TouchUserInteractionGenerator {
    TouchUserInteraction generateCompose(TouchEvent touchEvent, ComposeTouchEvent composeTouchEvent);

    TouchUserInteraction generateNative(List list, ViewGroup viewGroup, View view);
}
