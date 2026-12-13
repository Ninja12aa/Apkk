package com.getcapacitor.plugin.util;

/* loaded from: classes3.dex */
enum MimeType {
    APPLICATION_JSON("application/json"),
    APPLICATION_VND_API_JSON("application/vnd.api+json"),
    TEXT_HTML("text/html");

    private final String value;

    String getValue() {
        return this.value;
    }

    MimeType(String str) {
        this.value = str;
    }
}
