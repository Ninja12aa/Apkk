package com.twilio.voice;

/* loaded from: classes3.dex */
public interface AudioDeviceRenderer {
    AudioFormat getRendererFormat();

    boolean onInitRenderer();

    boolean onStartRendering(AudioDeviceContext audioDeviceContext);

    boolean onStopRendering();
}
