package com.dynatrace.agent.events.enrichment.merge;

import com.dynatrace.agent.events.enrichment.EnrichedJsonContainer;
import com.dynatrace.agent.events.enrichment.EnrichmentAttribute;
import com.dynatrace.agent.events.enrichment.JsonObjectExtensionsKt;
import com.dynatrace.agent.events.enrichment.sanitation.AttributeRetentionRule;
import com.dynatrace.agent.events.enrichment.sanitation.AttributeSanitizer;
import com.dynatrace.agent.events.enrichment.sanitation.JsonAttribute;
import com.dynatrace.agent.events.enrichment.sanitation.JsonAttributeKt;
import com.dynatrace.agent.events.enrichment.sanitation.JsonAttributeSanitationKt;
import com.dynatrace.android.agent.util.Utility;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* compiled from: ModifiedJsonMerger.kt */
/* loaded from: classes.dex */
public final class ModifiedJsonMerger {
    private int addedAttributes;
    private final AttributeRetentionRule allowedNamespace;
    private final JSONObject baseJson;
    private final AttributeSanitizer[] changedAttributeSanitizers;
    private final List droppedAttributes;
    private final List droppedCustomAttributes;
    private final boolean isSessionPropertiesEvent;
    private final AttributeSanitizer[] newAttributeSanitizers;
    private final List overriddenAttributes;

    public ModifiedJsonMerger(EnrichedJsonContainer baseJsonContainer, boolean z) {
        AttributeRetentionRule eventPropertiesNamespace;
        Intrinsics.checkNotNullParameter(baseJsonContainer, "baseJsonContainer");
        this.isSessionPropertiesEvent = z;
        this.baseJson = baseJsonContainer.getEnrichedJson();
        this.overriddenAttributes = CollectionsKt.toMutableList((Collection) baseJsonContainer.getOverriddenAttributes());
        this.droppedAttributes = new ArrayList();
        this.droppedCustomAttributes = new ArrayList();
        if (z) {
            eventPropertiesNamespace = JsonAttributeSanitationKt.getSessionPropertiesNamespace();
        } else {
            eventPropertiesNamespace = JsonAttributeSanitationKt.getEventPropertiesNamespace();
        }
        this.allowedNamespace = eventPropertiesNamespace;
        this.changedAttributeSanitizers = new AttributeSanitizer[]{JsonAttributeSanitationKt.removeAllAttributes(new AttributeRetentionRule[]{eventPropertiesNamespace, JsonAttributeSanitationKt.getFieldsAllowedInModificationApi()}), JsonAttributeSanitationKt.getRemoveNestedJsonObjectAndArrays(), JsonAttributeSanitationKt.trimTooLongStringValues$default(0, 1, null)};
        this.newAttributeSanitizers = new AttributeSanitizer[]{JsonAttributeSanitationKt.removeAllAttributes(new AttributeRetentionRule[]{eventPropertiesNamespace}), JsonAttributeSanitationKt.getRemoveAttributeWithExceedingKeySize(), JsonAttributeSanitationKt.getRemoveAttributesWithInvalidKeys(), JsonAttributeSanitationKt.getRemoveNestedJsonObjectAndArrays(), JsonAttributeSanitationKt.trimTooLongStringValues$default(0, 1, null)};
    }

    private final boolean isTooManyAttributesAdded() {
        return this.addedAttributes >= 50;
    }

    private final AttributeSanitizer[] changedAttributeSanitizersForFieldsWithAllAvailableSpace(int i) {
        return new AttributeSanitizer[]{JsonAttributeSanitationKt.removeAllAttributes(new AttributeRetentionRule[]{this.allowedNamespace, JsonAttributeSanitationKt.getFieldsAllowedInModificationApi()}), JsonAttributeSanitationKt.getRemoveNestedJsonObjectAndArrays(), JsonAttributeSanitationKt.trimTooLongStringValues(i)};
    }

    public final EnrichedJsonContainer merge(JSONObject modifiedJson) {
        Intrinsics.checkNotNullParameter(modifiedJson, "modifiedJson");
        this.overriddenAttributes.addAll(findRemovedAttributes(this.baseJson, modifiedJson));
        Iterator<String> keys = modifiedJson.keys();
        Intrinsics.checkNotNullExpressionValue(keys, "keys(...)");
        for (String str : SequencesKt.sorted(SequencesKt.asSequence(keys))) {
            Object obj = modifiedJson.get(str);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            Object copyJsonValue = JsonObjectExtensionsKt.copyJsonValue(obj);
            Intrinsics.checkNotNull(str);
            JsonAttribute jsonAttribute = new JsonAttribute(str, copyJsonValue);
            if (isNewTo(str, this.baseJson)) {
                mergeNewAttribute(jsonAttribute);
            } else {
                mergeModifiedAttribute(jsonAttribute);
            }
        }
        setHasDroppedFieldsFlags();
        return new EnrichedJsonContainer(this.baseJson, this.overriddenAttributes);
    }

