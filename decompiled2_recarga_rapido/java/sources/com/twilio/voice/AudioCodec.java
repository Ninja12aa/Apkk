package com.twilio.voice;

/* loaded from: classes3.dex */
public abstract class AudioCodec {
    private final String name;

    /* JADX INFO: Access modifiers changed from: protected */
    public AudioCodec(String str) {
        this.name = str;
    }

    public String getName() {
        return this.name;
    }

    public String toString() {
        return this.name;
    }
}
