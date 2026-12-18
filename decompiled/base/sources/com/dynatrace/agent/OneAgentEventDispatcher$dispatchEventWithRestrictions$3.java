package com.dynatrace.agent;

import com.dynatrace.agent.events.enrichment.sanitation.SanitationContext;
import com.dynatrace.agent.events.enrichment.sanitation.SanitationStrategiesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: OneAgentEventDispatcher.kt */
/* loaded from: classes.dex */
/* synthetic */ class OneAgentEventDispatcher$dispatchEventWithRestrictions$3 extends FunctionReferenceImpl implements Function1 {
    public static final OneAgentEventDispatcher$dispatchEventWithRestrictions$3 INSTANCE = new OneAgentEventDispatcher$dispatchEventWithRestrictions$3();

    OneAgentEventDispatcher$dispatchEventWithRestrictions$3() {
        super(1, SanitationStrategiesKt.class, "sanitizeRumEvent", "sanitizeRumEvent(Lorg/json/JSONObject;)Lcom/dynatrace/agent/events/enrichment/sanitation/SanitationContext;", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final SanitationContext invoke(JSONObject p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return SanitationStrategiesKt.sanitizeRumEvent(p0);
    }
}