    private final void mergeNewAttribute(JsonAttribute jsonAttribute) {
        if (isTooManyAttributesAdded()) {
            Utility.devLog("dtxEnrichment", "merge modifications: adding more than 50 attributes using event modifiers is not allowed; dropping: '" + jsonAttribute.getKey() + '\'');
            drop(jsonAttribute.getKey());
            return;
        }
        JsonAttribute applySanitizers = JsonAttributeKt.applySanitizers(jsonAttribute, this.newAttributeSanitizers);
        if (applySanitizers != null) {
            addNewAttribute(applySanitizers);
        } else {
            drop(jsonAttribute.getKey());
        }
    }

    private final void mergeModifiedAttribute(JsonAttribute jsonAttribute) {
        AttributeSanitizer[] attributeSanitizerArr;
        if (hasChanged(jsonAttribute, this.baseJson)) {
            if (hasOpenModifiedFieldWithAllAvailableSpace(jsonAttribute)) {
                attributeSanitizerArr = changedAttributeSanitizersForFieldsWithAllAvailableSpace(this.baseJson.get(jsonAttribute.getKey()).toString().length());
            } else {
                attributeSanitizerArr = this.changedAttributeSanitizers;
            }
            JsonAttribute applySanitizers = JsonAttributeKt.applySanitizers(jsonAttribute, attributeSanitizerArr);
            if (applySanitizers != null) {
                overwriteAttribute(jsonAttribute.getKey(), applySanitizers);
                Utility.devLog("dtxEnrichment", "merge modifications: attribute '" + jsonAttribute.getKey() + "' is overwritten by " + applySanitizers);
                return;
            }
            drop(jsonAttribute.getKey());
        }
    }

    private final void setHasDroppedFieldsFlags() {
        if (!this.droppedCustomAttributes.isEmpty()) {
            this.baseJson.put("dt.support.api.has_dropped_custom_properties", true);
        }
        if (this.droppedAttributes.isEmpty()) {
            return;
        }
        this.baseJson.put("dt.support.api.has_dropped_properties", true);
    }

    private final void drop(String str) {
        if (StringsKt.startsWith$default(str, "event_properties.", false, 2, (Object) null) || StringsKt.startsWith$default(str, "session_properties.", false, 2, (Object) null)) {
            this.droppedCustomAttributes.add(str);
        } else {
            this.droppedAttributes.add(str);
        }
    }

    private final void addNewAttribute(JsonAttribute jsonAttribute) {
        JsonObjectExtensionsKt.put(this.baseJson, jsonAttribute);
        this.addedAttributes++;
    }

    private final void overwriteAttribute(String str, JsonAttribute jsonAttribute) {
        Object obj = this.baseJson.get(str);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        EnrichmentAttribute enrichmentAttribute = new EnrichmentAttribute(str, obj);
        JsonObjectExtensionsKt.put(this.baseJson, jsonAttribute);
        this.overriddenAttributes.add(enrichmentAttribute);
    }

    private final boolean isNewTo(String str, JSONObject jSONObject) {
        return !jSONObject.has(str);
    }

    private final boolean hasChanged(JsonAttribute jsonAttribute, JSONObject jSONObject) {
        return !Intrinsics.areEqual(jSONObject.get(jsonAttribute.getKey()), jsonAttribute.getValue());
    }

    private final boolean hasOpenModifiedFieldWithAllAvailableSpace(JsonAttribute jsonAttribute) {
        List<String> modificationApiFieldsWithAllAvailableSpace = JsonAttributeSanitationKt.getModificationApiFieldsWithAllAvailableSpace();
        if (modificationApiFieldsWithAllAvailableSpace != null && modificationApiFieldsWithAllAvailableSpace.isEmpty()) {
            return false;
        }
        Iterator<T> it = modificationApiFieldsWithAllAvailableSpace.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual((String) it.next(), jsonAttribute.getKey())) {
                return true;
            }
        }
        return false;
    }

    private final List findRemovedAttributes(JSONObject jSONObject, JSONObject jSONObject2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<String> keys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(keys, "keys(...)");
        while (keys.hasNext()) {
            String next = keys.next();
            if (!jSONObject2.has(next)) {
                Intrinsics.checkNotNull(next);
                if (isAllowedToBeRemoved(next)) {
                    Object obj = jSONObject.get(next);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    arrayList.add(new EnrichmentAttribute(next, obj));
                    arrayList2.add(next);
                    Utility.devLog("dtxEnrichment", "merge modifications: attribute '" + next + "' has been removed by event modifier");
                } else {
                    Utility.devLog("dtxEnrichment", "merge modifications: removing of protected attribute '" + next + "' is not allowed and thus ignored");
                }
            }
        }
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList2.get(i);
            i++;
            jSONObject.remove((String) obj2);
        }
        return arrayList;
    }

    private final boolean isAllowedToBeRemoved(String str) {
        if (this.isSessionPropertiesEvent) {
            return StringsKt.startsWith$default(str, "session_properties.", false, 2, (Object) null);
        }
        return StringsKt.startsWith$default(str, "event_properties.", false, 2, (Object) null);
    }
}
