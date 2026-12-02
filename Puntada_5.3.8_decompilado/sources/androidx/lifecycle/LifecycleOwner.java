package androidx.lifecycle;

import org.jetbrains.annotations.NotNull;

/* loaded from: classes.dex */
public interface LifecycleOwner {
    @NotNull
    Lifecycle getLifecycle();
}
