package com.dynatrace.agent.events.enrichment;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: TimeMetricsSupplier.kt */
/* loaded from: classes.dex */
public final class TimeMetricsSupplierKt {
    public static final boolean hasInvalidNumber(JSONObject jSONObject, String key) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (!jSONObject.has(key)) {
            return false;
        }
        Object obj = jSONObject.get(key);
        return (!(obj instanceof Long) || ((Number) obj).longValue() < 0) && (!(obj instanceof Integer) || ((long) ((Number) obj).intValue()) < 0);
    }
}
