package io.flutter.embedding.engine.plugins.lifecycle;

import androidx.annotation.Keep;
import androidx.lifecycle.AbstractC0691p;

@Keep
/* loaded from: classes.dex */
public class HiddenLifecycleReference {
    private final AbstractC0691p lifecycle;

    public HiddenLifecycleReference(AbstractC0691p abstractC0691p) {
        this.lifecycle = abstractC0691p;
    }

    public AbstractC0691p getLifecycle() {
        return this.lifecycle;
    }
}
