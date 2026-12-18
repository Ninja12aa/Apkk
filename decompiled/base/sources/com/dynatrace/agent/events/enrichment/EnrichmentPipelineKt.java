package com.dynatrace.agent.events.enrichment;

import com.dynatrace.agent.api.EventModifier;
import com.dynatrace.agent.events.enrichment.merge.ModifiedJsonMerger;
import com.dynatrace.agent.events.enrichment.sanitation.JsonAttributeSanitationKt;
import com.dynatrace.agent.storage.preference.MetricsData;
import com.dynatrace.android.agent.util.Utility;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: EnrichmentPipeline.kt */
/* loaded from: classes.dex */
public final class EnrichmentPipelineKt {
    public static final JSONObject enrichRumEvent(JSONObject rumEvent, AttributeAggregator overridableAttributeAggregator, AttributeAggregator protectedAttributeAggregator, ConcurrentLinkedQueue eventModifiers, EnrichmentContext enrichmentContext) {
        Intrinsics.checkNotNullParameter(rumEvent, "rumEvent");
        Intrinsics.checkNotNullParameter(overridableAttributeAggregator, "overridableAttributeAggregator");
        Intrinsics.checkNotNullParameter(protectedAttributeAggregator, "protectedAttributeAggregator");
        Intrinsics.checkNotNullParameter(eventModifiers, "eventModifiers");
        Utility.devLog("dtxEnrichment", "rum event: " + rumEvent);
        EnrichedJsonContainer enrichJsonWithAttributes = enrichJsonWithAttributes(rumEvent, overridableAttributeAggregator.aggregatedAttributes());
        EnrichedJsonContainer copy$default = EnrichedJsonContainer.copy$default(enrichJsonWithAttributes, integrateProtectedAttributes(enrichJsonWithAttributes, protectedAttributeAggregator.aggregatedAttributes()), null, 2, null);
        JsonAttributeSanitationKt.trimTooLongStringValues(copy$default);
        Utility.devLog("dtxEnrichment", "rum event after basic enrichment: overridden attributes: " + enrichJsonWithAttributes.getOverriddenAttributes() + "; event: " + enrichJsonWithAttributes.getEnrichedJson());
        EnrichedJsonContainer modifyEvent = modifyEvent(copy$default, enrichmentContext, eventModifiers);
        if (modifyEvent == null) {
            return null;
        }
        Utility.devLog("dtxEnrichment", "rum event after modifications: overridden attributes: " + modifyEvent.getOverriddenAttributes() + "; event: " + modifyEvent.getEnrichedJson());
        JSONObject integrateOverriddenKeys = integrateOverriddenKeys(modifyEvent);
        ensureEventPropertiesCharacteristic(integrateOverriddenKeys);
        Utility.devLog("dtxEnrichment", "rum event after full enrichment: " + integrateOverriddenKeys);
        return integrateOverriddenKeys;
    }

    private static final EnrichedJsonContainer modifyEvent(EnrichedJsonContainer enrichedJsonContainer, EnrichmentContext enrichmentContext, ConcurrentLinkedQueue concurrentLinkedQueue) {
        if (!(enrichmentContext instanceof WebContext)) {
            if (enrichmentContext != null) {
                throw new NoWhenBranchMatchedException();
            }
            return applyModifications(enrichedJsonContainer, concurrentLinkedQueue);
        }
        WebContext webContext = (WebContext) enrichmentContext;
        if (webContext.getFields() == null) {
            Utility.devLog("dtxEnrichment", "rum event modification: dropping event because enrichment context has no fields");
            return null;
        }
        return applyModifications(applyModificationsWithEnrichmentFields(enrichedJsonContainer, webContext.getFields(), webContext.getHasException()), concurrentLinkedQueue);
    }

