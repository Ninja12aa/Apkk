package com.dynatrace.agent.communication.network.datasource;

import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* compiled from: NetworkDataSourceImpl.kt */
/* loaded from: classes.dex */
public final class NetworkDataSourceImplKt {
    private static final long TOO_MANY_REQUESTS_DEFAULT_DELAY;

    static {
        Duration.Companion companion = Duration.Companion;
        TOO_MANY_REQUESTS_DEFAULT_DELAY = DurationKt.toDuration(10L, DurationUnit.MINUTES);
    }
}
