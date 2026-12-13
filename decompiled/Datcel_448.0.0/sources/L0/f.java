package L0;

import J2.F;
import android.media.MediaCodec;
import android.os.Bundle;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import y0.AbstractC1527v;
import y0.C1510e;

/* loaded from: classes.dex */
public final class f implements m {

    /* renamed from: g, reason: collision with root package name */
    public static final ArrayDeque f4158g = new ArrayDeque();

    /* renamed from: h, reason: collision with root package name */
    public static final Object f4159h = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final MediaCodec f4160a;

    /* renamed from: b, reason: collision with root package name */
    public final HandlerThread f4161b;

    /* renamed from: c, reason: collision with root package name */
    public F f4162c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicReference f4163d;

    /* renamed from: e, reason: collision with root package name */
    public final C1510e f4164e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f4165f;

    public f(MediaCodec mediaCodec, HandlerThread handlerThread) {
        C1510e c1510e = new C1510e();
        this.f4160a = mediaCodec;
        this.f4161b = handlerThread;
        this.f4164e = c1510e;
        this.f4163d = new AtomicReference();
    }

    public static e b() {
        ArrayDeque arrayDeque = f4158g;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new e();
                }
                return (e) arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // L0.m
    public final void a() {
        RuntimeException runtimeException = (RuntimeException) this.f4163d.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    @Override // L0.m
    public final void d(Bundle bundle) {
        a();
        F f9 = this.f4162c;
        String str = AbstractC1527v.f17731a;
        f9.obtainMessage(4, bundle).sendToTarget();
    }

    @Override // L0.m
    public final void e(int i9, B0.c cVar, long j9, int i10) {
        a();
        e b9 = b();
        b9.f4153a = i9;
        b9.f4154b = 0;
        b9.f4156d = j9;
        b9.f4157e = i10;
        int i11 = cVar.f246f;
        MediaCodec.CryptoInfo cryptoInfo = b9.f4155c;
        cryptoInfo.numSubSamples = i11;
        int[] iArr = cVar.f244d;
        int[] iArr2 = cryptoInfo.numBytesOfClearData;
        if (iArr != null) {
            if (iArr2 == null || iArr2.length < iArr.length) {
                iArr2 = Arrays.copyOf(iArr, iArr.length);
            } else {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            }
        }
        cryptoInfo.numBytesOfClearData = iArr2;
        int[] iArr3 = cVar.f245e;
        int[] iArr4 = cryptoInfo.numBytesOfEncryptedData;
        if (iArr3 != null) {
            if (iArr4 == null || iArr4.length < iArr3.length) {
                iArr4 = Arrays.copyOf(iArr3, iArr3.length);
            } else {
                System.arraycopy(iArr3, 0, iArr4, 0, iArr3.length);
            }
        }
        cryptoInfo.numBytesOfEncryptedData = iArr4;
        byte[] bArr = cVar.f242b;
        byte[] bArr2 = cryptoInfo.key;
        if (bArr != null) {
            if (bArr2 == null || bArr2.length < bArr.length) {
                bArr2 = Arrays.copyOf(bArr, bArr.length);
            } else {
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            }
        }
        bArr2.getClass();
        cryptoInfo.key = bArr2;
        byte[] bArr3 = cVar.f241a;
        byte[] bArr4 = cryptoInfo.iv;
        if (bArr3 != null) {
            if (bArr4 == null || bArr4.length < bArr3.length) {
                bArr4 = Arrays.copyOf(bArr3, bArr3.length);
            } else {
                System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
            }
        }
        bArr4.getClass();
        cryptoInfo.iv = bArr4;
        cryptoInfo.mode = cVar.f243c;
        cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(cVar.f247g, cVar.f248h));
        F f9 = this.f4162c;
        String str = AbstractC1527v.f17731a;
        f9.obtainMessage(2, b9).sendToTarget();
    }

    @Override // L0.m
    public final void f(int i9, int i10, long j9, int i11) {
        a();
        e b9 = b();
        b9.f4153a = i9;
        b9.f4154b = i10;
        b9.f4156d = j9;
        b9.f4157e = i11;
        F f9 = this.f4162c;
        String str = AbstractC1527v.f17731a;
        f9.obtainMessage(1, b9).sendToTarget();
    }

    @Override // L0.m
    public final void flush() {
        if (this.f4165f) {
            try {
                F f9 = this.f4162c;
                f9.getClass();
                f9.removeCallbacksAndMessages(null);
                C1510e c1510e = this.f4164e;
                synchronized (c1510e) {
                    c1510e.f17683b = false;
                }
                F f10 = this.f4162c;
                f10.getClass();
                f10.obtainMessage(3).sendToTarget();
                synchronized (c1510e) {
                    while (!c1510e.f17683b) {
                        c1510e.f17682a.getClass();
                        c1510e.wait();
                    }
                }
            } catch (InterruptedException e9) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e9);
            }
        }
    }

    @Override // L0.m
    public final void shutdown() {
        if (this.f4165f) {
            flush();
            this.f4161b.quit();
        }
        this.f4165f = false;
    }

    @Override // L0.m
    public final void start() {
        if (this.f4165f) {
            return;
        }
        HandlerThread handlerThread = this.f4161b;
        handlerThread.start();
        this.f4162c = new F(this, handlerThread.getLooper(), 1);
        this.f4165f = true;
    }
}
