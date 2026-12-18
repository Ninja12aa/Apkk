package com.dynatrace.agent.events;

import com.dynatrace.android.agent.util.Utility;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: EventDataCommons.kt */
/* loaded from: classes.dex */
public final class EventBuildingContext {
    private final String builderName;
    private final JSONObject customProperties;
    private boolean hasDroppedCustomProperties;
    private boolean hasNfnValues;
    private final String namespace;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EventBuildingContext(String builderName) {
        this(null, builderName, 1, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(builderName, "builderName");
    }

    public EventBuildingContext(String namespace, String builderName) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Intrinsics.checkNotNullParameter(builderName, "builderName");
        this.namespace = namespace;
        this.builderName = builderName;
        this.customProperties = new JSONObject();
    }

    public /* synthetic */ EventBuildingContext(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "event_properties." : str, str2);
    }

    public final JSONObject getCustomProperties() {
        return this.customProperties;
    }

    public final JSONObject buildAgentProperties() {
        JSONObject jSONObject = new JSONObject();
        if (this.hasDroppedCustomProperties) {
            jSONObject.put("dt.support.api.has_dropped_custom_properties", true);
        }
        if (this.hasNfnValues) {
            jSONObject.put("dt.support.has_nfn_values", true);
        }
        jSONObject.put("characteristics.is_api_reported", true);
        return jSONObject;
    }

    public final void putDuration(long j) {
        this.customProperties.put("duration", j);
    }

    public final void putSafeProperty(String key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!StringsKt.startsWith$default(key, this.namespace, false, 2, (Object) null)) {
            Utility.devLog("dtxEventGeneration", this.builderName + ": dropped property '" + key + "' as it did not start with prefix '" + this.namespace + '\'');
            this.hasDroppedCustomProperties = true;
            return;
        }
        try {
            if (obj == null) {
                this.customProperties.put(key, JSONObject.NULL);
                return;
            }
            if (obj instanceof Double) {
                if (!Double.isNaN(((Number) obj).doubleValue()) && !Double.isInfinite(((Number) obj).doubleValue())) {
                    this.customProperties.put(key, ((Number) obj).doubleValue());
                    return;
                }
                this.customProperties.put(key, JSONObject.NULL);
                this.hasNfnValues = true;
                Unit unit = Unit.INSTANCE;
                return;
            }
            this.customProperties.put(key, obj);
        } catch (JSONException unused) {
            Utility.devLog("dtxEventGeneration", this.builderName + ": dropped property '" + key + "' as it could not be parsed into JSON");
            this.hasDroppedCustomProperties = true;
        }
    }
}
