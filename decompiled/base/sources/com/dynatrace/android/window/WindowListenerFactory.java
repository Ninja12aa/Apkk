package com.dynatrace.android.window;

import android.view.Window;

/* loaded from: classes.dex */
public interface WindowListenerFactory {
    OnKeyEventListener generateOnKeyEventListener();

    OnTouchEventListener generateOnTouchEventListener(Window window);
}
