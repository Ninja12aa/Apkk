package com.usdk.android;

/* JADX INFO: loaded from: classes3.dex */
enum ErrorComponent implements e0 {
    THREE_DS_SDK("C", "3DS SDK"),
    THREE_DS_SERVER("S", "3DS Server"),
    DS("D", "DS"),
    ACS("A", "ACS");

    private final String humanReadableValue;
    private final String value;

    ErrorComponent(String str, String str2) {
        this.value = str;
        this.humanReadableValue = str2;
    }

    public String getHumanReadableValue() {
        return this.humanReadableValue;
    }

    @Override // com.usdk.android.e0
    public String getValue() {
        return this.value;
    }
}
