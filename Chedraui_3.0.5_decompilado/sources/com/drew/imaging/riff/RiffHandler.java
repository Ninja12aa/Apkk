package com.drew.imaging.riff;

/* loaded from: classes.dex */
public interface RiffHandler {
    void processChunk(String str, byte[] bArr);

    boolean shouldAcceptChunk(String str);

    boolean shouldAcceptList(String str);

    boolean shouldAcceptRiffIdentifier(String str);
}
