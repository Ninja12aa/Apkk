package L0;

import C0.O;
import N1.C0152m;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;

/* loaded from: classes.dex */
public final class g extends MediaCodec.Callback {

    /* renamed from: b, reason: collision with root package name */
    public final HandlerThread f4167b;

    /* renamed from: c, reason: collision with root package name */
    public Handler f4168c;

    /* renamed from: h, reason: collision with root package name */
    public MediaFormat f4173h;

    /* renamed from: i, reason: collision with root package name */
    public MediaFormat f4174i;

    /* renamed from: j, reason: collision with root package name */
    public MediaCodec.CodecException f4175j;

    /* renamed from: k, reason: collision with root package name */
    public MediaCodec.CryptoException f4176k;
    public long l;
    public boolean m;

    /* renamed from: n, reason: collision with root package name */
    public IllegalStateException f4177n;

    /* renamed from: o, reason: collision with root package name */
    public E0.x f4178o;

    /* renamed from: a, reason: collision with root package name */
    public final Object f4166a = new Object();

    /* renamed from: d, reason: collision with root package name */
    public final C0152m f4169d = new C0152m();

    /* renamed from: e, reason: collision with root package name */
    public final C0152m f4170e = new C0152m();

    /* renamed from: f, reason: collision with root package name */
    public final ArrayDeque f4171f = new ArrayDeque();

    /* renamed from: g, reason: collision with root package name */
    public final ArrayDeque f4172g = new ArrayDeque();

    public g(HandlerThread handlerThread) {
        this.f4167b = handlerThread;
    }

    public final void a() {
        ArrayDeque arrayDeque = this.f4172g;
        if (!arrayDeque.isEmpty()) {
            this.f4174i = (MediaFormat) arrayDeque.getLast();
        }
        C0152m c0152m = this.f4169d;
        c0152m.f4632c = c0152m.f4631b;
        C0152m c0152m2 = this.f4170e;
        c0152m2.f4632c = c0152m2.f4631b;
        this.f4171f.clear();
        arrayDeque.clear();
    }

    @Override // android.media.MediaCodec.Callback
    public final void onCryptoError(MediaCodec mediaCodec, MediaCodec.CryptoException cryptoException) {
        synchronized (this.f4166a) {
            this.f4176k = cryptoException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f4166a) {
            this.f4175j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onInputBufferAvailable(MediaCodec mediaCodec, int i9) {
        O o8;
        synchronized (this.f4166a) {
            this.f4169d.a(i9);
            E0.x xVar = this.f4178o;
            if (xVar != null && (o8 = ((s) xVar.f2012b).f4237T) != null) {
                o8.a();
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i9, MediaCodec.BufferInfo bufferInfo) {
        O o8;
        synchronized (this.f4166a) {
            try {
                MediaFormat mediaFormat = this.f4174i;
                if (mediaFormat != null) {
                    this.f4170e.a(-2);
                    this.f4172g.add(mediaFormat);
                    this.f4174i = null;
                }
                this.f4170e.a(i9);
                this.f4171f.add(bufferInfo);
                E0.x xVar = this.f4178o;
                if (xVar != null && (o8 = ((s) xVar.f2012b).f4237T) != null) {
                    o8.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f4166a) {
            this.f4170e.a(-2);
            this.f4172g.add(mediaFormat);
            this.f4174i = null;
        }
    }
}
