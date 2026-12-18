package com.dynatrace.android.window;

import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class WindowEventSegmentation {
    private final List keyEventListeners;
    private final List touchEventListeners;

    public WindowEventSegmentation(List<OnTouchEventListener> list, List<OnKeyEventListener> list2) {
        this.touchEventListeners = Collections.unmodifiableList(list);
        this.keyEventListeners = Collections.unmodifiableList(list2);
    }

    public List<OnTouchEventListener> getTouchEventListeners() {
        return this.touchEventListeners;
    }

    public List<OnKeyEventListener> getKeyEventListeners() {
        return this.keyEventListeners;
    }
}
