package com.onesignal;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
