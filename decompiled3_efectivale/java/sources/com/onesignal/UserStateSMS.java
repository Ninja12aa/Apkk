package com.onesignal;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
class UserStateSMS extends UserState {
    private static final String SMS = "sms";

    /* JADX INFO: Access modifiers changed from: package-private */
    public UserStateSMS(String str, boolean z6) {
        super(SMS + str, z6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.onesignal.UserState
    public boolean isSubscribed() {
        return true;
    }

    @Override // com.onesignal.UserState
    UserState newInstance(String str) {
        return new UserStateSMS(str, false);
    }

    @Override // com.onesignal.UserState
    protected void addDependFields() {
    }
}
