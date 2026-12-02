package zendesk.messaging.ui;

/* loaded from: classes3.dex */
class AvatarState {
    private final String avatarLetter;
    private final Integer avatarRes;
    private final String avatarUrl;
    private final Object uniqueIdentifier;

    public AvatarState(Object obj, String str, String str2, Integer num) {
        this.uniqueIdentifier = obj;
        this.avatarLetter = str;
        this.avatarUrl = str2;
        this.avatarRes = num;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Object getUniqueIdentifier() {
        return this.uniqueIdentifier;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getAvatarLetter() {
        return this.avatarLetter;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Integer getAvatarRes() {
        return this.avatarRes;
    }
}
