package com.usdk.android;

/* JADX INFO: loaded from: classes3.dex */
enum ChallengeCompletionIndicator implements e0 {
    COMPLETED("Y"),
    NOT_COMPLETED("N");

    private final String value;

    ChallengeCompletionIndicator(String str) {
        this.value = str;
    }

    @Override // com.usdk.android.e0
    public String getValue() {
        return this.value;
    }
}
