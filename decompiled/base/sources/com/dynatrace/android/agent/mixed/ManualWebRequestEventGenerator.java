package com.dynatrace.android.agent.mixed;

import org.json.JSONObject;

/* loaded from: classes.dex */
public class ManualWebRequestEventGenerator extends BaseWebRequestEventGenerator {
    public ManualWebRequestEventGenerator() {
        super("manual");
    }

    @Override // com.dynatrace.android.agent.mixed.BaseWebRequestEventGenerator
    public JSONObject generateRumRequestEvent() {
        return super.generateRumRequestEvent();
    }

    @Override // com.dynatrace.android.agent.mixed.BaseWebRequestEventGenerator
    protected JSONObject populateJson(JSONObject jSONObject) {
        if (this.networkProtocolName.startsWith("http")) {
            handleHttp(jSONObject);
            return jSONObject;
        }
        if (this.networkProtocolName.startsWith("ws")) {
            handleWs(jSONObject);
            return jSONObject;
        }
        handleGeneric(jSONObject);
        return jSONObject;
    }

    private void handleHttp(JSONObject jSONObject) {
        jSONObject.put("network.protocol.name", "http");
        int i = this.statusCode;
        if (i >= 400 && i <= 599) {
            jSONObject.put("http.response.status_code", i);
            jSONObject.put("characteristics.has_error", true);
            jSONObject.put("characteristics.has_failed_request", true);
            String str = this.reasonPhrase;
            if (str != null) {
                jSONObject.put("http.response.reason_phrase", str);
                return;
            }
            return;
        }
        if (i < 0 && this.reasonPhrase != null) {
            jSONObject.put("characteristics.has_error", true);
            jSONObject.put("characteristics.has_failed_request", true);
            jSONObject.put("characteristics.has_exception", true);
            jSONObject.put("exception.message", this.reasonPhrase);
            return;
        }
        if (i < 0) {
            jSONObject.put("http.response.status_code", 0);
            jSONObject.put("http.response.reason_phrase", "");
            return;
        }
        jSONObject.put("http.response.status_code", i);
        String str2 = this.reasonPhrase;
        if (str2 != null) {
            jSONObject.put("http.response.reason_phrase", str2);
        }
    }

    private void handleWs(JSONObject jSONObject) {
        jSONObject.put("network.protocol.name", "ws");
        int i = this.statusCode;
        if (i == 1000 || i == 1001) {
            jSONObject.put("websocket.connection.status_code", i);
            return;
        }
        if (i >= 1002 && i <= 4999) {
            jSONObject.put("websocket.connection.status_code", i);
            jSONObject.put("characteristics.has_error", true);
            jSONObject.put("characteristics.has_failed_request", true);
        } else {
            jSONObject.put("characteristics.has_error", true);
            jSONObject.put("characteristics.has_failed_request", true);
        }
    }

    private void handleGeneric(JSONObject jSONObject) {
        jSONObject.put("network.protocol.name", this.networkProtocolName);
    }
}
