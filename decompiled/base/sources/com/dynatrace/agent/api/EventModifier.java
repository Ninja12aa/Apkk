package com.dynatrace.agent.api;

import org.json.JSONObject;

@FunctionalInterface
/* loaded from: classes.dex */
public interface EventModifier {
    JSONObject modifyEvent(JSONObject jSONObject);
}
