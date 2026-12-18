package com.twilio.voice;

import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public interface AudioDevice extends AudioDeviceCapturer, AudioDeviceRenderer {

    /* renamed from: com.twilio.voice.AudioDevice$-CC, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final /* synthetic */ class CC {
        public static void audioDeviceFormatChanged(AudioDeviceContext audioDeviceContext) {
            Preconditions.checkNotNull(audioDeviceContext, "audioDeviceContext must not be null");
            ((AudioDeviceProxy) audioDeviceContext).formatChanged();
        }

        public static void audioDeviceWriteCaptureData(AudioDeviceContext audioDeviceContext, ByteBuffer byteBuffer) {
            Preconditions.checkNotNull(audioDeviceContext, "audioDeviceContext must not be null");
            Preconditions.checkNotNull(byteBuffer, "audioSample must not be null");
            ((AudioDeviceProxy) audioDeviceContext).writeCaptureData(byteBuffer);
        }

        public static void audioDeviceReadRenderData(AudioDeviceContext audioDeviceContext, ByteBuffer byteBuffer) {
            Preconditions.checkNotNull(audioDeviceContext, "audioDeviceContext must not be null");
            Preconditions.checkNotNull(byteBuffer, "runnable must not be null");
            ((AudioDeviceProxy) audioDeviceContext).readRenderData(byteBuffer);
        }

        public static void audioDeviceExecuteWorkerBlock(AudioDeviceContext audioDeviceContext, Runnable runnable) {
            Preconditions.checkNotNull(audioDeviceContext, "audioDeviceContext must not be null");
            Preconditions.checkNotNull(runnable, "runnable must not be null");
            ((AudioDeviceProxy) audioDeviceContext).executeWorkerBlock(runnable);
        }
    }
}
