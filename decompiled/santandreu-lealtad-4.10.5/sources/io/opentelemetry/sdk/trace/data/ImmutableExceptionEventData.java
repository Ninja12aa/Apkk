package io.opentelemetry.sdk.trace.data;

import io.opentelemetry.api.common.Attributes;

/* loaded from: classes4.dex */
abstract class ImmutableExceptionEventData implements ExceptionEventData {
    private static final String EXCEPTION_EVENT_NAME = "exception";

    @Override // io.opentelemetry.sdk.trace.data.EventData
    public final String getName() {
        return "exception";
    }

    static ExceptionEventData create(long j, Throwable th, Attributes attributes, int i) {
        return new AutoValue_ImmutableExceptionEventData(attributes, j, i, th);
    }

    ImmutableExceptionEventData() {
    }
}
