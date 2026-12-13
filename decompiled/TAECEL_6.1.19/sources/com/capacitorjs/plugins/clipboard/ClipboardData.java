package com.capacitorjs.plugins.clipboard;

/* loaded from: classes.dex */
public class ClipboardData {
    private String type;
    private String value;

    public String getType() {
        return this.type;
    }

    public String getValue() {
        return this.value;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setValue(String str) {
        this.value = str;
    }

    public ClipboardData() {
    }

    public ClipboardData(String str, String str2) {
        this.value = str;
        this.type = str2;
    }
}
