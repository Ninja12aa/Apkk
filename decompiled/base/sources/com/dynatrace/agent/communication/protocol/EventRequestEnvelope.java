package com.dynatrace.agent.communication.protocol;

import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* compiled from: EventRequestEnvelope.kt */
/* loaded from: classes.dex */
public final class EventRequestEnvelope {
    public static final EventRequestEnvelope INSTANCE = new EventRequestEnvelope();

    private EventRequestEnvelope() {
    }

    public final int calculateEnvelopeSize(int i) {
        String buildEnvelopeHeader$com_dynatrace_agent_release = buildEnvelopeHeader$com_dynatrace_agent_release(i);
        Charset charset = Charsets.UTF_8;
        byte[] bytes = buildEnvelopeHeader$com_dynatrace_agent_release.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        int length = bytes.length;
        byte[] bytes2 = "]}}".getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        return length + bytes2.length;
    }

    public final String buildEnvelopeHeader$com_dynatrace_agent_release(int i) {
        return "{\"data_version\":" + i + ",\"data\":{\"events\":[";
    }

    public final String getEnvelopeSuffix$com_dynatrace_agent_release() {
        return "]}}";
    }
}
