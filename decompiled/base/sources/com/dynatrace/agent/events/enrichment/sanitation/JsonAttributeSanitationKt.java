package com.dynatrace.agent.events.enrichment.sanitation;

import com.dynatrace.agent.events.enrichment.EnrichedJsonContainer;
import com.dynatrace.android.agent.util.Utility;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: JsonAttributeSanitation.kt */
/* loaded from: classes.dex */
public final class JsonAttributeSanitationKt {
    private static final Regex keyRegex = new Regex("^[a-zA-Z0-9]+(?:\\.[a-zA-Z][a-zA-Z0-9]*|_[a-zA-Z0-9]+)*$");
    private static final List generationApiFields = CollectionsKt.listOf("duration");
    private static final List modificationApiFields = CollectionsKt.listOf((Object[]) new String[]{"url.full", "exception.stack_trace"});
    private static final List modificationApiFieldsWithAllAvailableSpace = CollectionsKt.listOf("exception.stack_trace");
    private static final AttributeRetentionRule sessionPropertiesNamespace = new AttributeRetentionRule() { // from class: com.dynatrace.agent.events.enrichment.sanitation.JsonAttributeSanitationKt$$ExternalSyntheticLambda0
        @Override // com.dynatrace.agent.events.enrichment.sanitation.AttributeRetentionRule
        public final boolean shouldKeep(JsonAttribute jsonAttribute) {
            boolean sessionPropertiesNamespace$lambda$0;
            sessionPropertiesNamespace$lambda$0 = JsonAttributeSanitationKt.sessionPropertiesNamespace$lambda$0(jsonAttribute);
            return sessionPropertiesNamespace$lambda$0;
        }
    };
    private static final AttributeRetentionRule eventPropertiesNamespace = new AttributeRetentionRule() { // from class: com.dynatrace.agent.events.enrichment.sanitation.JsonAttributeSanitationKt$$ExternalSyntheticLambda1
        @Override // com.dynatrace.agent.events.enrichment.sanitation.AttributeRetentionRule
        public final boolean shouldKeep(JsonAttribute jsonAttribute) {
            boolean eventPropertiesNamespace$lambda$1;
            eventPropertiesNamespace$lambda$1 = JsonAttributeSanitationKt.eventPropertiesNamespace$lambda$1(jsonAttribute);
            return eventPropertiesNamespace$lambda$1;
        }
    };
    private static final AttributeRetentionRule fieldsAllowedInGenerationApi = new AttributeRetentionRule() { // from class: com.dynatrace.agent.events.enrichment.sanitation.JsonAttributeSanitationKt$$ExternalSyntheticLambda2
        @Override // com.dynatrace.agent.events.enrichment.sanitation.AttributeRetentionRule
        public final boolean shouldKeep(JsonAttribute jsonAttribute) {
            boolean fieldsAllowedInGenerationApi$lambda$2;
            fieldsAllowedInGenerationApi$lambda$2 = JsonAttributeSanitationKt.fieldsAllowedInGenerationApi$lambda$2(jsonAttribute);
            return fieldsAllowedInGenerationApi$lambda$2;
        }
    };
    private static final AttributeRetentionRule fieldsAllowedInModificationApi = new AttributeRetentionRule() { // from class: com.dynatrace.agent.events.enrichment.sanitation.JsonAttributeSanitationKt$$ExternalSyntheticLambda3
        @Override // com.dynatrace.agent.events.enrichment.sanitation.AttributeRetentionRule
        public final boolean shouldKeep(JsonAttribute jsonAttribute) {
            boolean fieldsAllowedInModificationApi$lambda$3;
            fieldsAllowedInModificationApi$lambda$3 = JsonAttributeSanitationKt.fieldsAllowedInModificationApi$lambda$3(jsonAttribute);
            return fieldsAllowedInModificationApi$lambda$3;
        }
    };
    private static final AttributeSanitizer removeNestedJsonObjectAndArrays = new AttributeSanitizer() { // from class: com.dynatrace.agent.events.enrichment.sanitation.JsonAttributeSanitationKt$$ExternalSyntheticLambda4
        @Override // com.dynatrace.agent.events.enrichment.sanitation.AttributeSanitizer
        public final JsonAttribute sanitize(JsonAttribute jsonAttribute) {
            JsonAttribute removeNestedJsonObjectAndArrays$lambda$4;
            removeNestedJsonObjectAndArrays$lambda$4 = JsonAttributeSanitationKt.removeNestedJsonObjectAndArrays$lambda$4(jsonAttribute);
            return removeNestedJsonObjectAndArrays$lambda$4;
        }
    };
    private static final AttributeSanitizer removeAttributeWithExceedingKeySize = new AttributeSanitizer() { // from class: com.dynatrace.agent.events.enrichment.sanitation.JsonAttributeSanitationKt$$ExternalSyntheticLambda5
        @Override // com.dynatrace.agent.events.enrichment.sanitation.AttributeSanitizer
        public final JsonAttribute sanitize(JsonAttribute jsonAttribute) {
            JsonAttribute removeAttributeWithExceedingKeySize$lambda$5;
            removeAttributeWithExceedingKeySize$lambda$5 = JsonAttributeSanitationKt.removeAttributeWithExceedingKeySize$lambda$5(jsonAttribute);
            return removeAttributeWithExceedingKeySize$lambda$5;
        }
    };
    private static final AttributeSanitizer removeAttributesWithInvalidKeys = new AttributeSanitizer() { // from class: com.dynatrace.agent.events.enrichment.sanitation.JsonAttributeSanitationKt$$ExternalSyntheticLambda6
        @Override // com.dynatrace.agent.events.enrichment.sanitation.AttributeSanitizer
        public final JsonAttribute sanitize(JsonAttribute jsonAttribute) {
            JsonAttribute removeAttributesWithInvalidKeys$lambda$6;
            removeAttributesWithInvalidKeys$lambda$6 = JsonAttributeSanitationKt.removeAttributesWithInvalidKeys$lambda$6(jsonAttribute);
            return removeAttributesWithInvalidKeys$lambda$6;
        }
    };

