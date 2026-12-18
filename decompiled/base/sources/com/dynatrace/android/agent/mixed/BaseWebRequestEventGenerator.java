package com.dynatrace.android.agent.mixed;

import com.dynatrace.android.agent.util.Utility;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class BaseWebRequestEventGenerator {
    private final String name;
    protected String networkProtocolName;
    protected String reasonPhrase;
    protected int statusCode = -1;
    protected String url;

    protected abstract JSONObject populateJson(JSONObject jSONObject);

    /* JADX INFO: Access modifiers changed from: package-private */
    public BaseWebRequestEventGenerator(String str) {
        this.name = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setStatusCode(int i) {
        this.statusCode = i;
    }

    public void setNetworkProtocolName(String str) {
        this.networkProtocolName = str;
    }

    public void setReasonPhrase(String str) {
        this.reasonPhrase = str;
    }

    public JSONObject generateRumRequestEvent() {
        String str;
        if (this.url == null || (str = this.networkProtocolName) == null || str.isEmpty()) {
            Utility.devLog("dtxEventGeneration", this.name + " generateRumRequestEvent failed for, url: " + this.url + ", networkProtocolName: " + this.networkProtocolName);
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("characteristics.has_request", true);
            jSONObject.put("url.full", this.url);
            return populateJson(jSONObject);
        } catch (JSONException unused) {
            Utility.devLog("dtxEventGeneration", this.name + " generateRumRequestEvent failed with exception");
            return null;
        }
    }
}
