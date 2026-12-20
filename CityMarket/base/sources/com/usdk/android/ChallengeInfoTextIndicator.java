package com.usdk.android;

/* JADX INFO: loaded from: classes3.dex */
enum ChallengeInfoTextIndicator implements e0 {
    DISPLAY("Y"),
    DO_NOT_DISPLAY("N");

    private final String value;

    ChallengeInfoTextIndicator(String str) {
        this.value = str;
    }

    @Override // com.usdk.android.e0
    public String getValue() {
        return this.value;
    }
}