    public static final List<String> getGenerationApiFields() {
        return generationApiFields;
    }

    public static final List<String> getModificationApiFields() {
        return modificationApiFields;
    }

    public static final List<String> getModificationApiFieldsWithAllAvailableSpace() {
        return modificationApiFieldsWithAllAvailableSpace;
    }

    public static final AttributeRetentionRule getSessionPropertiesNamespace() {
        return sessionPropertiesNamespace;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean sessionPropertiesNamespace$lambda$0(JsonAttribute jsonAttribute) {
        Intrinsics.checkNotNullParameter(jsonAttribute, "jsonAttribute");
        return StringsKt.startsWith$default(jsonAttribute.getKey(), "session_properties.", false, 2, (Object) null);
    }

    public static final AttributeRetentionRule getEventPropertiesNamespace() {
        return eventPropertiesNamespace;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean eventPropertiesNamespace$lambda$1(JsonAttribute jsonAttribute) {
        Intrinsics.checkNotNullParameter(jsonAttribute, "jsonAttribute");
        return StringsKt.startsWith$default(jsonAttribute.getKey(), "event_properties.", false, 2, (Object) null);
    }

    public static final AttributeRetentionRule getFieldsAllowedInGenerationApi() {
        return fieldsAllowedInGenerationApi;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean fieldsAllowedInGenerationApi$lambda$2(JsonAttribute jsonAttribute) {
        Intrinsics.checkNotNullParameter(jsonAttribute, "jsonAttribute");
        return generationApiFields.contains(jsonAttribute.getKey());
    }

    public static final AttributeRetentionRule getFieldsAllowedInModificationApi() {
        return fieldsAllowedInModificationApi;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean fieldsAllowedInModificationApi$lambda$3(JsonAttribute jsonAttribute) {
        Intrinsics.checkNotNullParameter(jsonAttribute, "jsonAttribute");
        return modificationApiFields.contains(jsonAttribute.getKey());
    }

    public static final AttributeSanitizer getRemoveNestedJsonObjectAndArrays() {
        return removeNestedJsonObjectAndArrays;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JsonAttribute removeNestedJsonObjectAndArrays$lambda$4(JsonAttribute jsonAttribute) {
        Intrinsics.checkNotNullParameter(jsonAttribute, "jsonAttribute");
        if (!(jsonAttribute.getValue() instanceof JSONObject) && !(jsonAttribute.getValue() instanceof JSONArray)) {
            return jsonAttribute;
        }
        Utility.devLog("dtxEnrichment", "sanitation: key '" + jsonAttribute.getKey() + "' is a nested object or array and thus dropped");
        return null;
    }

    public static final AttributeSanitizer getRemoveAttributeWithExceedingKeySize() {
        return removeAttributeWithExceedingKeySize;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JsonAttribute removeAttributeWithExceedingKeySize$lambda$5(JsonAttribute jsonAttribute) {
        Intrinsics.checkNotNullParameter(jsonAttribute, "jsonAttribute");
        if (jsonAttribute.getKey().length() <= 100) {
            return jsonAttribute;
        }
        Utility.devLog("dtxEnrichment", "sanitation: dropped a key because it was too long; limit: 100; actual length: " + jsonAttribute.getKey().length() + "; key: '" + jsonAttribute.getKey() + '\'');
        return null;
    }

    public static final AttributeSanitizer getRemoveAttributesWithInvalidKeys() {
        return removeAttributesWithInvalidKeys;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JsonAttribute removeAttributesWithInvalidKeys$lambda$6(JsonAttribute jsonAttribute) {
        Intrinsics.checkNotNullParameter(jsonAttribute, "jsonAttribute");
        if (keyRegex.matchEntire(jsonAttribute.getKey()) != null) {
            return jsonAttribute;
        }
        Utility.devLog("dtxEnrichment", "sanitation: dropped a key because it does not conform to expected pattern; key: " + jsonAttribute.getKey());
        return null;
    }

    public static /* synthetic */ AttributeSanitizer trimTooLongStringValues$default(int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 5000;
        }
        return trimTooLongStringValues(i);
    }

    public static final AttributeSanitizer trimTooLongStringValues(final int i) {
        return new AttributeSanitizer() { // from class: com.dynatrace.agent.events.enrichment.sanitation.JsonAttributeSanitationKt$$ExternalSyntheticLambda9
            @Override // com.dynatrace.agent.events.enrichment.sanitation.AttributeSanitizer
            public final JsonAttribute sanitize(JsonAttribute jsonAttribute) {
                JsonAttribute trimTooLongStringValues$lambda$7;
                trimTooLongStringValues$lambda$7 = JsonAttributeSanitationKt.trimTooLongStringValues$lambda$7(i, jsonAttribute);
                return trimTooLongStringValues$lambda$7;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JsonAttribute trimTooLongStringValues$lambda$7(int i, JsonAttribute jsonAttribute) {
        Intrinsics.checkNotNullParameter(jsonAttribute, "jsonAttribute");
        if (!isPrimitive(jsonAttribute.getValue())) {
            String obj = jsonAttribute.getValue().toString();
            int max = Math.max(i, 5000);
            if (obj.length() >= max) {
                Utility.devLog("dtxEnrichment", "sanitation: value of key '" + jsonAttribute.getKey() + "' is too long and thus is trimmed; original length: " + obj.length() + "; ");
                return new JsonAttribute(jsonAttribute.getKey(), StringsKt.take(obj, max));
            }
        }
        return jsonAttribute;
    }

    public static final AttributeSanitizer removeAllAttributes(final AttributeRetentionRule[] keep) {
        Intrinsics.checkNotNullParameter(keep, "keep");
        return new AttributeSanitizer() { // from class: com.dynatrace.agent.events.enrichment.sanitation.JsonAttributeSanitationKt$$ExternalSyntheticLambda8
            @Override // com.dynatrace.agent.events.enrichment.sanitation.AttributeSanitizer
            public final JsonAttribute sanitize(JsonAttribute jsonAttribute) {
                JsonAttribute removeAllAttributes$lambda$9;
                removeAllAttributes$lambda$9 = JsonAttributeSanitationKt.removeAllAttributes$lambda$9(keep, jsonAttribute);
                return removeAllAttributes$lambda$9;
            }
        };
    }

    public static final SanitationContext trimFields(SanitationContext sanitationContext, final String namespace) {
        Intrinsics.checkNotNullParameter(sanitationContext, "<this>");
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Iterator<String> keys = sanitationContext.getSanitizedJson().keys();
        Intrinsics.checkNotNullExpressionValue(keys, "keys(...)");
        List list = SequencesKt.toList(SequencesKt.sorted(SequencesKt.filter(SequencesKt.asSequence(keys), new Function1() { // from class: com.dynatrace.agent.events.enrichment.sanitation.JsonAttributeSanitationKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean trimFields$lambda$10;
                trimFields$lambda$10 = JsonAttributeSanitationKt.trimFields$lambda$10(namespace, (String) obj);
                return Boolean.valueOf(trimFields$lambda$10);
            }
        })));
        if (list.size() > 50) {
            ArrayList arrayList = new ArrayList();
            ListIterator listIterator = list.listIterator(50);
            while (listIterator.hasNext()) {
                String str = (String) listIterator.next();
                Object remove = sanitationContext.getSanitizedJson().remove(str);
                Intrinsics.checkNotNull(remove);
                Intrinsics.checkNotNull(str);
                arrayList.add(new JsonAttribute(str, remove));
            }
            Utility.devLog("dtxEnrichment", "sanitation: json contains too many attributes in " + namespace + " namespace : " + list.size() + "; dropped attributes: " + arrayList);
            sanitationContext.getDroppedCustomAttributes().addAll(arrayList);
        }
        return sanitationContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean trimFields$lambda$10(String str, String str2) {
        Intrinsics.checkNotNull(str2);
        return StringsKt.startsWith$default(str2, str, false, 2, (Object) null);
    }

    public static final void trimTooLongStringValues(EnrichedJsonContainer enrichedJsonContainer) {
        Intrinsics.checkNotNullParameter(enrichedJsonContainer, "<this>");
        Iterator<String> keys = enrichedJsonContainer.getEnrichedJson().keys();
        while (keys.hasNext()) {
            String next = keys.next();
            if (!Intrinsics.areEqual(next, "exception.stack_trace")) {
                Object obj = enrichedJsonContainer.getEnrichedJson().get(next);
                if (obj instanceof String) {
                    String str = (String) obj;
                    if (str.length() > 5000) {
                        Utility.devLog("dtxEnrichment", "sanitation: value of key '" + next + "' is too long and thus is trimmed; original length: " + str.length() + "; ");
                        enrichedJsonContainer.getEnrichedJson().put(next, StringsKt.take(str, 5000));
                    }
                }
            }
        }
    }

    private static final boolean isPrimitive(Object obj) {
        return (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Float) || (obj instanceof Double) || (obj instanceof Boolean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JsonAttribute removeAllAttributes$lambda$9(AttributeRetentionRule[] attributeRetentionRuleArr, JsonAttribute jsonAttribute) {
        Intrinsics.checkNotNullParameter(jsonAttribute, "jsonAttribute");
        for (AttributeRetentionRule attributeRetentionRule : attributeRetentionRuleArr) {
            if (attributeRetentionRule.shouldKeep(jsonAttribute)) {
                return jsonAttribute;
            }
        }
        Utility.devLog("dtxEnrichment", "sanitation: key '" + jsonAttribute.getKey() + "' is outside of allowed namespace and thus dropped");
        return null;
    }
}
