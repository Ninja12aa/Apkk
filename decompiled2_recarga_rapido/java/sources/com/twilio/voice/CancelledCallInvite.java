package com.twilio.voice;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class CancelledCallInvite implements Parcelable {
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: com.twilio.voice.CancelledCallInvite.1
        @Override // android.os.Parcelable.Creator
        public CancelledCallInvite createFromParcel(Parcel parcel) {
            return new CancelledCallInvite(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public CancelledCallInvite[] newArray(int i) {
            return new CancelledCallInvite[i];
        }
    };
    private final String callSid;
    final Map<String, String> cancelledCallInviteMessage;
    final Map<String, String> customParameters;
    private final String from;
    private final String to;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getFrom() {
        return this.from;
    }

    public String getTo() {
        return this.to;
    }

    public String getCallSid() {
        return this.callSid;
    }

    public Map<String, String> getCustomParameters() {
        return this.customParameters;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static CancelledCallInvite create(Map<String, String> map) {
        return new CancelledCallInvite(map);
    }

    private CancelledCallInvite(Map<String, String> map) {
        this.from = map.get(VoiceConstants.FROM);
        this.to = map.get(VoiceConstants.TO);
        this.callSid = map.get(VoiceConstants.CALL_SID);
        HashMap hashMap = new HashMap();
        this.customParameters = hashMap;
        String str = map.get(VoiceConstants.CUSTOM_PARAMS);
        if (str != null) {
            Utils.parseCustomParams(str, hashMap);
        }
        this.cancelledCallInviteMessage = map;
    }

    private CancelledCallInvite(Parcel parcel) {
        String[] strArr = new String[3];
        parcel.readStringArray(strArr);
        this.from = strArr[0];
        this.to = strArr[1];
        this.callSid = strArr[2];
        int readInt = parcel.readInt();
        this.cancelledCallInviteMessage = new HashMap(readInt);
        for (int i = 0; i < readInt; i++) {
            this.cancelledCallInviteMessage.put(parcel.readString(), parcel.readString());
        }
        int readInt2 = parcel.readInt();
        this.customParameters = new HashMap(readInt2);
        for (int i2 = 0; i2 < readInt2; i2++) {
            this.customParameters.put(parcel.readString(), parcel.readString());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringArray(new String[]{this.from, this.to, this.callSid});
        parcel.writeInt(this.cancelledCallInviteMessage.size());
        for (Map.Entry<String, String> entry : this.cancelledCallInviteMessage.entrySet()) {
            parcel.writeString(entry.getKey());
            parcel.writeString(entry.getValue());
        }
        Map<String, String> map = this.customParameters;
        if (map != null) {
            parcel.writeInt(map.size());
            for (Map.Entry<String, String> entry2 : this.customParameters.entrySet()) {
                parcel.writeString(entry2.getKey());
                parcel.writeString(entry2.getValue());
            }
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CancelledCallInvite)) {
            return false;
        }
        CancelledCallInvite cancelledCallInvite = (CancelledCallInvite) obj;
        return getFrom().equals(cancelledCallInvite.getFrom()) && getTo().equals(cancelledCallInvite.getTo()) && getCallSid().equals(cancelledCallInvite.getCallSid());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isValid(Map<String, String> map) {
        String str = map.get(VoiceConstants.VOICE_TWI_MESSAGE_TYPE);
        return (str == null || !str.equals(VoiceConstants.MESSAGE_TYPE_CANCEL) || map.get(VoiceConstants.CALL_SID) == null || map.get(VoiceConstants.TO) == null) ? false : true;
    }
}
