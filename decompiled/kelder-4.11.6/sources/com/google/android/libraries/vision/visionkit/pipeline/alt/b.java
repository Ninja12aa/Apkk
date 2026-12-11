package com.google.android.libraries.vision.visionkit.pipeline.alt;

import X2.U3;
import android.graphics.Bitmap;
import android.util.Log;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1102k3;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1159r5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1086i3;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1120m5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.H5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.U1;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.U5;
import java.nio.ByteBuffer;
import java.util.HashMap;
import l3.C;
import l3.C1546m;
import l3.C1552t;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public final c4.a f8029a;

    /* renamed from: b, reason: collision with root package name */
    public final a f8030b;

    /* renamed from: c, reason: collision with root package name */
    public long f8031c;

    /* renamed from: d, reason: collision with root package name */
    public final long f8032d;

    /* renamed from: e, reason: collision with root package name */
    public final long f8033e;

    /* renamed from: f, reason: collision with root package name */
    public final long f8034f;

    /* renamed from: g, reason: collision with root package name */
    public final long f8035g;

    /* renamed from: h, reason: collision with root package name */
    public final C1120m5 f8036h;

    public b(C1552t c1552t) {
        C1120m5 c1120m5;
        C1120m5 c1120m52 = C1120m5.f7917b;
        if (c1120m52 == null) {
            synchronized (C1120m5.class) {
                try {
                    c1120m5 = C1120m5.f7917b;
                    if (c1120m5 == null) {
                        U5 u5 = U5.f7778c;
                        c1120m5 = AbstractC1159r5.a();
                        C1120m5.f7917b = c1120m5;
                    }
                } finally {
                }
            }
            c1120m52 = c1120m5;
        }
        if (c1120m52 == null) {
            U5 u52 = U5.f7778c;
            c1120m52 = C1120m5.f7918c;
        }
        if (c1552t.t()) {
            this.f8030b = new K3.b(17);
        } else if (c1552t.s()) {
            this.f8030b = new NativePipelineImpl(this, this, this, c1120m52);
        } else {
            NativePipelineImpl nativePipelineImpl = new NativePipelineImpl(this, this, this, c1120m52);
            System.loadLibrary("mlkit_google_ocr_pipeline");
            this.f8030b = nativePipelineImpl;
        }
        if (c1552t.u()) {
            this.f8029a = new c4.a(c1552t.o(), 3);
        } else {
            this.f8029a = new c4.a(10, 3);
        }
        this.f8036h = c1120m52;
        long initializeFrameManager = this.f8030b.initializeFrameManager();
        this.f8032d = initializeFrameManager;
        long initializeFrameBufferReleaseCallback = this.f8030b.initializeFrameBufferReleaseCallback(initializeFrameManager);
        this.f8033e = initializeFrameBufferReleaseCallback;
        long initializeResultsCallback = this.f8030b.initializeResultsCallback();
        this.f8034f = initializeResultsCallback;
        long initializeIsolationCallback = this.f8030b.initializeIsolationCallback();
        this.f8035g = initializeIsolationCallback;
        this.f8031c = this.f8030b.initialize(c1552t.b(), initializeFrameBufferReleaseCallback, initializeResultsCallback, initializeIsolationCallback, 0L, 0L);
    }

    public final AbstractC1102k3 a(C1546m c1546m) {
        if (this.f8031c == 0) {
            throw new IllegalStateException("Pipeline has been closed or was not initialized");
        }
        c4.a aVar = this.f8029a;
        long j = c1546m.f10708b;
        synchronized (aVar) {
            if (((HashMap) aVar.f6551U).size() == aVar.f6550T) {
                String str = "Buffer is full. Drop frame " + j;
                if (Log.isLoggable("VisionKit", 5)) {
                    Log.w("VisionKit", U3.a(aVar, str));
                }
            } else {
                ((HashMap) aVar.f6551U).put(Long.valueOf(j), c1546m);
                a aVar2 = this.f8030b;
                long j6 = this.f8031c;
                long j7 = this.f8032d;
                long j8 = c1546m.f10708b;
                byte[] bArr = c1546m.f10707a;
                U1 u1 = c1546m.f10709c;
                byte[] process = aVar2.process(j6, j7, j8, bArr, u1.f7776a, u1.f7777b, 1, c1546m.f10710d - 1);
                if (process != null) {
                    try {
                        return AbstractC1102k3.d(C.p(process, this.f8036h));
                    } catch (H5 e6) {
                        throw new IllegalStateException("Could not parse results", e6);
                    }
                }
            }
        }
        return C1086i3.f7884S;
    }

    public final AbstractC1102k3 b(long j, Bitmap bitmap, int i5) {
        if (this.f8031c == 0) {
            throw new IllegalStateException("Pipeline has been closed or was not initialized");
        }
        if (bitmap.getConfig() != Bitmap.Config.ARGB_8888) {
            throw new IllegalArgumentException("Unsupported bitmap config ".concat(String.valueOf(bitmap.getConfig())));
        }
        byte[] processBitmap = this.f8030b.processBitmap(this.f8031c, j, bitmap, bitmap.getWidth(), bitmap.getHeight(), 0, i5 - 1);
        if (processBitmap == null) {
            return C1086i3.f7884S;
        }
        try {
            return AbstractC1102k3.d(C.p(processBitmap, this.f8036h));
        } catch (H5 e6) {
            throw new IllegalStateException("Could not parse results", e6);
        }
    }

    public final AbstractC1102k3 c(long j, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i5, int i6, int i7, int i8, int i9, int i10) {
        if (this.f8031c == 0) {
            throw new IllegalStateException("Pipeline has been closed or was not initialized");
        }
        if (!byteBuffer.isDirect() || !byteBuffer2.isDirect() || !byteBuffer3.isDirect()) {
            throw new IllegalStateException("Byte buffers are not direct.");
        }
        byte[] processYuvFrame = this.f8030b.processYuvFrame(this.f8031c, j, byteBuffer, byteBuffer2, byteBuffer3, i5, i6, i7, i8, i9, i10 - 1);
        if (processYuvFrame == null) {
            return C1086i3.f7884S;
        }
        try {
            return AbstractC1102k3.d(C.p(processYuvFrame, this.f8036h));
        } catch (H5 e6) {
            throw new IllegalStateException("Could not parse results", e6);
        }
    }
}
