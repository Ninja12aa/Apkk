package com.dynatrace.agent.events.enrichment;

import com.dynatrace.agent.events.enrichment.sanitation.AttributeSanitizer;
import com.dynatrace.agent.events.enrichment.sanitation.JsonAttribute;
import com.dynatrace.agent.events.enrichment.sanitation.JsonAttributeKt;
import com.dynatrace.agent.events.enrichment.sanitation.SanitationContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: JsonObjectExtensions.kt */
/* loaded from: classes.dex */
public final class JsonObjectExtensionsKt {
    public static final JSONArray deepCopy(JSONArray jSONArray) {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        JSONArray jSONArray2 = new JSONArray();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object obj = jSONArray.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            jSONArray2.put(copyJsonValue(obj));
        }
        return jSONArray2;
    }

    public static final JSONObject deepCopy(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> keys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(keys, "keys(...)");
        while (keys.hasNext()) {
            String next = keys.next();
            Object obj = jSONObject.get(next);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            jSONObject2.put(next, copyJsonValue(obj));
        }
        return jSONObject2;
    }

    public static final Object copyJsonValue(Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return value instanceof JSONArray ? deepCopy((JSONArray) value) : value instanceof JSONObject ? deepCopy((JSONObject) value) : value;
    }

    public static final SanitationContext sanitizedDeepCopy(JSONObject jSONObject, AttributeSanitizer[] attributeSanitizers) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(attributeSanitizers, "attributeSanitizers");
        JSONObject jSONObject2 = new JSONObject();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<String> keys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(keys, "keys(...)");
        while (keys.hasNext()) {
            String next = keys.next();
            Intrinsics.checkNotNull(next);
            Object obj = jSONObject.get(next);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            JsonAttribute jsonAttribute = new JsonAttribute(next, copyJsonValue(obj));
            JsonAttribute applySanitizers = JsonAttributeKt.applySanitizers(jsonAttribute, attributeSanitizers);
            if (applySanitizers != null) {
                put(jSONObject2, applySanitizers);
            } else if (StringsKt.startsWith$default(next, "event_properties.", false, 2, (Object) null) || StringsKt.startsWith$default(next, "session_properties.", false, 2, (Object) null)) {
                arrayList2.add(jsonAttribute);
            } else {
                arrayList.add(jsonAttribute);
            }
        }
        return new SanitationContext(jSONObject2, arrayList, arrayList2);
    }

    public static final JSONObject put(JSONObject jSONObject, JsonAttribute jsonAttribute) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(jsonAttribute, "jsonAttribute");
        JSONObject put = jSONObject.put(jsonAttribute.getKey(), jsonAttribute.getValue());
        Intrinsics.checkNotNullExpressionValue(put, "put(...)");
        return put;
    }

    public static final boolean hasCharacteristic(JSONObject jSONObject, String key) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            if (jSONObject.has(key)) {
                Object obj = jSONObject.get(key);
                if (obj instanceof Boolean) {
                    return ((Boolean) obj).booleanValue();
                }
            }
        } catch (JSONException unused) {
        }
        return false;
    }

    public static final boolean hasKeyIn(JSONObject jSONObject, String namespace) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Iterator<String> keys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(keys, "keys(...)");
        for (String str : SequencesKt.asSequence(keys)) {
            Intrinsics.checkNotNull(str);
            if (StringsKt.startsWith$default(str, namespace, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ JSONObject putAllAttributesOf$default(JSONObject jSONObject, JSONObject jSONObject2, List list, int i, Object obj) {
        if ((i & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        return putAllAttributesOf(jSONObject, jSONObject2, list);
    }

    public static final JSONObject putAllAttributesOf(JSONObject jSONObject, JSONObject other, List excludes) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        Intrinsics.checkNotNullParameter(excludes, "excludes");
        Iterator<String> keys = other.keys();
        Intrinsics.checkNotNullExpressionValue(keys, "keys(...)");
        while (keys.hasNext()) {
            String next = keys.next();
            if (!excludes.contains(next)) {
                jSONObject.put(next, other.get(next));
            }
        }
        return jSONObject;
    }
}
