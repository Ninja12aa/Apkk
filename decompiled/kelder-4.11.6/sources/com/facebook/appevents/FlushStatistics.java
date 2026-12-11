package com.facebook.appevents;

import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class FlushStatistics {
    private int numEvents;
    private FlushResult result = FlushResult.SUCCESS;

    public final int getNumEvents() {
        return this.numEvents;
    }

    public final FlushResult getResult() {
        return this.result;
    }

    public final void setNumEvents(int i5) {
        this.numEvents = i5;
    }

    public final void setResult(FlushResult flushResult) {
        l.f(flushResult, "<set-?>");
        this.result = flushResult;
    }
}
