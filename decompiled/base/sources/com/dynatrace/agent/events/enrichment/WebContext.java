package com.dynatrace.agent.events.enrichment;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: EnrichmentContext.kt */
/* loaded from: classes.dex */
public final class WebContext extends EnrichmentContext {
    private final JSONObject fields;
    private final boolean hasException;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WebContext)) {
            return false;
        }
        WebContext webContext = (WebContext) obj;
        return Intrinsics.areEqual(this.fields, webContext.fields) && this.hasException == webContext.hasException;
    }

    public int hashCode() {
        JSONObject jSONObject = this.fields;
        return ((jSONObject == null ? 0 : jSONObject.hashCode()) * 31) + Boolean.hashCode(this.hasException);
    }

    public String toString() {
        return "WebContext(fields=" + this.fields + ", hasException=" + this.hasException + ')';
    }

    public final JSONObject getFields() {
        return this.fields;
    }

    public final boolean getHasException() {
        return this.hasException;
    }

    public WebContext(JSONObject jSONObject, boolean z) {
        super(null);
        this.fields = jSONObject;
        this.hasException = z;
    }
}