    public static final EnrichedJsonContainer enrichJsonWithAttributes(JSONObject inputJson, Map enrichmentAttributes) {
        Intrinsics.checkNotNullParameter(inputJson, "inputJson");
        Intrinsics.checkNotNullParameter(enrichmentAttributes, "enrichmentAttributes");
        JSONObject deepCopy = JsonObjectExtensionsKt.deepCopy(inputJson);
        List findExistingOverriddenKeys = findExistingOverriddenKeys(deepCopy);
        deepCopy.remove("dt.support.api.overridden_fields");
        for (Map.Entry entry : enrichmentAttributes.entrySet()) {
            String str = (String) entry.getKey();
            EnrichmentAttribute enrichmentAttribute = (EnrichmentAttribute) entry.getValue();
            Object opt = deepCopy.opt(str);
            if (opt != null && !opt.equals(enrichmentAttribute.getValue())) {
                Utility.devLog("dtxEnrichment", "auto-enrichment value overwritten: " + enrichmentAttribute + " is overwritten with custom value: " + opt);
                if (JsonAttributeSanitationKt.getGenerationApiFields().contains(str)) {
                    addUniqueByKey(findExistingOverriddenKeys, enrichmentAttribute);
                }
            } else {
                deepCopy.put(str, enrichmentAttribute.getValue());
            }
        }
        return new EnrichedJsonContainer(deepCopy, findExistingOverriddenKeys);
    }

    public static final List findExistingOverriddenKeys(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        JSONArray optJSONArray = json.optJSONArray("dt.support.api.overridden_fields");
        if (optJSONArray == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        int length = optJSONArray.length();
        for (int i = 0; i < length; i++) {
            if (optJSONArray.get(i) instanceof String) {
                String string = optJSONArray.getString(i);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                arrayList.add(new EnrichmentAttribute(string, "unknown"));
            } else {
                Utility.devLog("dtxEnrichment", "dropped existing overridden_key because it was no String: " + optJSONArray.get(i));
            }
        }
        return arrayList;
    }

    public static final JSONObject integrateOverriddenKeys(EnrichedJsonContainer jsonContainer) {
        Intrinsics.checkNotNullParameter(jsonContainer, "jsonContainer");
        JSONObject enrichedJson = jsonContainer.getEnrichedJson();
        if (enrichedJson.remove("dt.support.api.overridden_fields") != null) {
            Utility.devLog("dtxEnrichment", "protected attribute integration: encountered key 'dt.support.api.overridden_fields' which is protected and will be removed");
        }
        List overriddenAttributes = jsonContainer.getOverriddenAttributes();
        if (overriddenAttributes.isEmpty()) {
            return enrichedJson;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(overriddenAttributes, 10));
        Iterator it = overriddenAttributes.iterator();
        while (it.hasNext()) {
            arrayList.add(((EnrichmentAttribute) it.next()).getKey());
        }
        JSONObject put = enrichedJson.put("dt.support.api.overridden_fields", new JSONArray((Collection) arrayList));
        Intrinsics.checkNotNull(put);
        return put;
    }

    public static final JSONObject integrateProtectedAttributes(EnrichedJsonContainer jsonContainer, Map protectedAttributes) {
        Intrinsics.checkNotNullParameter(jsonContainer, "jsonContainer");
        Intrinsics.checkNotNullParameter(protectedAttributes, "protectedAttributes");
        JSONObject enrichedJson = jsonContainer.getEnrichedJson();
        for (Map.Entry entry : protectedAttributes.entrySet()) {
            String str = (String) entry.getKey();
            EnrichmentAttribute enrichmentAttribute = (EnrichmentAttribute) entry.getValue();
            if (enrichedJson.has(str)) {
                Utility.devLog("dtxEnrichment", "protected attribute integration: encountered key '" + str + "' which is protected and will be overwritten with " + enrichmentAttribute);
            }
            enrichedJson.put(str, enrichmentAttribute.getValue());
        }
        return enrichedJson;
    }

    public static final EnrichedJsonContainer applyModifications(EnrichedJsonContainer enrichedJsonContainer, ConcurrentLinkedQueue modifiers) {
        Intrinsics.checkNotNullParameter(enrichedJsonContainer, "enrichedJsonContainer");
        Intrinsics.checkNotNullParameter(modifiers, "modifiers");
        if (modifiers.isEmpty()) {
            return enrichedJsonContainer;
        }
        Utility.devLog("dtxEnrichment", "apply modifications: with " + modifiers.size() + " modifier(s)");
        JSONObject deepCopy = JsonObjectExtensionsKt.deepCopy(enrichedJsonContainer.getEnrichedJson());
        Iterator it = modifiers.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        boolean z = false;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            EventModifier eventModifier = (EventModifier) it.next();
            try {
                deepCopy = eventModifier.modifyEvent(deepCopy);
            } catch (Exception unused) {
                Utility.devLog("dtxEnrichment", "apply modifications: event modifier caused exception. EventModifier: " + Reflection.getOrCreateKotlinClass(eventModifier.getClass()).getSimpleName());
                z = true;
            }
            if (deepCopy == null) {
                Utility.devLog("dtxEnrichment", "apply modifications: event dropped by event modifier. EventModifier: " + Reflection.getOrCreateKotlinClass(eventModifier.getClass()).getSimpleName());
                break;
            }
        }
        if (deepCopy == null) {
            return null;
        }
        return mergeFields(enrichedJsonContainer, deepCopy, z, JsonObjectExtensionsKt.hasCharacteristic(enrichedJsonContainer.getEnrichedJson(), "characteristics.has_session_properties"));
    }

