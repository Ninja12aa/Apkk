package com.twilio.voice;

/* loaded from: classes3.dex */
public abstract class RemoteTrackStats extends BaseTrackStats {
    public final long bytesReceived;
    public final int packetsReceived;

    /* JADX INFO: Access modifiers changed from: protected */
    public RemoteTrackStats(String str, int i, String str2, String str3, double d, long j, int i2) {
        super(str, i, str2, str3, d);
        this.bytesReceived = j;
        this.packetsReceived = i2;
    }
}
