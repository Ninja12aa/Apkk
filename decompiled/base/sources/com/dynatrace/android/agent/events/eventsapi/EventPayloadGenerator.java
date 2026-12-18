package com.dynatrace.android.agent.events.eventsapi;

import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.util.Utility;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class EventPayloadGenerator {
    private static final String LOGTAG = Global.LOG_PREFIX + "EventPayloadGenerator";
    private final AttributeFilter copyFilter;

    public EventPayloadGenerator(AttributeFilter attributeFilter) {
        this.copyFilter = attributeFilter;
    }

    public String generatePayload(Set<EnrichmentAttribute> set, JSONObject jSONObject, boolean z) {
        String jSONObject2 = enrichPayload(set, shallowJsonCopy(jSONObject), z).toString();
        if (jSONObject2 == null) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, "JSON serialization failed.");
            }
            return null;
        }
        if (jSONObject2.length() <= 16384) {
            return jSONObject2;
        }
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, "Event payload size (" + jSONObject2.length() + " bytes) exceeds the size limit of 16384 bytes");
        }
        return null;
    }

    JSONObject shallowJsonCopy(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            try {
                if (this.copyFilter.keepAttribute(next)) {
                    jSONObject2.put(next, jSONObject.get(next));
                } else if (Global.DEBUG) {
                    Utility.zlogD(LOGTAG, "Found reserved attribute \"" + next + "\" in the JSON payload. This attribute is removed from the JSON payload.");
                }
            } catch (JSONException e) {
                if (Global.DEBUG) {
                    Utility.zlogD(LOGTAG, "Unexpected JSON error", e);
                }
            }
        }
        return jSONObject2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:4|(4:30|31|32|(4:34|35|(3:37|38|39)(1:40)|17)(3:41|42|(1:44)))|6|7|9|(3:19|20|21)(3:11|12|(3:14|15|16)(1:18))|17|2) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0072, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a2, code lost:
    
        if (com.dynatrace.android.agent.Global.DEBUG != false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a4, code lost:
    
        com.dynatrace.android.agent.util.Utility.zlogD(com.dynatrace.android.agent.events.eventsapi.EventPayloadGenerator.LOGTAG, "Unsupported value type for enrichment attribute \"" + r0.getKey() + "\"", r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    JSONObject enrichPayload(Set set, JSONObject jSONObject, boolean z) {
        Object obj;
        ArrayList arrayList = new ArrayList();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            EnrichmentAttribute enrichmentAttribute = (EnrichmentAttribute) it.next();
            if (jSONObject.has(enrichmentAttribute.getKey())) {
                try {
                    obj = jSONObject.get(enrichmentAttribute.getKey());
                } catch (JSONException unused) {
                    obj = null;
                }
                if (enrichmentAttribute.isOverridableBy(obj)) {
                    if (enrichmentAttribute.shouldBeAddedToOverridableKeys()) {
                        arrayList.add(enrichmentAttribute.getKey());
                    }
                } else if (Global.DEBUG) {
                    Utility.zlogD(LOGTAG, "Event payload already contains a reserved or invalid value for key \"" + enrichmentAttribute.getKey() + "\". This value will be overwritten.");
                }
            }
            if (enrichmentAttribute.getValue() != null) {
                jSONObject.put(enrichmentAttribute.getKey(), enrichmentAttribute.getValue());
            } else {
                jSONObject.remove(enrichmentAttribute.getKey());
                if (Global.DEBUG) {
                    Utility.zlogD(LOGTAG, "Value for attribute \"" + enrichmentAttribute.getKey() + "\" is invalid. Therefore this attribute is omitted.");
                }
            }
        }
        if (arrayList.size() > 0 && z) {
            try {
                jSONObject.put("dt.overridden_keys", new JSONArray((Collection) arrayList));
            } catch (JSONException e) {
                if (Global.DEBUG) {
                    Utility.zlogD(LOGTAG, "Adding 'dt.overridden_keys' failed", e);
                }
            }
        }
        return jSONObject;
    }
}
