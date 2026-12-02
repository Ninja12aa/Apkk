package com.onesignal;

import org.json.JSONObject;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class OSNotificationAction {
    private final String actionId;
    private final ActionType type;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public enum ActionType {
        Opened,
        ActionTaken
    }

    public OSNotificationAction(ActionType actionType, String str) {
        this.type = actionType;
        this.actionId = str;
    }

    public String getActionId() {
        return this.actionId;
    }

    public ActionType getType() {
        return this.type;
    }

    public JSONObject toJSONObject() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", this.type.ordinal());
            jSONObject.put(GenerateNotification.BUNDLE_KEY_ACTION_ID, this.actionId);
            return jSONObject;
        } catch (Throwable th) {
            th.printStackTrace();
            return jSONObject;
        }
    }
}
