package L0;

import N1.C0152m;
import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.HashSet;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class d implements l {

    /* renamed from: a, reason: collision with root package name */
    public boolean f4147a;

    /* renamed from: b, reason: collision with root package name */
    public int f4148b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f4149c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f4150d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f4151e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f4152f;

    public d(MediaCodec mediaCodec, HandlerThread handlerThread, m mVar, p2.b bVar) {
        this.f4149c = mediaCodec;
        this.f4150d = new g(handlerThread);
        this.f4151e = mVar;
        this.f4152f = bVar;
        this.f4148b = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0059, code lost:
    
        if (r6 == false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(d dVar, MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i9) {
        p2.b bVar;
        boolean addMediaCodec;
        g gVar = (g) dVar.f4150d;
        AbstractC1506a.i(gVar.f4168c == null);
        HandlerThread handlerThread = gVar.f4167b;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = (MediaCodec) dVar.f4149c;
        mediaCodec.setCallback(gVar, handler);
        gVar.f4168c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i9);
        Trace.endSection();
        ((m) dVar.f4151e).start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (bVar = (p2.b) dVar.f4152f) != null) {
            LoudnessCodecController loudnessCodecController = (LoudnessCodecController) bVar.f14914d;
            if (loudnessCodecController != null) {
                addMediaCodec = loudnessCodecController.addMediaCodec(mediaCodec);
            }
            AbstractC1506a.i(((HashSet) bVar.f14912b).add(mediaCodec));
        }
        dVar.f4148b = 1;
    }

    public static String b(int i9, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i9 == 1) {
            sb.append("Audio");
        } else if (i9 == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i9);
            sb.append(")");
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0030 A[Catch: all -> 0x0032, DONT_GENERATE, TryCatch #0 {all -> 0x0032, blocks: (B:4:0x000e, B:6:0x0013, B:8:0x0017, B:10:0x001b, B:12:0x0025, B:18:0x0030, B:21:0x0034, B:26:0x004c, B:29:0x0042, B:30:0x004e, B:31:0x0053, B:33:0x0054, B:34:0x0056, B:35:0x0057, B:36:0x0059, B:37:0x005a, B:38:0x005c), top: B:3:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:4:0x000e, B:6:0x0013, B:8:0x0017, B:10:0x001b, B:12:0x0025, B:18:0x0030, B:21:0x0034, B:26:0x004c, B:29:0x0042, B:30:0x004e, B:31:0x0053, B:33:0x0054, B:34:0x0056, B:35:0x0057, B:36:0x0059, B:37:0x005a, B:38:0x005c), top: B:3:0x000e }] */
    @Override // L0.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int B() {
        boolean z8;
        ((m) this.f4151e).a();
        g gVar = (g) this.f4150d;
        synchronized (gVar.f4166a) {
            try {
                IllegalStateException illegalStateException = gVar.f4177n;
                if (illegalStateException != null) {
                    gVar.f4177n = null;
                    throw illegalStateException;
                }
                MediaCodec.CodecException codecException = gVar.f4175j;
                if (codecException != null) {
                    gVar.f4175j = null;
                    throw codecException;
                }
                MediaCodec.CryptoException cryptoException = gVar.f4176k;
                if (cryptoException != null) {
                    gVar.f4176k = null;
                    throw cryptoException;
                }
                if (gVar.l <= 0 && !gVar.m) {
                    z8 = false;
                    int i9 = -1;
                    if (!z8) {
                        return -1;
                    }
                    C0152m c0152m = gVar.f4169d;
                    int i10 = c0152m.f4631b;
                    int i11 = c0152m.f4632c;
                    if (!(i10 == i11)) {
                        if (i10 == i11) {
                            throw new ArrayIndexOutOfBoundsException();
                        }
                        i9 = c0152m.f4630a[i10];
                        c0152m.f4631b = (i10 + 1) & c0152m.f4633d;
                    }
                    return i9;
                }
                z8 = true;
                int i92 = -1;
                if (!z8) {
                }
            } finally {
            }
        }
    }

    @Override // L0.l
    public void d(Bundle bundle) {
        ((m) this.f4151e).d(bundle);
    }

    @Override // L0.l
    public void e(int i9, B0.c cVar, long j9, int i10) {
        ((m) this.f4151e).e(i9, cVar, j9, i10);
    }

    @Override // L0.l
    public void f(int i9, int i10, long j9, int i11) {
        ((m) this.f4151e).f(i9, i10, j9, i11);
    }

    @Override // L0.l
    public void flush() {
        ((m) this.f4151e).flush();
        ((MediaCodec) this.f4149c).flush();
        g gVar = (g) this.f4150d;
        synchronized (gVar.f4166a) {
            gVar.l++;
            Handler handler = gVar.f4168c;
            String str = AbstractC1527v.f17731a;
            handler.post(new A6.m(gVar, 17));
        }
        ((MediaCodec) this.f4149c).start();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0030 A[Catch: all -> 0x0032, DONT_GENERATE, TryCatch #0 {all -> 0x0032, blocks: (B:4:0x000e, B:6:0x0013, B:8:0x0017, B:10:0x001b, B:12:0x0025, B:18:0x0030, B:21:0x0035, B:25:0x0040, B:28:0x0044, B:30:0x0050, B:31:0x0077, B:35:0x006d, B:36:0x0079, B:37:0x007e, B:39:0x007f, B:40:0x0081, B:41:0x0082, B:42:0x0084, B:43:0x0085, B:44:0x0087), top: B:3:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0035 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:4:0x000e, B:6:0x0013, B:8:0x0017, B:10:0x001b, B:12:0x0025, B:18:0x0030, B:21:0x0035, B:25:0x0040, B:28:0x0044, B:30:0x0050, B:31:0x0077, B:35:0x006d, B:36:0x0079, B:37:0x007e, B:39:0x007f, B:40:0x0081, B:41:0x0082, B:42:0x0084, B:43:0x0085, B:44:0x0087), top: B:3:0x000e }] */
    @Override // L0.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int g(MediaCodec.BufferInfo bufferInfo) {
        boolean z8;
        ((m) this.f4151e).a();
        g gVar = (g) this.f4150d;
        synchronized (gVar.f4166a) {
            try {
                IllegalStateException illegalStateException = gVar.f4177n;
                if (illegalStateException != null) {
                    gVar.f4177n = null;
                    throw illegalStateException;
                }
                MediaCodec.CodecException codecException = gVar.f4175j;
                if (codecException != null) {
                    gVar.f4175j = null;
                    throw codecException;
                }
                MediaCodec.CryptoException cryptoException = gVar.f4176k;
                if (cryptoException != null) {
                    gVar.f4176k = null;
                    throw cryptoException;
                }
                if (gVar.l <= 0 && !gVar.m) {
                    z8 = false;
                    if (!z8) {
                        return -1;
                    }
                    C0152m c0152m = gVar.f4170e;
                    int i9 = c0152m.f4631b;
                    int i10 = c0152m.f4632c;
                    if (i9 == i10) {
                        return -1;
                    }
                    if (i9 == i10) {
                        throw new ArrayIndexOutOfBoundsException();
                    }
                    int i11 = c0152m.f4630a[i9];
                    c0152m.f4631b = c0152m.f4633d & (i9 + 1);
                    if (i11 >= 0) {
                        AbstractC1506a.j(gVar.f4173h);
                        MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) gVar.f4171f.remove();
                        bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                    } else if (i11 == -2) {
                        gVar.f4173h = (MediaFormat) gVar.f4172g.remove();
                    }
                    return i11;
                }
                z8 = true;
                if (!z8) {
                }
            } finally {
            }
        }
    }

    @Override // L0.l
    public void i(int i9) {
        ((MediaCodec) this.f4149c).releaseOutputBuffer(i9, false);
    }

    @Override // L0.l
    public void k(int i9) {
        ((MediaCodec) this.f4149c).setVideoScalingMode(i9);
    }

    @Override // L0.l
    public boolean m(E0.x xVar) {
        g gVar = (g) this.f4150d;
        synchronized (gVar.f4166a) {
            gVar.f4178o = xVar;
        }
        return true;
    }

    @Override // L0.l
    public MediaFormat n() {
        MediaFormat mediaFormat;
        g gVar = (g) this.f4150d;
        synchronized (gVar.f4166a) {
            try {
                mediaFormat = gVar.f4173h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    @Override // L0.l
    public void o(Y0.k kVar, Handler handler) {
        ((MediaCodec) this.f4149c).setOnFrameRenderedListener(new b(this, kVar, 0), handler);
    }

    @Override // L0.l
    public void q() {
        ((MediaCodec) this.f4149c).detachOutputSurface();
    }

    @Override // L0.l
    public ByteBuffer r(int i9) {
        return ((MediaCodec) this.f4149c).getInputBuffer(i9);
    }

    @Override // L0.l
    public void release() {
        p2.b bVar;
        p2.b bVar2;
        try {
            if (this.f4148b == 1) {
                ((m) this.f4151e).shutdown();
                g gVar = (g) this.f4150d;
                synchronized (gVar.f4166a) {
                    gVar.m = true;
                    gVar.f4167b.quit();
                    gVar.a();
                }
            }
            this.f4148b = 2;
            if (this.f4147a) {
                return;
            }
            try {
                int i9 = Build.VERSION.SDK_INT;
                if (i9 >= 30 && i9 < 33) {
                    ((MediaCodec) this.f4149c).stop();
                }
                if (i9 >= 35 && (bVar2 = (p2.b) this.f4152f) != null) {
                    bVar2.A((MediaCodec) this.f4149c);
                }
                ((MediaCodec) this.f4149c).release();
                this.f4147a = true;
            } finally {
            }
        } catch (Throwable th) {
            if (!this.f4147a) {
                try {
                    int i10 = Build.VERSION.SDK_INT;
                    if (i10 >= 30 && i10 < 33) {
                        ((MediaCodec) this.f4149c).stop();
                    }
                    if (i10 >= 35 && (bVar = (p2.b) this.f4152f) != null) {
                        bVar.A((MediaCodec) this.f4149c);
                    }
                    ((MediaCodec) this.f4149c).release();
                    this.f4147a = true;
                } finally {
                }
            }
            throw th;
        }
    }

    @Override // L0.l
    public void s(Surface surface) {
        ((MediaCodec) this.f4149c).setOutputSurface(surface);
    }

    @Override // L0.l
    public ByteBuffer v(int i9) {
        return ((MediaCodec) this.f4149c).getOutputBuffer(i9);
    }

    @Override // L0.l
    public void z(int i9, long j9) {
        ((MediaCodec) this.f4149c).releaseOutputBuffer(i9, j9);
    }

    public d(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, String str, boolean z8, int i9) {
        this.f4149c = charSequence;
        this.f4150d = charSequence2;
        this.f4151e = charSequence3;
        this.f4152f = str;
        this.f4147a = z8;
        this.f4148b = i9;
    }
}
