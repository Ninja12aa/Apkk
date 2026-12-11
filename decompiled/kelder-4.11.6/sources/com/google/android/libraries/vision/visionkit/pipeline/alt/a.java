package com.google.android.libraries.vision.visionkit.pipeline.alt;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public interface a {
    void close(long j, long j6, long j7, long j8, long j9);

    long initialize(byte[] bArr, long j, long j6, long j7, long j8, long j9);

    long initializeFrameBufferReleaseCallback(long j);

    long initializeFrameManager();

    long initializeIsolationCallback();

    long initializeResultsCallback();

    byte[] process(long j, long j6, long j7, byte[] bArr, int i5, int i6, int i7, int i8);

    byte[] processBitmap(long j, long j6, Bitmap bitmap, int i5, int i6, int i7, int i8);

    byte[] processYuvFrame(long j, long j6, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i5, int i6, int i7, int i8, int i9, int i10);

    void r();

    void start(long j);

    boolean stop(long j);

    void waitUntilIdle(long j);
}
