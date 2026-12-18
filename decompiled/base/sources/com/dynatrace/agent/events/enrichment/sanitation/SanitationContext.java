package com.dynatrace.agent.events.enrichment.sanitation;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: AttributeSanitizer.kt */
/* loaded from: classes.dex */
public final class SanitationContext {
    private final List droppedAttributes;
    private final List droppedCustomAttributes;
    private final JSONObject sanitizedJson;

    public SanitationContext(JSONObject sanitizedJson, List droppedAttributes, List droppedCustomAttributes) {
        Intrinsics.checkNotNullParameter(sanitizedJson, "sanitizedJson");
        Intrinsics.checkNotNullParameter(droppedAttributes, "droppedAttributes");
        Intrinsics.checkNotNullParameter(droppedCustomAttributes, "droppedCustomAttributes");
        this.sanitizedJson = sanitizedJson;
        this.droppedAttributes = droppedAttributes;
        this.droppedCustomAttributes = droppedCustomAttributes;
    }

    public final JSONObject getSanitizedJson() {
        return this.sanitizedJson;
    }

    public final List getDroppedAttributes() {
        return this.droppedAttributes;
    }

    public final List getDroppedCustomAttributes() {
        return this.droppedCustomAttributes;
    }
}
