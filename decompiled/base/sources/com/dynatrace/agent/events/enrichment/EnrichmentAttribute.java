package com.dynatrace.agent.events.enrichment;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: EnrichmentAttribute.kt */
/* loaded from: classes.dex */
public final class EnrichmentAttribute {
    private final String key;
    private final Object value;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnrichmentAttribute)) {
            return false;
        }
        EnrichmentAttribute enrichmentAttribute = (EnrichmentAttribute) obj;
        return Intrinsics.areEqual(this.key, enrichmentAttribute.key) && Intrinsics.areEqual(this.value, enrichmentAttribute.value);
    }

    public int hashCode() {
        return (this.key.hashCode() * 31) + this.value.hashCode();
    }

    public String toString() {
        return "EnrichmentAttribute(key=" + this.key + ", value=" + this.value + ')';
    }

    public EnrichmentAttribute(String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.key = key;
        this.value = value;
    }

    public final String getKey() {
        return this.key;
    }

    public final Object getValue() {
        return this.value;
    }
}
