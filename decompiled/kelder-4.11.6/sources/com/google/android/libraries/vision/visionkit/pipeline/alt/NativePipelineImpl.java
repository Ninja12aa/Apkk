package com.google.android.libraries.vision.visionkit.pipeline.alt;

import X2.U3;
import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.Keep;
import com.google.android.apps.common.proguard.UsedByNative;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1120m5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.H5;
import java.nio.ByteBuffer;
import java.util.HashMap;
import l3.C;

/* loaded from: classes.dex */
class NativePipelineImpl implements a {

    /* renamed from: S, reason: collision with root package name */
    public C1120m5 f8025S;

    /* renamed from: T, reason: collision with root package name */
    public b f8026T;

    /* renamed from: U, reason: collision with root package name */
    public b f8027U;

    /* renamed from: V, reason: collision with root package name */
    public b f8028V;

    public NativePipelineImpl(b bVar, b bVar2, b bVar3, C1120m5 c1120m5) {
        this.f8026T = bVar;
        this.f8027U = bVar2;
        this.f8028V = bVar3;
        this.f8025S = c1120m5;
    }

    @Override // com.google.android.libraries.vision.visionkit.pipeline.alt.a
    public native void close(long j, long j6, long j7, long j8, long j9);

    @Keep
    @UsedByNative("pipeline_jni.cc")
    public void closeFileDescriptor(int i5) {
        this.f8028V.getClass();
        Log.w("VKP", "closeFileDescriptor called but is not available for this pipeline. Ignoring call.");
    }

    @Override // com.google.android.libraries.vision.visionkit.pipeline.alt.a
    public native long initialize(byte[] bArr, long j, long j6, long j7, long j8, long j9);

    @Override // com.google.android.libraries.vision.visionkit.pipeline.alt.a
    public native long initializeFrameBufferReleaseCallback(long j);

    @Override // com.google.android.libraries.vision.visionkit.pipeline.alt.a
    public native long initializeFrameManager();

    @Override // com.google.android.libraries.vision.visionkit.pipeline.alt.a
    public native long initializeIsolationCallback();

    @Override // com.google.android.libraries.vision.visionkit.pipeline.alt.a
    public native long initializeResultsCallback();

    @Keep
    @UsedByNative("pipeline_jni.cc")
    public void onReleaseAtTimestampUs(long j) {
        c4.a aVar = this.f8026T.f8029a;
        synchronized (aVar) {
            ((HashMap) aVar.f6551U).remove(Long.valueOf(j));
        }
    }

    @Keep
    @UsedByNative("pipeline_jni.cc")
    public void onResult(byte[] bArr) {
        try {
            C p6 = C.p(bArr, this.f8025S);
            b bVar = this.f8027U;
            bVar.getClass();
            String concat = "Pipeline received results: ".concat(String.valueOf(p6));
            if (Log.isLoggable("VisionKit", 4)) {
                Log.i("VisionKit", U3.a(bVar, concat));
            }
        } catch (H5 e6) {
            if (Log.isLoggable("VisionKit", 6)) {
                Log.e("VisionKit", "Error in result from JNI layer", e6);
            }
        }
    }

    @Keep
    @UsedByNative("pipeline_jni.cc")
    public int openFileDescriptor(String str) {
        this.f8028V.getClass();
        Log.w("VKP", "openFileDescriptor called but is not available for this pipeline. Ignoring call.");
        return -1;
    }

    @Override // com.google.android.libraries.vision.visionkit.pipeline.alt.a
    public native byte[] process(long j, long j6, long j7, byte[] bArr, int i5, int i6, int i7, int i8);

    @Override // com.google.android.libraries.vision.visionkit.pipeline.alt.a
    public native byte[] processBitmap(long j, long j6, Bitmap bitmap, int i5, int i6, int i7, int i8);

    @Override // com.google.android.libraries.vision.visionkit.pipeline.alt.a
    public native byte[] processYuvFrame(long j, long j6, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i5, int i6, int i7, int i8, int i9, int i10);

    @Override // com.google.android.libraries.vision.visionkit.pipeline.alt.a
    public final void r() {
        this.f8025S = null;
        this.f8026T = null;
        this.f8027U = null;
        this.f8028V = null;
    }

    @Override // com.google.android.libraries.vision.visionkit.pipeline.alt.a
    public native void start(long j);

    @Override // com.google.android.libraries.vision.visionkit.pipeline.alt.a
    public native boolean stop(long j);

    @Override // com.google.android.libraries.vision.visionkit.pipeline.alt.a
    public native void waitUntilIdle(long j);
}
