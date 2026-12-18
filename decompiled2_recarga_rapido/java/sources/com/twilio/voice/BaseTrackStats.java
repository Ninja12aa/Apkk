package com.twilio.voice;

/* loaded from: classes3.dex */
public abstract class BaseTrackStats {
    public final String codec;
    public final int packetsLost;
    public final String ssrc;
    public final double timestamp;
    public final String trackId;

    /* JADX INFO: Access modifiers changed from: package-private */
    public BaseTrackStats(String str, int i, String str2, String str3, double d) {
        this.trackId = str;
        this.packetsLost = i;
        this.codec = str2;
        this.ssrc = str3;
        this.timestamp = d;
    }
}
