package com.usdk.android;

/* JADX INFO: loaded from: classes3.dex */
enum TransactionResult implements e0 {
    AUTHENTICATED("authenticated"),
    NOT_AUTHENTICATED("not_authenticated"),
    CANCELLED("cancelled"),
    PROTOCOL_ERROR("protocol_error"),
    RUNTIME_ERROR("runtime_error"),
    TIMEOUT("timeout");

    private final String value;

    TransactionResult(String str) {
        this.value = str;
    }

    @Override // com.usdk.android.e0
    public String getValue() {
        return this.value;
    }
}
