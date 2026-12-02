package com.onesignal;

import androidx.annotation.NonNull;
import org.json.JSONObject;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class OSSMSSubscriptionState implements Cloneable {
    private static final String CHANGED_KEY = "changed";
    private static final String SMS_NUMBER = "smsNumber";
    private static final String SMS_USER_ID = "smsUserId";
    private static final String SUBSCRIBED = "isSubscribed";
    private OSObservable<Object, OSSMSSubscriptionState> observable = new OSObservable<>(CHANGED_KEY, false);
    private String smsNumber;
    private String smsUserId;

    /* JADX INFO: Access modifiers changed from: package-private */
    public OSSMSSubscriptionState(boolean z6) {
        if (z6) {
            String str = OneSignalPrefs.PREFS_ONESIGNAL;
            this.smsUserId = OneSignalPrefs.getString(str, OneSignalPrefs.PREFS_OS_SMS_ID_LAST, null);
            this.smsNumber = OneSignalPrefs.getString(str, OneSignalPrefs.PREFS_OS_SMS_NUMBER_LAST, null);
        } else {
            this.smsUserId = OneSignal.getSMSId();
            this.smsNumber = OneSignalStateSynchronizer.getSMSStateSynchronizer().getRegistrationId();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void clearSMSAndId() {
        boolean z6;
        if (this.smsUserId == null && this.smsNumber == null) {
            z6 = false;
        } else {
            z6 = true;
        }
        this.smsUserId = null;
        this.smsNumber = null;
        if (z6) {
            this.observable.notifyChange(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Object clone() {
        try {
            return super.clone();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean compare(OSSMSSubscriptionState oSSMSSubscriptionState) {
        String str = this.smsUserId;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = oSSMSSubscriptionState.smsUserId;
        if (str3 == null) {
            str3 = "";
        }
        if (str.equals(str3)) {
            String str4 = this.smsNumber;
            if (str4 == null) {
                str4 = "";
            }
            String str5 = oSSMSSubscriptionState.smsNumber;
            if (str5 != null) {
                str2 = str5;
            }
            if (str4.equals(str2)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public OSObservable<Object, OSSMSSubscriptionState> getObservable() {
        return this.observable;
    }

    public String getSMSNumber() {
        return this.smsNumber;
    }

    public String getSmsUserId() {
        return this.smsUserId;
    }

    public boolean isSubscribed() {
        if (this.smsUserId != null && this.smsNumber != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void persistAsFrom() {
        String str = OneSignalPrefs.PREFS_ONESIGNAL;
        OneSignalPrefs.saveString(str, OneSignalPrefs.PREFS_OS_SMS_ID_LAST, this.smsUserId);
        OneSignalPrefs.saveString(str, OneSignalPrefs.PREFS_OS_SMS_NUMBER_LAST, this.smsNumber);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setSMSNumber(@NonNull String str) {
        boolean equals = str.equals(this.smsNumber);
        this.smsNumber = str;
        if (!equals) {
            this.observable.notifyChange(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setSMSUserId(@NonNull String str) {
        boolean z6 = true;
        if (str != null ? str.equals(this.smsUserId) : this.smsUserId == null) {
            z6 = false;
        }
        this.smsUserId = str;
        if (z6) {
            this.observable.notifyChange(this);
        }
    }

    public JSONObject toJSONObject() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.smsUserId;
            if (str != null) {
                jSONObject.put(SMS_USER_ID, str);
            } else {
                jSONObject.put(SMS_USER_ID, JSONObject.NULL);
            }
            String str2 = this.smsNumber;
            if (str2 != null) {
                jSONObject.put(SMS_NUMBER, str2);
            } else {
                jSONObject.put(SMS_NUMBER, JSONObject.NULL);
            }
            jSONObject.put(SUBSCRIBED, isSubscribed());
            return jSONObject;
        } catch (Throwable th) {
            th.printStackTrace();
            return jSONObject;
        }
    }

    public String toString() {
        return toJSONObject().toString();
    }
}
