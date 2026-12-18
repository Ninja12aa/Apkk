package com.twilio.voice;

import android.util.Log;
import com.facebook.internal.ServerProtocol;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class Registration {
    private static final String VERSION = "3";
    private final String channelType;
    private final RegistrationData data;
    private final MessageTypes messageTypes = new MessageTypes();
    private final String version = VERSION;

    public Registration(String str, String str2) {
        this.channelType = str;
        this.data = new RegistrationData(str2);
    }

    /* loaded from: classes3.dex */
    private class MessageTypes {
        private final String CALL_TYPE;

        private MessageTypes() {
            this.CALL_TYPE = VoiceConstants.MESSAGE_TYPE_CALL;
        }

        public JSONArray toJson() {
            try {
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(0, VoiceConstants.MESSAGE_TYPE_CALL);
                return jSONArray;
            } catch (JSONException e) {
                Log.e(getClass().getSimpleName(), e.toString());
                return null;
            }
        }
    }

    /* loaded from: classes3.dex */
    private class RegistrationData {
        String registrationId;

        public RegistrationData(String str) {
            this.registrationId = str;
        }

        public JSONObject toJson() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("registration_id", this.registrationId);
                return jSONObject;
            } catch (Exception e) {
                Log.e(getClass().getSimpleName(), e.toString());
                return null;
            }
        }
    }

    public JSONObject toJson() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("channel_type", this.channelType);
            jSONObject.put("message_types", this.messageTypes.toJson());
            jSONObject.put("data", this.data.toJson());
            jSONObject.put(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, this.version);
            return jSONObject;
        } catch (Exception e) {
            Log.e(getClass().getSimpleName(), e.toString());
            return null;
        }
    }
}
