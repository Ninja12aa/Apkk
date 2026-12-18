package com.dynatrace.agent.communication;

import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* compiled from: CommunicationManagerImpl.kt */
/* loaded from: classes.dex */
public final class CommunicationManagerImplKt {
    private static final long DEFAULT_SCHEDULING_TIME;

    static {
        Duration.Companion companion = Duration.Companion;
        DEFAULT_SCHEDULING_TIME = DurationKt.toDuration(120L, DurationUnit.SECONDS);
    }

    public static final long getDEFAULT_SCHEDULING_TIME() {
        return DEFAULT_SCHEDULING_TIME;
    }
}