    public static final EnrichedJsonContainer applyModificationsWithEnrichmentFields(EnrichedJsonContainer enrichedJsonContainer, JSONObject enrichmentFields, boolean z) {
        Intrinsics.checkNotNullParameter(enrichedJsonContainer, "enrichedJsonContainer");
        Intrinsics.checkNotNullParameter(enrichmentFields, "enrichmentFields");
        JSONObject deepCopy = JsonObjectExtensionsKt.deepCopy(enrichedJsonContainer.getEnrichedJson());
        JsonObjectExtensionsKt.putAllAttributesOf$default(deepCopy, enrichmentFields, null, 2, null);
        return mergeFields$default(enrichedJsonContainer, deepCopy, z, false, 8, null);
    }

    static /* synthetic */ EnrichedJsonContainer mergeFields$default(EnrichedJsonContainer enrichedJsonContainer, JSONObject jSONObject, boolean z, boolean z2, int i, Object obj) {
        if ((i & 8) != 0) {
            z2 = false;
        }
        return mergeFields(enrichedJsonContainer, jSONObject, z, z2);
    }

    private static final EnrichedJsonContainer mergeFields(EnrichedJsonContainer enrichedJsonContainer, JSONObject jSONObject, boolean z, boolean z2) {
        EnrichedJsonContainer merge = new ModifiedJsonMerger(enrichedJsonContainer, z2).merge(jSONObject);
        if (z) {
            merge.getEnrichedJson().put("dt.support.api.has_enrich_exception", true);
        }
        return merge;
    }

    private static final void addUniqueByKey(List list, EnrichmentAttribute enrichmentAttribute) {
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (Intrinsics.areEqual(((EnrichmentAttribute) it.next()).getKey(), enrichmentAttribute.getKey())) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            Utility.devLog("dtxEnrichment", "key '" + enrichmentAttribute.getKey() + "' already in overridden keys list. Replacing it.");
            list.set(i, enrichmentAttribute);
            return;
        }
        list.add(enrichmentAttribute);
    }

    public static final List collectStoredMetricsSuppliers(MetricsData metricsData) {
        Intrinsics.checkNotNullParameter(metricsData, "metricsData");
        return CollectionsKt.listOf(new StoredMetricsSupplier(metricsData));
    }

    public static final List collectCachedMetricsSuppliers(MetricsData metricsCache) {
        Intrinsics.checkNotNullParameter(metricsCache, "metricsCache");
        return CollectionsKt.listOf(new CachedMetricsSupplier(metricsCache));
    }

    public static final void ensureEventPropertiesCharacteristic(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (JsonObjectExtensionsKt.hasKeyIn(jSONObject, "event_properties.") && !JsonObjectExtensionsKt.hasCharacteristic(jSONObject, "characteristics.has_event_properties")) {
            jSONObject.put("characteristics.has_event_properties", true);
        } else {
            if (!JsonObjectExtensionsKt.hasCharacteristic(jSONObject, "characteristics.has_event_properties") || JsonObjectExtensionsKt.hasKeyIn(jSONObject, "event_properties.")) {
                return;
            }
            jSONObject.remove("characteristics.has_event_properties");
        }
    }
}
