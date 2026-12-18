package com.dynatrace.agent.communication.network.response;

import com.dynatrace.agent.communication.api.AgentState;
import com.dynatrace.agent.storage.preference.ServerConfigurationV4;
import com.dynatrace.android.agent.util.Utility;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

/* compiled from: ServerConfigurationManagerV4.kt */
/* loaded from: classes.dex */
public final class ServerConfigurationManagerV4 {
    private static final Companion Companion = new Companion(null);

    public final ParsedResponse parseResponseOrNull$com_dynatrace_agent_release(long j, String appId, String json) {
        String[] strArr;
        List emptyList;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(json, "json");
        try {
            Object nextValue = new JSONTokener(json).nextValue();
            Intrinsics.checkNotNull(nextValue, "null cannot be cast to non-null type org.json.JSONObject");
            JSONObject jSONObject = (JSONObject) nextValue;
            String stringOrNull = JsonExtensionKt.getStringOrNull(jSONObject, "status");
            strArr = ServerConfigurationManagerV4Kt.STATUS_VALUES;
            if (!ArraysKt.contains(strArr, stringOrNull)) {
                Utility.devLog("dtxCommunication", "config parsing error: unknown status value");
                return null;
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("dynamicConfig");
            AgentState agentStateOrNull = optJSONObject != null ? ServerConfigurationManagerV4Kt.getAgentStateOrNull(optJSONObject, "state") : null;
            if (agentStateOrNull == null) {
                Utility.devLog("dtxCommunication", "config parsing error: unknown agent state");
                return null;
            }
            Long longOrNull = JsonExtensionKt.getLongOrNull(jSONObject, "revision");
            if (longOrNull != null && longOrNull.longValue() > j) {
                JSONObject optJSONObject2 = jSONObject.optJSONObject("environmentConfig");
                JSONObject optJSONObject3 = jSONObject.optJSONObject("appConfig");
                if (optJSONObject2 != null && optJSONObject3 != null) {
                    if (!Intrinsics.areEqual(appId, JsonExtensionKt.getStringOrNull(optJSONObject3, "applicationId"))) {
                        Utility.devLog("dtxCommunication", "config parsing error: appId mismatch");
                        return null;
                    }
                    JSONArray optJSONArray = optJSONObject3.optJSONArray("userInteractionCapture");
                    if (optJSONArray != null) {
                        int i = 0;
                        IntRange until = RangesKt.until(0, optJSONArray.length());
                        ArrayList arrayList = new ArrayList();
                        Iterator it = until.iterator();
                        while (it.hasNext()) {
                            String optString = optJSONArray.optString(((IntIterator) it).nextInt());
                            if (optString != null) {
                                arrayList.add(optString);
                            }
                        }
                        emptyList = new ArrayList();
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            if (!StringsKt.isBlank((String) obj)) {
                                emptyList.add(obj);
                            }
                        }
                    } else {
                        emptyList = CollectionsKt.emptyList();
                    }
                    List list = emptyList;
                    String stringOrNull2 = JsonExtensionKt.getStringOrNull(optJSONObject2, "tracestateKeyPrefix");
                    if (stringOrNull2 == null) {
                        stringOrNull2 = "";
                    }
                    return new ParsedResponse(agentStateOrNull, new ServerConfigurationV4(longOrNull.longValue(), calculateMaxBeaconSizeKib(optJSONObject2, optJSONObject3), calculateMaxEventSizeKib(optJSONObject2, optJSONObject3), optJSONObject3.optBoolean("capture", true), list, stringOrNull2));
                }
                Utility.devLog("dtxCommunication", "config parsing error: invalid config update");
                return null;
            }
            return new ParsedResponse(agentStateOrNull, null);
        } catch (Exception e) {
            Utility.devLog("dtxCommunication", "config parsing error: invalid JSON", e);
            return null;
        }
    }

    private final int calculateMaxBeaconSizeKib(JSONObject jSONObject, JSONObject jSONObject2) {
        int intOrClosest;
        JSONObject hasAppOrTenantSettings = hasAppOrTenantSettings("maxBeaconSizeKib", jSONObject, jSONObject2);
        if (hasAppOrTenantSettings == null) {
            return 1024;
        }
        intOrClosest = ServerConfigurationManagerV4Kt.getIntOrClosest(hasAppOrTenantSettings, "maxBeaconSizeKib", 256, 10240, 1024);
        return intOrClosest;
    }

    private final int calculateMaxEventSizeKib(JSONObject jSONObject, JSONObject jSONObject2) {
        int intOrClosest;
        JSONObject hasAppOrTenantSettings = hasAppOrTenantSettings("maxEventSizeKib", jSONObject, jSONObject2);
        if (hasAppOrTenantSettings == null) {
            return 256;
        }
        intOrClosest = ServerConfigurationManagerV4Kt.getIntOrClosest(hasAppOrTenantSettings, "maxEventSizeKib", 128, 1024, 256);
        return intOrClosest;
    }

    private final JSONObject hasAppOrTenantSettings(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2.has(str)) {
            return jSONObject2;
        }
        if (jSONObject.has(str)) {
            return jSONObject;
        }
        return null;
    }

    /* compiled from: ServerConfigurationManagerV4.kt */
    /* loaded from: classes.dex */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
