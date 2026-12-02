package com.onesignal;

import org.json.JSONException;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class UserStatePush extends UserState {
    /* JADX INFO: Access modifiers changed from: package-private */
    public UserStatePush(String str, boolean z6) {
        super(str, z6);
    }

    private int getNotificationTypes() {
        int optInt = getDependValues().optInt("subscribableStatus", 1);
        if (optInt < -2) {
            return optInt;
        }
        if (!getDependValues().optBoolean("androidPermission", true)) {
            return 0;
        }
        if (getDependValues().optBoolean("userSubscribePref", true)) {
            return 1;
        }
        return -2;
    }

    @Override // com.onesignal.UserState
    protected void addDependFields() {
        try {
            putOnSyncValues("notification_types", Integer.valueOf(getNotificationTypes()));
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.onesignal.UserState
    public boolean isSubscribed() {
        if (getNotificationTypes() > 0) {
            return true;
        }
        return false;
    }

    @Override // com.onesignal.UserState
    UserState newInstance(String str) {
        return new UserStatePush(str, false);
    }
}
