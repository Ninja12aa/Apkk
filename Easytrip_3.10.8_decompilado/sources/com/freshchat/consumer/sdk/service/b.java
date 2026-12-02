package com.freshchat.consumer.sdk.service;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public class b<T> {
    private final T data;
    private final Status status;

    public b(Status status, T t) {
        this.status = status;
        this.data = t;
    }

    public T getData() {
        return this.data;
    }

    public Status getStatus() {
        return this.status;
    }

    public String toString() {
        return "Response{Status=" + this.status + ", data=" + this.data + AbstractJsonLexerKt.END_OBJ;
    }
}
