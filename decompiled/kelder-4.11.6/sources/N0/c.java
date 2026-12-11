package N0;

import B.C0007b0;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.util.Log;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class c extends MediaCodec.Callback {

    /* renamed from: a, reason: collision with root package name */
    public boolean f2517a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f2518b;

    public c(e eVar) {
        this.f2518b = eVar;
    }

    @Override // android.media.MediaCodec.Callback
    public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        e eVar = this.f2518b;
        if (mediaCodec != eVar.f2527S) {
            return;
        }
        Log.e("HeifEncoder", "onError: " + codecException);
        eVar.k();
        C0007b0 c0007b0 = eVar.f2528T;
        if (codecException == null) {
            c0007b0.g(null);
        } else {
            c0007b0.g(codecException);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onInputBufferAvailable(MediaCodec mediaCodec, int i5) {
        e eVar = this.f2518b;
        if (mediaCodec != eVar.f2527S || eVar.f2540f0) {
            return;
        }
        eVar.f2546l0.add(Integer.valueOf(i5));
        eVar.f();
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i5, MediaCodec.BufferInfo bufferInfo) {
        if (mediaCodec != this.f2518b.f2527S || this.f2517a) {
            return;
        }
        if (bufferInfo.size > 0 && (bufferInfo.flags & 2) == 0) {
            ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(i5);
            outputBuffer.position(bufferInfo.offset);
            outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
            d dVar = this.f2518b.m0;
            if (dVar != null) {
                long j = bufferInfo.presentationTimeUs;
                synchronized (dVar) {
                    dVar.f2524f = j;
                    dVar.a();
                }
            }
            C0007b0 c0007b0 = this.f2518b.f2528T;
            if (!c0007b0.f186b) {
                f fVar = (f) c0007b0.f187c;
                if (fVar.f2558a0 == null) {
                    c0007b0.g(new IllegalStateException("Output buffer received before format info"));
                } else {
                    if (fVar.f2559b0 < fVar.f2553V * fVar.f2552U) {
                        MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                        bufferInfo2.set(outputBuffer.position(), outputBuffer.remaining(), 0L, 0);
                        fVar.f2555X.writeSampleData(fVar.f2558a0[fVar.f2559b0 / fVar.f2552U], outputBuffer, bufferInfo2);
                    }
                    int i6 = fVar.f2559b0 + 1;
                    fVar.f2559b0 = i6;
                    if (i6 == fVar.f2553V * fVar.f2552U) {
                        c0007b0.g(null);
                    }
                }
            }
        }
        this.f2517a |= (bufferInfo.flags & 4) != 0;
        mediaCodec.releaseOutputBuffer(i5, false);
        if (this.f2517a) {
            e eVar = this.f2518b;
            eVar.k();
            eVar.f2528T.g(null);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        e eVar = this.f2518b;
        if (mediaCodec != eVar.f2527S) {
            return;
        }
        if (!"image/vnd.android.heic".equals(mediaFormat.getString("mime"))) {
            mediaFormat.setString("mime", "image/vnd.android.heic");
            mediaFormat.setInteger(ViewHierarchyConstants.DIMENSION_WIDTH_KEY, eVar.f2531W);
            mediaFormat.setInteger(ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, eVar.f2532X);
            if (eVar.f2538d0) {
                mediaFormat.setInteger("tile-width", eVar.f2533Y);
                mediaFormat.setInteger("tile-height", eVar.f2534Z);
                mediaFormat.setInteger("grid-rows", eVar.f2535a0);
                mediaFormat.setInteger("grid-cols", eVar.f2536b0);
            }
        }
        C0007b0 c0007b0 = eVar.f2528T;
        if (c0007b0.f186b) {
            return;
        }
        f fVar = (f) c0007b0.f187c;
        if (fVar.f2558a0 != null) {
            c0007b0.g(new IllegalStateException("Output format changed after muxer started"));
            return;
        }
        try {
            fVar.f2552U = mediaFormat.getInteger("grid-rows") * mediaFormat.getInteger("grid-cols");
        } catch (ClassCastException | NullPointerException unused) {
            fVar.f2552U = 1;
        }
        fVar.f2558a0 = new int[fVar.f2553V];
        int i5 = 0;
        while (i5 < fVar.f2558a0.length) {
            mediaFormat.setInteger("is-default", i5 == 0 ? 1 : 0);
            fVar.f2558a0[i5] = fVar.f2555X.addTrack(mediaFormat);
            i5++;
        }
        fVar.f2555X.start();
        fVar.f2557Z.set(true);
        fVar.c();
    }
}
