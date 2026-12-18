package com.dynatrace.agent.view;

import com.dynatrace.agent.common.time.TimeProvider;
import com.dynatrace.android.agent.util.Utility;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NavigationTracker.kt */
/* loaded from: classes.dex */
public final class NavigationTracker {
    private final AtomicReference activeNavigation;
    private final TimeProvider timeProvider;

    public NavigationTracker(TimeProvider timeProvider) {
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        this.timeProvider = timeProvider;
        this.activeNavigation = new AtomicReference(null);
    }

    public final NavigationEvent getActiveNavigation() {
        return (NavigationEvent) this.activeNavigation.get();
    }

    public final synchronized NavigationEvent startNavigation(String str, String str2, boolean z) {
        NavigationEvent navigationEvent;
        try {
            if (((NavigationEvent) this.activeNavigation.get()) != null) {
                Utility.devLog("dtxNavigation", "Replacing active navigation with a new one");
            }
            navigationEvent = new NavigationEvent(str, str2, this.timeProvider.millisSinceEpoch(), z);
            this.activeNavigation.set(navigationEvent);
        } catch (Throwable th) {
            throw th;
        }
        return navigationEvent;
    }

    public final void clearActiveNavigation() {
        this.activeNavigation.set(null);
    }
}
