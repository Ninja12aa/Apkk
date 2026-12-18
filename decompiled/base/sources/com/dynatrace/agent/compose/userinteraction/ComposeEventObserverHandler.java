package com.dynatrace.agent.compose.userinteraction;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ComposeEventObserver.kt */
/* loaded from: classes.dex */
public final class ComposeEventObserverHandler {
    public static final ComposeEventObserverHandler INSTANCE = new ComposeEventObserverHandler();
    private static final Set observers = new LinkedHashSet();

    private ComposeEventObserverHandler() {
    }

    public final void subscribe(ComposeEventObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        observers.add(observer);
    }

    public final void unsubscribe(ComposeEventObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        observers.remove(observer);
    }
}
