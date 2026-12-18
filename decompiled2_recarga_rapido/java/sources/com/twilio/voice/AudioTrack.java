package com.twilio.voice;

/* loaded from: classes3.dex */
abstract class AudioTrack implements Track {
    private boolean isEnabled;
    private final String name;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AudioTrack(boolean z, String str) {
        this.isEnabled = z;
        this.name = str;
    }

    @Override // com.twilio.voice.Track
    public boolean isEnabled() {
        return this.isEnabled;
    }

    @Override // com.twilio.voice.Track
    public String getName() {
        return this.name;
    }

    void setEnabled(boolean z) {
        this.isEnabled = z;
    }
}
