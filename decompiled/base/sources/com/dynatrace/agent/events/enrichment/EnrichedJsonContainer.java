package com.dynatrace.agent.events.enrichment;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: EnrichedJsonContainer.kt */
/* loaded from: classes.dex */
public final class EnrichedJsonContainer {
    private final JSONObject enrichedJson;
    private final List overriddenAttributes;

    public static /* synthetic */ EnrichedJsonContainer copy$default(EnrichedJsonContainer enrichedJsonContainer, JSONObject jSONObject, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            jSONObject = enrichedJsonContainer.enrichedJson;
        }
        if ((i & 2) != 0) {
            list = enrichedJsonContainer.overriddenAttributes;
        }
        return enrichedJsonContainer.copy(jSONObject, list);
    }

    public final EnrichedJsonContainer copy(JSONObject enrichedJson, List overriddenAttributes) {
        Intrinsics.checkNotNullParameter(enrichedJson, "enrichedJson");
        Intrinsics.checkNotNullParameter(overriddenAttributes, "overriddenAttributes");
        return new EnrichedJsonContainer(enrichedJson, overriddenAttributes);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnrichedJsonContainer)) {
            return false;
        }
        EnrichedJsonContainer enrichedJsonContainer = (EnrichedJsonContainer) obj;
        return Intrinsics.areEqual(this.enrichedJson, enrichedJsonContainer.enrichedJson) && Intrinsics.areEqual(this.overriddenAttributes, enrichedJsonContainer.overriddenAttributes);
    }

    public int hashCode() {
        return (this.enrichedJson.hashCode() * 31) + this.overriddenAttributes.hashCode();
    }

    public String toString() {
        return "EnrichedJsonContainer(enrichedJson=" + this.enrichedJson + ", overriddenAttributes=" + this.overriddenAttributes + ')';
    }

    public EnrichedJsonContainer(JSONObject enrichedJson, List overriddenAttributes) {
        Intrinsics.checkNotNullParameter(enrichedJson, "enrichedJson");
        Intrinsics.checkNotNullParameter(overriddenAttributes, "overriddenAttributes");
        this.enrichedJson = enrichedJson;
        this.overriddenAttributes = overriddenAttributes;
    }

    public final JSONObject getEnrichedJson() {
        return this.enrichedJson;
    }

    public final List getOverriddenAttributes() {
        return this.overriddenAttributes;
    }
}
