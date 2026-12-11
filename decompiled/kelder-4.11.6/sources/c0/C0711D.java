package c0;

import B.Z;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.util.LruCache;
import android.util.Range;
import d0.AbstractC1271a;
import java.io.IOException;
import java.util.Objects;

/* renamed from: c0.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0711D extends K3.e implements InterfaceC0710C {

    /* renamed from: U, reason: collision with root package name */
    public static final Z f6403U = new Z(1);

    /* renamed from: T, reason: collision with root package name */
    public final MediaCodecInfo.VideoCapabilities f6404T;

    public C0711D(MediaCodecInfo mediaCodecInfo, String str) {
        super(mediaCodecInfo, str);
        MediaCodecInfo.VideoCapabilities videoCapabilities = ((MediaCodecInfo.CodecCapabilities) this.f2277S).getVideoCapabilities();
        Objects.requireNonNull(videoCapabilities);
        this.f6404T = videoCapabilities;
    }

    public static C0711D D(C0715d c0715d) {
        MediaCodecInfo mediaCodecInfo;
        MediaCodec mediaCodec;
        LruCache lruCache = AbstractC1271a.f8442a;
        String str = c0715d.f6420a;
        LruCache lruCache2 = AbstractC1271a.f8442a;
        synchronized (lruCache2) {
            mediaCodecInfo = (MediaCodecInfo) lruCache2.get(str);
        }
        if (mediaCodecInfo == null) {
            try {
                try {
                    mediaCodec = MediaCodec.createEncoderByType(str);
                    try {
                        MediaCodecInfo codecInfo = mediaCodec.getCodecInfo();
                        synchronized (lruCache2) {
                            lruCache2.put(str, codecInfo);
                        }
                        mediaCodec.release();
                        mediaCodecInfo = codecInfo;
                    } catch (Throwable th) {
                        th = th;
                        if (mediaCodec != null) {
                            mediaCodec.release();
                        }
                        throw th;
                    }
                } catch (IOException | IllegalArgumentException e6) {
                    throw new C0708A(e6);
                }
            } catch (Throwable th2) {
                th = th2;
                mediaCodec = null;
            }
        }
        return new C0711D(mediaCodecInfo, c0715d.f6420a);
    }

    @Override // c0.InterfaceC0710C
    public final int c() {
        return this.f6404T.getWidthAlignment();
    }

    @Override // c0.InterfaceC0710C
    public final Range d() {
        return this.f6404T.getBitrateRange();
    }

    @Override // c0.InterfaceC0710C
    public final Range e(int i5) {
        try {
            return this.f6404T.getSupportedWidthsFor(i5);
        } catch (Throwable th) {
            if (th instanceof IllegalArgumentException) {
                throw th;
            }
            throw new IllegalArgumentException(th);
        }
    }

    @Override // c0.InterfaceC0710C
    public final Range h(int i5) {
        try {
            return this.f6404T.getSupportedHeightsFor(i5);
        } catch (Throwable th) {
            if (th instanceof IllegalArgumentException) {
                throw th;
            }
            throw new IllegalArgumentException(th);
        }
    }

    @Override // c0.InterfaceC0710C
    public final int i() {
        return this.f6404T.getHeightAlignment();
    }

    @Override // c0.InterfaceC0710C
    public final Range j() {
        return this.f6404T.getSupportedWidths();
    }

    @Override // c0.InterfaceC0710C
    public final boolean l(int i5, int i6) {
        return this.f6404T.isSizeSupported(i5, i6);
    }

    @Override // c0.InterfaceC0710C
    public final boolean m() {
        return true;
    }

    @Override // c0.InterfaceC0710C
    public final Range p() {
        return this.f6404T.getSupportedHeights();
    }
}
