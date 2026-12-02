package io.sentry.android.replay.video;

import B.AbstractC0025m0;
import G5.i;
import O2.I7;
import O5.h;
import T0.j;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.os.Build;
import android.view.Surface;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.replay.util.l;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.nio.ByteBuffer;
import kotlin.Lazy;
import s5.EnumC1676d;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final SentryOptions f9748a;

    /* renamed from: b, reason: collision with root package name */
    public final a f9749b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f9750c;

    /* renamed from: d, reason: collision with root package name */
    public final MediaCodec f9751d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f9752e;

    /* renamed from: f, reason: collision with root package name */
    public final MediaCodec.BufferInfo f9753f;

    /* renamed from: g, reason: collision with root package name */
    public final b f9754g;

    /* renamed from: h, reason: collision with root package name */
    public Surface f9755h;

    public d(SentryOptions sentryOptions, a aVar) {
        MediaCodec createEncoderByType;
        i.f(RRWebOptionsEvent.EVENT_TAG, sentryOptions);
        this.f9748a = sentryOptions;
        this.f9749b = aVar;
        EnumC1676d enumC1676d = EnumC1676d.NONE;
        Lazy a6 = I7.a(enumC1676d, c.f9747H);
        this.f9750c = a6;
        if (((Boolean) a6.getValue()).booleanValue()) {
            createEncoderByType = MediaCodec.createByCodecName("c2.android.avc.encoder");
        } else {
            createEncoderByType = MediaCodec.createEncoderByType(aVar.f9740f);
        }
        i.c(createEncoderByType);
        this.f9751d = createEncoderByType;
        this.f9752e = I7.a(enumC1676d, new j(5, this));
        this.f9753f = new MediaCodec.BufferInfo();
        String absolutePath = aVar.f9735a.getAbsolutePath();
        i.e("getAbsolutePath(...)", absolutePath);
        this.f9754g = new b(absolutePath, aVar.f9738d);
    }

    public final void a(boolean z3) {
        ByteBuffer byteBuffer;
        SentryOptions sentryOptions = this.f9748a;
        if (sentryOptions.getSessionReplay().isDebug()) {
            sentryOptions.getLogger().r(SentryLevel.DEBUG, "[Encoder]: drainCodec(" + z3 + ')', new Object[0]);
        }
        MediaCodec mediaCodec = this.f9751d;
        if (z3) {
            if (sentryOptions.getSessionReplay().isDebug()) {
                sentryOptions.getLogger().r(SentryLevel.DEBUG, "[Encoder]: sending EOS to encoder", new Object[0]);
            }
            mediaCodec.signalEndOfInputStream();
        }
        ByteBuffer[] outputBuffers = mediaCodec.getOutputBuffers();
        int i6 = 0;
        do {
            MediaCodec.BufferInfo bufferInfo = this.f9753f;
            int dequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 100000L);
            if (dequeueOutputBuffer == -1) {
                if (z3) {
                    i6++;
                    if (sentryOptions.getSessionReplay().isDebug()) {
                        sentryOptions.getLogger().r(SentryLevel.DEBUG, "[Encoder]: no output available, spinning to await EOS", new Object[0]);
                    }
                } else {
                    return;
                }
            } else {
                if (dequeueOutputBuffer == -3) {
                    outputBuffers = mediaCodec.getOutputBuffers();
                } else {
                    b bVar = this.f9754g;
                    if (dequeueOutputBuffer == -2) {
                        if (!bVar.f9743c) {
                            MediaFormat outputFormat = mediaCodec.getOutputFormat();
                            i.e("getOutputFormat(...)", outputFormat);
                            if (sentryOptions.getSessionReplay().isDebug()) {
                                sentryOptions.getLogger().r(SentryLevel.DEBUG, "[Encoder]: encoder output format changed: " + outputFormat, new Object[0]);
                            }
                            MediaMuxer mediaMuxer = bVar.f9742b;
                            bVar.f9744d = mediaMuxer.addTrack(outputFormat);
                            mediaMuxer.start();
                            bVar.f9743c = true;
                        } else {
                            throw new RuntimeException("format changed twice");
                        }
                    } else if (dequeueOutputBuffer < 0) {
                        if (sentryOptions.getSessionReplay().isDebug()) {
                            sentryOptions.getLogger().r(SentryLevel.DEBUG, AbstractC0025m0.i(dequeueOutputBuffer, "[Encoder]: unexpected result from encoder.dequeueOutputBuffer: "), new Object[0]);
                        }
                        i6++;
                    } else if (outputBuffers != null && (byteBuffer = outputBuffers[dequeueOutputBuffer]) != null) {
                        if ((bufferInfo.flags & 2) != 0) {
                            if (sentryOptions.getSessionReplay().isDebug()) {
                                sentryOptions.getLogger().r(SentryLevel.DEBUG, "[Encoder]: ignoring BUFFER_FLAG_CODEC_CONFIG", new Object[0]);
                            }
                            bufferInfo.size = 0;
                        }
                        if (bufferInfo.size != 0) {
                            if (bVar.f9743c) {
                                long j = bVar.f9741a;
                                int i7 = bVar.f9745e;
                                bVar.f9745e = i7 + 1;
                                long j6 = j * i7;
                                bVar.f9746f = j6;
                                bufferInfo.presentationTimeUs = j6;
                                bVar.f9742b.writeSampleData(bVar.f9744d, byteBuffer, bufferInfo);
                                if (sentryOptions.getSessionReplay().isDebug()) {
                                    sentryOptions.getLogger().r(SentryLevel.DEBUG, AbstractC0025m0.n(new StringBuilder("[Encoder]: sent "), bufferInfo.size, " bytes to muxer"), new Object[0]);
                                }
                            } else {
                                throw new RuntimeException("muxer hasn't started");
                            }
                        }
                        mediaCodec.releaseOutputBuffer(dequeueOutputBuffer, false);
                        if ((bufferInfo.flags & 4) != 0) {
                            if (sentryOptions.getSessionReplay().isDebug()) {
                                if (!z3) {
                                    sentryOptions.getLogger().r(SentryLevel.DEBUG, "[Encoder]: reached end of stream unexpectedly", new Object[0]);
                                    return;
                                } else {
                                    sentryOptions.getLogger().r(SentryLevel.DEBUG, "[Encoder]: end of stream reached", new Object[0]);
                                    return;
                                }
                            }
                            return;
                        }
                    } else {
                        throw new RuntimeException(AbstractC0025m0.k("encoderOutputBuffer ", dequeueOutputBuffer, " was null"));
                    }
                }
                i6 = 0;
            }
        } while (i6 < 10);
        sentryOptions.getLogger().r(SentryLevel.WARNING, AbstractC0025m0.k("[Encoder]: encoder made no progress for ", i6, " iterations, dropping the remaining frames"), new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Bitmap bitmap) {
        Canvas lockCanvas;
        Surface surface;
        String str = Build.MANUFACTURER;
        i.e("MANUFACTURER", str);
        if (!h.h(str, "xiaomi", true) && !h.h(str, "motorola", true)) {
            io.sentry.android.replay.util.j jVar = io.sentry.android.replay.util.j.SOC_MANUFACTURER;
            if (!l.a(jVar).equalsIgnoreCase("spreadtrum") && !l.a(jVar).equalsIgnoreCase("unisoc")) {
                Surface surface2 = this.f9755h;
                if (surface2 != null) {
                    lockCanvas = surface2.lockHardwareCanvas();
                    if (lockCanvas != null) {
                        lockCanvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                    }
                    surface = this.f9755h;
                    if (surface != null) {
                        surface.unlockCanvasAndPost(lockCanvas);
                    }
                    a(false);
                }
                lockCanvas = null;
                if (lockCanvas != null) {
                }
                surface = this.f9755h;
                if (surface != null) {
                }
                a(false);
            }
        }
        Surface surface3 = this.f9755h;
        if (surface3 != null) {
            lockCanvas = surface3.lockCanvas(null);
            if (lockCanvas != null) {
            }
            surface = this.f9755h;
            if (surface != null) {
            }
            a(false);
        }
        lockCanvas = null;
        if (lockCanvas != null) {
        }
        surface = this.f9755h;
        if (surface != null) {
        }
        a(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable, java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Throwable, java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r2v1, types: [io.sentry.ILogger] */
    /* JADX WARN: Type inference failed for: r2v5, types: [io.sentry.ILogger] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Throwable, java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.lang.Throwable, java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r3v12, types: [io.sentry.SentryLevel] */
    /* JADX WARN: Type inference failed for: r3v13, types: [android.view.Surface] */
    /* JADX WARN: Type inference failed for: r3v3, types: [io.sentry.SentryLevel] */
    /* JADX WARN: Type inference failed for: r3v4, types: [android.view.Surface] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Throwable, java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r4v11, types: [io.sentry.ILogger] */
    /* JADX WARN: Type inference failed for: r4v3, types: [io.sentry.ILogger] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.Throwable, java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r6v2, types: [io.sentry.ILogger] */
    /* JADX WARN: Type inference failed for: r6v5, types: [io.sentry.ILogger] */
    public final void c() {
        MediaCodec mediaCodec;
        MediaCodec mediaCodec2;
        String str;
        MediaCodec mediaCodec3;
        MediaCodec mediaCodec4;
        String str2;
        b bVar = this.f9754g;
        String str3 = "Failed to release Surface";
        String str4 = "Failed to release MediaCodec";
        MediaCodec mediaCodec5 = this.f9751d;
        SentryOptions sentryOptions = this.f9748a;
        try {
            try {
                a(true);
                mediaCodec5.stop();
                try {
                    mediaCodec5.release();
                    mediaCodec3 = mediaCodec5;
                } catch (RuntimeException e5) {
                    sentryOptions.getLogger().E(SentryLevel.DEBUG, "Failed to release MediaCodec", e5);
                    mediaCodec3 = e5;
                }
                try {
                    ?? r32 = this.f9755h;
                    str2 = r32;
                    mediaCodec4 = mediaCodec3;
                    if (r32 != 0) {
                        r32.release();
                        str2 = r32;
                        mediaCodec4 = mediaCodec3;
                    }
                } catch (RuntimeException e6) {
                    ?? logger = sentryOptions.getLogger();
                    logger.E(SentryLevel.DEBUG, "Failed to release Surface", e6);
                    str2 = e6;
                    mediaCodec4 = logger;
                }
                try {
                    bVar.a();
                    bVar = bVar;
                    str3 = str3;
                    str4 = str2;
                    mediaCodec5 = mediaCodec4;
                } catch (RuntimeException e7) {
                    ?? logger2 = sentryOptions.getLogger();
                    ?? r33 = SentryLevel.DEBUG;
                    logger2.E(r33, "Failed to release MediaMuxer", e7);
                    bVar = e7;
                    str3 = logger2;
                    str4 = r33;
                    mediaCodec5 = mediaCodec4;
                }
            } catch (Throwable th) {
                try {
                    mediaCodec5.release();
                } catch (RuntimeException e8) {
                    sentryOptions.getLogger().E(SentryLevel.DEBUG, str4, e8);
                }
                try {
                    Surface surface = this.f9755h;
                    if (surface != null) {
                        surface.release();
                    }
                } catch (RuntimeException e9) {
                    sentryOptions.getLogger().E(SentryLevel.DEBUG, str3, e9);
                }
                try {
                    bVar.a();
                    throw th;
                } catch (RuntimeException e10) {
                    sentryOptions.getLogger().E(SentryLevel.DEBUG, "Failed to release MediaMuxer", e10);
                    throw th;
                }
            }
        } catch (RuntimeException e11) {
            sentryOptions.getLogger().E(SentryLevel.DEBUG, "Failed to properly release video encoder", e11);
            try {
                mediaCodec5.release();
                mediaCodec = mediaCodec5;
            } catch (RuntimeException e12) {
                sentryOptions.getLogger().E(SentryLevel.DEBUG, "Failed to release MediaCodec", e12);
                mediaCodec = e12;
            }
            try {
                ?? r34 = this.f9755h;
                str = r34;
                mediaCodec2 = mediaCodec;
                if (r34 != 0) {
                    r34.release();
                    str = r34;
                    mediaCodec2 = mediaCodec;
                }
            } catch (RuntimeException e13) {
                ?? logger3 = sentryOptions.getLogger();
                logger3.E(SentryLevel.DEBUG, "Failed to release Surface", e13);
                str = e13;
                mediaCodec2 = logger3;
            }
            try {
                bVar.a();
                bVar = bVar;
                str3 = str3;
                str4 = str;
                mediaCodec5 = mediaCodec2;
            } catch (RuntimeException e14) {
                ?? logger4 = sentryOptions.getLogger();
                ?? r35 = SentryLevel.DEBUG;
                logger4.E(r35, "Failed to release MediaMuxer", e14);
                bVar = e14;
                str3 = logger4;
                str4 = r35;
                mediaCodec5 = mediaCodec2;
            }
        }
    }
}
