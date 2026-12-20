package com.usdk.android;

/* JADX INFO: loaded from: classes3.dex */
enum ChallengeDataEntryMasking implements e0 {
    YES("Y"),
    NO("N");

    private final String value;

    ChallengeDataEntryMasking(String str) {
        this.value = str;
    }

    @Override // com.usdk.android.e0
    public Object getValue() {
        return this.value;
    }
}
