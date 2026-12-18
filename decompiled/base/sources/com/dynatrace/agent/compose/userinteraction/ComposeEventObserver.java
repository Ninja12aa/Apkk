package com.dynatrace.agent.compose.userinteraction;

import com.dynatrace.agent.compose.userinteraction.model.ComposeTouchEvent;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ComposeEventObserver.kt */
/* loaded from: classes.dex */
public interface ComposeEventObserver {

    /* compiled from: ComposeEventObserver.kt */
    /* loaded from: classes.dex */
    public static final class DefaultImpls {
        public static void onTouch(ComposeEventObserver composeEventObserver, ComposeTouchEvent composeTouchEvent) {
            Intrinsics.checkNotNullParameter(composeTouchEvent, "composeTouchEvent");
        }
    }

    void onTouch(ComposeTouchEvent composeTouchEvent);
}
