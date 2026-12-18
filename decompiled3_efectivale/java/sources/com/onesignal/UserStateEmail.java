package com.onesignal;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
class UserStateEmail extends UserState {
    private static final String EMAIL = "email";

    /* JADX INFO: Access modifiers changed from: package-private */
    public UserStateEmail(String str, boolean z6) {
        super(EMAIL + str, z6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.onesignal.UserState
    public boolean isSubscribed() {
        return true;
    }

    @Override // com.onesignal.UserState
    UserState newInstance(String str) {
        return new UserStateEmail(str, false);
    }

    @Override // com.onesignal.UserState
    protected void addDependFields() {
    }
}
