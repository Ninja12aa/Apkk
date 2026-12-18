package com.dynatrace.agent.events.enrichment.sanitation;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: JsonAttribute.kt */
/* loaded from: classes.dex */
public final class JsonAttribute {
    private final String key;
    private final Object value;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JsonAttribute)) {
            return false;
        }
        JsonAttribute jsonAttribute = (JsonAttribute) obj;
        return Intrinsics.areEqual(this.key, jsonAttribute.key) && Intrinsics.areEqual(this.value, jsonAttribute.value);
    }

    public int hashCode() {
        return (this.key.hashCode() * 31) + this.value.hashCode();
    }

    public String toString() {
        return "JsonAttribute(key=" + this.key + ", value=" + this.value + ')';
    }

    public JsonAttribute(String key, Object value) {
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
